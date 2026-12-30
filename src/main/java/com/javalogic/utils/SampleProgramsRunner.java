package com.javalogic.utils;

import com.javalogic.models.Book;
import com.javalogic.models.Student;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Mesin eksekusi untuk 8 contoh program Java klasik sehingga dapat dijalankan
 * langsung dari UI JavaLogic Studio dan diuji dengan unit test.
 */
public final class SampleProgramsRunner {

    private static final NumberFormat RUPIAH = NumberFormat.getCurrencyInstance(Locale.of("id", "ID"));

    private SampleProgramsRunner() {
    }

    public static double calculate(double a, double b, String operator) {
        return switch (operator) {
            case "+" -> a + b;
            case "-" -> a - b;
            case "*" -> a * b;
            case "/" -> {
                if (b == 0) {
                    throw new ArithmeticException("Pembagian dengan nol tidak diperbolehkan.");
                }
                yield a / b;
            }
            case "%" -> {
                if (b == 0) {
                    throw new ArithmeticException("Modulo dengan nol tidak diperbolehkan.");
                }
                yield a % b;
            }
            default -> throw new IllegalArgumentException("Operator tidak dikenali: " + operator);
        };
    }

    public static String checkOddEven(int number) {
        String parity = (number % 2 == 0) ? "GENAP" : "GANJIL";
        String sign = (number > 0) ? "Positif" : (number < 0) ? "Negatif" : "Nol";
        return String.format("%d adalah bilangan %s (%s).", number, parity, sign);
    }

    public static String evaluateStudentGrade(String name, double tugas, double uts, double uas) {
        if (tugas < 0 || tugas > 100 || uts < 0 || uts > 100 || uas < 0 || uas > 100) {
            throw new IllegalArgumentException("Nilai tugas, UTS, dan UAS harus berada di rentang 0-100.");
        }
        double finalScore = (tugas * 0.20) + (uts * 0.35) + (uas * 0.45);
        String grade;
        if (finalScore >= 85) grade = "A";
        else if (finalScore >= 75) grade = "B";
        else if (finalScore >= 65) grade = "C";
        else if (finalScore >= 50) grade = "D";
        else grade = "E";

        String status = finalScore >= 65 ? "LULUS" : "TIDAK LULUS";
        return String.format(
                "Nama        : %s%nTugas (20%%) : %.1f%nUTS (35%%)   : %.1f%nUAS (45%%)   : %.1f%n"
                        + "Nilai Akhir : %.2f%nGrade       : %s%nStatus      : %s",
                name, tugas, uts, uas, finalScore, grade, status
        );
    }

    public static String calculateShapeArea(String shape, double val1, double val2) {
        if (val1 <= 0 || (!shape.equals("Persegi") && !shape.equals("Lingkaran") && val2 <= 0)) {
            throw new IllegalArgumentException("Ukuran bangun datar harus lebih besar dari 0.");
        }
        return switch (shape) {
            case "Persegi" -> String.format("Persegi (sisi = %.2f)%nLuas     = %.2f%nKeliling = %.2f",
                    val1, val1 * val1, 4 * val1);
            case "Persegi Panjang" -> String.format("Persegi Panjang (p=%.2f, l=%.2f)%nLuas     = %.2f%nKeliling = %.2f",
                    val1, val2, val1 * val2, 2 * (val1 + val2));
            case "Segitiga" -> String.format("Segitiga (alas=%.2f, tinggi=%.2f)%nLuas = %.2f",
                    val1, val2, 0.5 * val1 * val2);
            case "Lingkaran" -> String.format("Lingkaran (r = %.2f)%nLuas     = %.2f%nKeliling = %.2f",
                    val1, Math.PI * val1 * val1, 2 * Math.PI * val1);
            default -> throw new IllegalArgumentException("Bangun datar tidak valid: " + shape);
        };
    }

    public static boolean authenticate(String username, String password) {
        if (username == null || password == null) {
            return false;
        }
        String u = username.trim();
        return (u.equals("admin") && password.equals("java21"))
                || (u.equals("user") && password.equals("logic123"));
    }

    public static String calculateCashierReceipt(String itemName, double price, int qty, double payment) {
        if (price <= 0 || qty <= 0) {
            throw new IllegalArgumentException("Harga dan jumlah barang harus lebih dari 0.");
        }
        double subtotal = price * qty;
        double discount = subtotal >= 100_000 ? subtotal * 0.10 : 0.0;
        double afterDiscount = subtotal - discount;
        double tax = afterDiscount * 0.11;
        double total = afterDiscount + tax;

        if (payment < total) {
            throw new IllegalArgumentException(
                    "Uang bayar kurang! Minimal pembayaran: " + RUPIAH.format(total));
        }
        double change = payment - total;

        return String.format(
                "=== STRUK KASIR ===%n"
                        + "Barang       : %s (x%d)%n"
                        + "Subtotal     : %s%n"
                        + "Diskon (10%%) : %s%n"
                        + "PPN (11%%)    : %s%n"
                        + "Total Bayar  : %s%n"
                        + "Tunai        : %s%n"
                        + "Kembalian    : %s",
                itemName, qty,
                RUPIAH.format(subtotal),
                RUPIAH.format(discount),
                RUPIAH.format(tax),
                RUPIAH.format(total),
                RUPIAH.format(payment),
                RUPIAH.format(change)
        );
    }

    /**
     * Manajer CRUD mahasiswa in-memory.
     */
    public static class StudentManager {
        private final List<Student> students = new ArrayList<>();

        public StudentManager() {
            students.add(new Student("2401001", "Andi Pratama", "Informatika", 88.5));
            students.add(new Student("2401002", "Siti Rahma", "Sistem Informasi", 91.0));
        }

        public void add(Student student) {
            boolean exists = students.stream()
                    .anyMatch(s -> s.getNim().equalsIgnoreCase(student.getNim()));
            if (exists) {
                throw new IllegalArgumentException("NIM " + student.getNim() + " sudah terdaftar.");
            }
            students.add(student);
        }

        public boolean update(String nim, String name, String major, double score) {
            for (Student s : students) {
                if (s.getNim().equalsIgnoreCase(nim)) {
                    s.setName(name);
                    s.setMajor(major);
                    s.setScore(score);
                    return true;
                }
            }
            return false;
        }

        public boolean delete(String nim) {
            return students.removeIf(s -> s.getNim().equalsIgnoreCase(nim));
        }

        public List<Student> getAll() {
            return List.copyOf(students);
        }
    }

    /**
     * Manajer CRUD & peminjaman buku perpustakaan in-memory.
     */
    public static class LibraryManager {
        private final List<Book> books = new ArrayList<>();

        public LibraryManager() {
            books.add(new Book("BK-001", "Clean Code", "Robert C. Martin", false));
            books.add(new Book("BK-002", "Effective Java", "Joshua Bloch", true));
        }

        public void add(Book book) {
            boolean exists = books.stream()
                    .anyMatch(b -> b.getCode().equalsIgnoreCase(book.getCode()));
            if (exists) {
                throw new IllegalArgumentException("Kode buku " + book.getCode() + " sudah ada.");
            }
            books.add(book);
        }

        public boolean toggleBorrow(String code) {
            for (Book b : books) {
                if (b.getCode().equalsIgnoreCase(code)) {
                    b.setBorrowed(!b.isBorrowed());
                    return true;
                }
            }
            return false;
        }

        public boolean delete(String code) {
            return books.removeIf(b -> b.getCode().equalsIgnoreCase(code));
        }

        public List<Book> getAll() {
            return List.copyOf(books);
        }
    }
}
