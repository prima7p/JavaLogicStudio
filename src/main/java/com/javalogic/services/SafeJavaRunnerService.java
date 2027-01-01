package com.javalogic.services;

import com.javalogic.config.AppConfig;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

/**
 * Layanan eksekusi kode Java NYATA secara aman dalam proses terpisah (sandbox ringan):
 * - Direktori sementara terisolasi yang otomatis dibersihkan.
 * - Batas waktu eksekusi ketat (timeout).
 * - Batas memori JVM (-Xmx64m -XX:+UseSerialGC).
 * - Menangkap stdout dan stderr secara terpisah.
 */
public class SafeJavaRunnerService {
    private static final Pattern PUBLIC_CLASS_PATTERN =
            Pattern.compile("public\\s+class\\s+([A-Za-z_][A-Za-z0-9_]*)");
    private static final Pattern ANY_CLASS_PATTERN =
            Pattern.compile("class\\s+([A-Za-z_][A-Za-z0-9_]*)");
    private static final int MAX_OUTPUT_CHARS = 8000;

    public record ExecutionResult(boolean compiled, boolean succeeded, boolean timedOut,
                                  String stdout, String stderr, long durationMs) {
        public String combinedOutput() {
            StringBuilder sb = new StringBuilder();
            if (stdout != null && !stdout.isEmpty()) {
                sb.append(stdout);
            }
            if (stderr != null && !stderr.isEmpty()) {
                if (sb.length() > 0 && !sb.toString().endsWith("\n")) {
                    sb.append("\n");
                }
                sb.append(stderr);
            }
            if (timedOut) {
                if (sb.length() > 0) sb.append("\n");
                sb.append("[TIMEOUT] Program dihentikan karena melebihi batas ")
                        .append(AppConfig.RUNNER_TIMEOUT_SECONDS).append(" detik.");
            }
            return sb.toString().trim();
        }
    }

    public ExecutionResult execute(String sourceCode) {
        long start = System.currentTimeMillis();
        if (sourceCode == null || sourceCode.trim().isEmpty()) {
            return new ExecutionResult(false, false, false, "",
                    "Kode kosong. Tulis class Java dengan method main terlebih dahulu.", 0);
        }

        // Guard dasar untuk mencegah penyalahgunaan langsung yang berbahaya
        String blocked = checkBlockedPatterns(sourceCode);
        if (blocked != null) {
            return new ExecutionResult(false, false, false, "",
                    "[SECURITY] API diblokir di sandbox pembelajaran: " + blocked, 0);
        }

        String className = detectClassName(sourceCode);
        if (className == null) {
            return new ExecutionResult(false, false, false, "",
                    "Tidak ditemukan deklarasi class. Contoh: public class Main { ... }", 0);
        }

        Path tempDir = null;
        try {
            tempDir = Files.createTempDirectory("javalogic-run-");
            Path sourceFile = tempDir.resolve(className + ".java");
            Files.writeString(sourceFile, sourceCode, StandardCharsets.UTF_8);

            // 1. Kompilasi dengan javac terpisah
            ProcessResult compileRes = runProcess(
                    new ProcessBuilder("javac", "--release", "21", "-encoding", "UTF-8",
                            "-d", tempDir.toString(), sourceFile.toString()),
                    tempDir,
                    10
            );
            if (compileRes.timedOut || compileRes.exitCode != 0) {
                long ms = System.currentTimeMillis() - start;
                String err = compileRes.stderr.isEmpty() ? compileRes.stdout : compileRes.stderr;
                return new ExecutionResult(false, false, compileRes.timedOut, "",
                        cleanCompilerMessage(err, tempDir), ms);
            }

            // 2. Jalankan dalam proses JVM terpisah dengan batas memori & timeout
            String memFlag = "-Xmx" + AppConfig.RUNNER_MAX_MEMORY_MB + "m";
            ProcessResult runRes = runProcess(
                    new ProcessBuilder(
                            "java",
                            memFlag,
                            "-XX:+UseSerialGC",
                            "-Djava.awt.headless=true",
                            "-cp", tempDir.toString(),
                            className
                    ),
                    tempDir,
                    AppConfig.RUNNER_TIMEOUT_SECONDS
            );

            long ms = System.currentTimeMillis() - start;
            boolean ok = !runRes.timedOut && runRes.exitCode == 0;
            return new ExecutionResult(true, ok, runRes.timedOut,
                    truncate(runRes.stdout), truncate(runRes.stderr), ms);
        } catch (IOException ex) {
            long ms = System.currentTimeMillis() - start;
            return new ExecutionResult(false, false, false, "",
                    "Gagal menjalankan compiler JDK: " + ex.getMessage(), ms);
        } finally {
            deleteRecursively(tempDir);
        }
    }

    private String checkBlockedPatterns(String code) {
        if (code.contains("Runtime.getRuntime") || code.contains("ProcessBuilder")) {
            return "Runtime / ProcessBuilder tidak diizinkan.";
        }
        if (code.contains("java.net.") || code.contains("Socket")) {
            return "Akses jaringan tidak diizinkan.";
        }
        if (code.contains("java.io.File") || code.contains("Files.delete") || code.contains("Files.write")) {
            return "Modifikasi file sistem tidak diizinkan.";
        }
        return null;
    }

    private String detectClassName(String code) {
        Matcher pub = PUBLIC_CLASS_PATTERN.matcher(code);
        if (pub.find()) {
            return pub.group(1);
        }
        Matcher any = ANY_CLASS_PATTERN.matcher(code);
        if (any.find()) {
            return any.group(1);
        }
        return null;
    }

    private String cleanCompilerMessage(String raw, Path tempDir) {
        if (raw == null) return "";
        return raw.replace(tempDir.toString() + "\\", "")
                .replace(tempDir.toString() + "/", "")
                .trim();
    }

    private String truncate(String text) {
        if (text == null) return "";
        if (text.length() <= MAX_OUTPUT_CHARS) return text;
        return text.substring(0, MAX_OUTPUT_CHARS) + "\n... [output dipotong]";
    }

    private record ProcessResult(int exitCode, boolean timedOut, String stdout, String stderr) {}

    private ProcessResult runProcess(ProcessBuilder pb, Path workDir, int timeoutSeconds) throws IOException {
        pb.directory(workDir.toFile());
        Process process = pb.start();

        ByteArrayOutputStream outBuf = new ByteArrayOutputStream();
        ByteArrayOutputStream errBuf = new ByteArrayOutputStream();

        Thread outReader = new Thread(() -> copyStream(process.getInputStream(), outBuf));
        Thread errReader = new Thread(() -> copyStream(process.getErrorStream(), errBuf));
        outReader.setDaemon(true);
        errReader.setDaemon(true);
        outReader.start();
        errReader.start();

        boolean finished;
        try {
            finished = process.waitFor(timeoutSeconds, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            finished = false;
        }

        if (!finished) {
            process.destroyForcibly();
        }
        try {
            outReader.join(500);
            errReader.join(500);
        } catch (InterruptedException ignored) {
            Thread.currentThread().interrupt();
        }

        int exit = finished ? process.exitValue() : -1;
        return new ProcessResult(
                exit,
                !finished,
                outBuf.toString(StandardCharsets.UTF_8),
                errBuf.toString(StandardCharsets.UTF_8)
        );
    }

    private void copyStream(InputStream in, ByteArrayOutputStream out) {
        byte[] buf = new byte[1024];
        int n;
        try {
            while ((n = in.read(buf)) != -1) {
                if (out.size() < MAX_OUTPUT_CHARS * 2) {
                    out.write(buf, 0, n);
                }
            }
        } catch (IOException ignored) {
            // Stream ditutup saat proses berakhir
        }
    }

    private void deleteRecursively(Path dir) {
        if (dir == null || !Files.exists(dir)) return;
        try (Stream<Path> walk = Files.walk(dir)) {
            walk.sorted(Comparator.reverseOrder()).forEach(p -> {
                try {
                    Files.deleteIfExists(p);
                } catch (IOException ignored) {
                }
            });
        } catch (IOException ignored) {
        }
    }
}
