package com.javalogic.services;

import com.javalogic.models.CodeExample;

import java.util.List;

/**
 * Repositori 8 contoh program Java klasik yang lengkap dan interaktif.
 */
public class CodeExampleRepository {
    private final List<CodeExample> examples;

    public CodeExampleRepository() {
        this.examples = List.of(
                new CodeExample(
                        "calculator",
                        "1. Kalkulator Sederhana",
                        "Aritmatika",
                        "Melakukan operasi tambah, kurang, kali, bagi, dan modulo dengan proteksi pembagian nol.",
                        """
                                public class Kalkulator {
                                    public static double hitung(double a, double b, String op) {
                                        return switch (op) {
                                            case "+" -> a + b;
                                            case "-" -> a - b;
                                            case "*" -> a * b;
                                            case "/" -> {
                                                if (b == 0) throw new ArithmeticException("Pembagian dengan nol!");
                                                yield a / b;
                                            }
                                            case "%" -> {
                                                if (b == 0) throw new ArithmeticException("Modulo dengan nol!");
                                                yield a % b;
                                            }
                                            default -> throw new IllegalArgumentException("Operator tidak dikenal");
                                        };
                                    }
                                }"""
                ),
                new CodeExample(
                        "odd-even",
                        "2. Bilangan Ganjil & Genap",
                        "Logika",
                        "Menentukan apakah sebuah bilangan bulat merupakan bilangan ganjil atau genap serta positif/negatif/nol.",
                        """
                                public class GanjilGenap {
                                    public static String cek(int angka) {
                                        String paritas = (angka % 2 == 0) ? "GENAP" : "GANJIL";
                                        String tanda = (angka > 0) ? "Positif"
                                                : (angka < 0) ? "Negatif" : "Nol";
                                        return angka + " adalah bilangan " + paritas + " (" + tanda + ")";
                                    }
                                }"""
                ),
                new CodeExample(
                        "student-grade",
                        "3. Penentu Nilai Mahasiswa",
                        "Percabangan",
                        "Menghitung nilai akhir berbobot (Tugas 20%, UTS 35%, UAS 45%) lalu mengonversi ke grade A-E.",
                        """
                                public class NilaiMahasiswa {
                                    public static String evaluasi(String nama, double tugas, double uts, double uas) {
                                        double akhir = (tugas * 0.20) + (uts * 0.35) + (uas * 0.45);
                                        String grade;
                                        if (akhir >= 85) grade = "A";
                                        else if (akhir >= 75) grade = "B";
                                        else if (akhir >= 65) grade = "C";
                                        else if (akhir >= 50) grade = "D";
                                        else grade = "E";

                                        String status = akhir >= 65 ? "LULUS" : "TIDAK LULUS";
                                        return String.format("%s | Akhir: %.2f | Grade: %s (%s)", nama, akhir, grade, status);
                                    }
                                }"""
                ),
                new CodeExample(
                        "shape-area",
                        "4. Luas Bangun Datar",
                        "Matematika",
                        "Menghitung luas dan keliling Persegi, Persegi Panjang, Segitiga, dan Lingkaran.",
                        """
                                public class LuasBangunDatar {
                                    public static double luasPersegi(double s) { return s * s; }
                                    public static double luasPersegiPanjang(double p, double l) { return p * l; }
                                    public static double luasSegitiga(double a, double t) { return 0.5 * a * t; }
                                    public static double luasLingkaran(double r) { return Math.PI * r * r; }
                                }"""
                ),
                new CodeExample(
                        "simple-login",
                        "5. Sistem Login Sederhana",
                        "Validasi",
                        "Memvalidasi username dan password (demo: admin / java21 atau user / logic123).",
                        """
                                public class SistemLogin {
                                    public static boolean login(String username, String password) {
                                        if (username == null || password == null) return false;
                                        if (username.equals("admin") && password.equals("java21")) return true;
                                        return username.equals("user") && password.equals("logic123");
                                    }
                                }"""
                ),
                new CodeExample(
                        "student-crud",
                        "6. Manajemen Data Mahasiswa",
                        "CRUD & OOP",
                        "Operasi Create, Read, Update, Delete (CRUD) pada daftar objek Student di memori.",
                        """
                                public class ManajemenMahasiswa {
                                    private final List<Student> data = new ArrayList<>();

                                    public void tambah(Student s) { data.add(s); }
                                    public boolean hapus(String nim) {
                                        return data.removeIf(s -> s.getNim().equalsIgnoreCase(nim));
                                    }
                                    public List<Student> getSemua() { return List.copyOf(data); }
                                }"""
                ),
                new CodeExample(
                        "cashier",
                        "7. Program Kasir Sederhana",
                        "Transaksi",
                        "Menghitung subtotal, diskon otomatis (>= Rp100.000 diskon 10%), PPN 11%, total bayar, dan kembalian.",
                        """
                                public class KasirSederhana {
                                    public static double hitungTotal(double harga, int qty) {
                                        double subtotal = harga * qty;
                                        double diskon = (subtotal >= 100_000) ? subtotal * 0.10 : 0;
                                        double setelahDiskon = subtotal - diskon;
                                        double ppn = setelahDiskon * 0.11;
                                        return setelahDiskon + ppn;
                                    }
                                }"""
                ),
                new CodeExample(
                        "library",
                        "8. Pengelolaan Perpustakaan",
                        "CRUD & OOP",
                        "Mengelola katalog buku: tambah buku, pinjam, kembalikan, dan hapus buku.",
                        """
                                public class Perpustakaan {
                                    private final List<Book> koleksi = new ArrayList<>();

                                    public void pinjam(String kode) {
                                        koleksi.stream()
                                               .filter(b -> b.getCode().equalsIgnoreCase(kode))
                                               .findFirst()
                                               .ifPresent(b -> b.setBorrowed(true));
                                    }
                                }"""
                )
        );
    }

    public List<CodeExample> getAll() {
        return examples;
    }
}
