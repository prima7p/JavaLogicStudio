package com.javalogic.services;

import com.javalogic.config.AppConfig;
import com.javalogic.models.UserProgress;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

/**
 * Layanan penyimpanan dan pemuatan progres belajar pengguna
 * menggunakan file properties lokal (tanpa dependensi native/eksternal).
 */
public class ProgressService {
    private static final String KEY_COMPLETED = "completedLessons";
    private static final String KEY_BEST_SCORE = "bestQuizScore";
    private static final String KEY_LAST_SCORE = "lastQuizScore";
    private static final String KEY_ATTEMPTS = "totalQuizAttempts";
    private static final String KEY_EXAMPLES_RUN = "totalExamplesRun";

    private final Path storagePath;

    public ProgressService() {
        this(AppConfig.PROGRESS_FILE);
    }

    public ProgressService(Path storagePath) {
        this.storagePath = storagePath;
    }

    public UserProgress load() {
        UserProgress progress = new UserProgress();
        if (!Files.exists(storagePath)) {
            return progress;
        }
        Properties props = new Properties();
        try (InputStream is = Files.newInputStream(storagePath)) {
            props.load(is);
            String completed = props.getProperty(KEY_COMPLETED, "").trim();
            if (!completed.isEmpty()) {
                for (String id : completed.split(",")) {
                    if (!id.isBlank()) {
                        progress.markLessonCompleted(id.trim());
                    }
                }
            }
            progress.setBestQuizScore(parseSafeInt(props.getProperty(KEY_BEST_SCORE), 0));
            progress.setLastQuizScore(parseSafeInt(props.getProperty(KEY_LAST_SCORE), 0));
            progress.setTotalQuizAttempts(parseSafeInt(props.getProperty(KEY_ATTEMPTS), 0));
            progress.setTotalExamplesRun(parseSafeInt(props.getProperty(KEY_EXAMPLES_RUN), 0));
        } catch (IOException ignored) {
            // Kembalikan progres kosong bila file rusak atau tidak terbaca
        }
        return progress;
    }

    public void save(UserProgress progress) {
        try {
            Path parent = storagePath.getParent();
            if (parent != null && !Files.exists(parent)) {
                Files.createDirectories(parent);
            }
            Properties props = new Properties();
            props.setProperty(KEY_COMPLETED, String.join(",", progress.getCompletedLessonIds()));
            props.setProperty(KEY_BEST_SCORE, String.valueOf(progress.getBestQuizScore()));
            props.setProperty(KEY_LAST_SCORE, String.valueOf(progress.getLastQuizScore()));
            props.setProperty(KEY_ATTEMPTS, String.valueOf(progress.getTotalQuizAttempts()));
            props.setProperty(KEY_EXAMPLES_RUN, String.valueOf(progress.getTotalExamplesRun()));

            try (OutputStream os = Files.newOutputStream(storagePath)) {
                props.store(os, "JavaLogic Studio User Progress");
            }
        } catch (IOException ignored) {
            // Abaikan error penyimpanan agar aplikasi tetap berjalan lancar
        }
    }

    private int parseSafeInt(String value, int fallback) {
        if (value == null || value.isBlank()) {
            return fallback;
        }
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException ex) {
            return fallback;
        }
    }
}
