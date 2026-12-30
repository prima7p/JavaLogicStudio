package com.javalogic.services;

import com.javalogic.models.Lesson;
import com.javalogic.models.LessonCategory;

import java.util.ArrayList;
import java.util.List;

/**
 * Repositori seluruh materi pembelajaran JavaLogic Studio:
 * - Basic Java Programming (7 materi)
 * - Logic Programming (8 materi)
 * - Object-Oriented Programming (7 materi)
 * - Algorithm and Data Structure (9 materi)
 */
public class LessonRepository {
    private final List<Lesson> lessons = new ArrayList<>();

    public LessonRepository() {
        loadBasicJavaLessons();
        loadLogicLessons();
        loadOopLessons();
        loadAlgorithmLessons();
    }

    public List<Lesson> getAllLessons() {
        return List.copyOf(lessons);
    }

    public List<Lesson> getByCategory(LessonCategory category) {
        return lessons.stream()
                .filter(l -> l.getCategory() == category)
                .toList();
    }

    public int countByCategory(LessonCategory category) {
        return (int) lessons.stream()
                .filter(l -> l.getCategory() == category)
                .count();
    }

    private void loadBasicJavaLessons() {
        lessons.add(new Lesson(
                "basic-vars",
                "Variable dan Data Types",
                LessonCategory.BASIC_JAVA,
                "Memahami tipe data primitif dan referensi serta cara mendeklarasikan variabel di Java.",
                "Java adalah bahasa bertipe statis (strongly typed). Setiap variabel harus dideklarasikan tipe datanya.\n\n"
                        + "Tipe data primitif utama:\n"
                        + "• int    : bilangan bulat 32-bit (contoh: 42)\n"
                        + "• long   : bilangan bulat 64-bit (contoh: 100_000L)\n"
                        + "• double : bilangan desimal 64-bit (contoh: 3.14)\n"
                        + "• boolean: nilai logika true / false\n"
                        + "• char   : satu karakter Unicode (contoh: 'A')\n\n"
                        + "Tipe data referensi seperti String, Array, dan objek class menyimpan referensi ke heap memory.",
                """
                        public class VariablesDemo {
                            public static void main(String[] args) {
                                int umur = 20;
                                double ipk = 3.85;
                                char grade = 'A';
                                boolean aktif = true;
                                String nama = "Budi Santoso";

                                System.out.println("Nama  : " + nama);
                                System.out.println("Umur  : " + umur + " tahun");
                                System.out.println("IPK   : " + ipk + " (" + grade + ")");
                                System.out.println("Aktif : " + aktif);
                            }
                        }""",
                "Nama  : Budi Santoso\nUmur  : 20 tahun\nIPK   : 3.85 (A)\nAktif : true"
        ));

        lessons.add(new Lesson(
                "basic-operators",
                "Operator",
                LessonCategory.BASIC_JAVA,
                "Mengenal operator aritmatika, assignment, perbandingan, dan unary.",
                "Operator digunakan untuk melakukan operasi terhadap nilai atau variabel:\n\n"
                        + "• Aritmatika  : +, -, *, /, % (modulo/sisa bagi)\n"
                        + "• Assignment  : =, +=, -=, *=, /=\n"
                        + "• Perbandingan: ==, !=, >, <, >=, <=\n"
                        + "• Unary       : ++ (increment), -- (decrement), !\n\n"
                        + "Hati-hati pada pembagian integer: 7 / 2 menghasilkan 3, bukan 3.5. Gunakan double (7.0 / 2) untuk hasil desimal.",
                """
                        public class OperatorsDemo {
                            public static void main(String[] args) {
                                int a = 15, b = 4;
                                System.out.println("a + b = " + (a + b));
                                System.out.println("a - b = " + (a - b));
                                System.out.println("a * b = " + (a * b));
                                System.out.println("a / b (int)    = " + (a / b));
                                System.out.println("a / b (double) = " + ((double) a / b));
                                System.out.println("a % b = " + (a % b));
                                System.out.println("a > b ? " + (a > b));
                            }
                        }""",
                "a + b = 19\na - b = 11\na * b = 60\na / b (int)    = 3\na / b (double) = 3.75\na % b = 3\na > b ? true"
        ));

        lessons.add(new Lesson(
                "basic-io",
                "Input dan Output",
                LessonCategory.BASIC_JAVA,
                "Membaca input pengguna dengan Scanner dan memformat output ke konsol.",
                "Output standar di Java menggunakan System.out.println(), System.out.print(), dan System.out.printf() untuk format rapi.\n\n"
                        + "Untuk membaca input konsol, gunakan class java.util.Scanner:\n"
                        + "• nextLine()   : membaca satu baris teks\n"
                        + "• nextInt()    : membaca bilangan bulat\n"
                        + "• nextDouble() : membaca bilangan desimal\n\n"
                        + "Selalu tutup Scanner (atau gunakan try-with-resources) setelah selesai digunakan.",
                """
                        import java.util.Scanner;

                        public class InputOutputDemo {
                            public static void main(String[] args) {
                                try (Scanner scanner = new Scanner(System.in)) {
                                    System.out.print("Masukkan nama: ");
                                    String nama = scanner.nextLine();
                                    System.out.print("Masukkan nilai: ");
                                    double nilai = scanner.nextDouble();

                                    System.out.printf("Halo %s, nilai Anda adalah %.2f%n", nama, nilai);
                                }
                            }
                        }""",
                "Masukkan nama: Siti\nMasukkan nilai: 88.5\nHalo Siti, nilai Anda adalah 88.50"
        ));

        lessons.add(new Lesson(
                "basic-string",
                "String",
                LessonCategory.BASIC_JAVA,
                "Manipulasi teks menggunakan method bawaan String yang immutable.",
                "String di Java bersifat immutable (tidak dapat diubah setelah dibuat). Setiap operasi seperti toUpperCase() atau replace() mengembalikan objek String baru.\n\n"
                        + "Method penting:\n"
                        + "• length()          : panjang karakter\n"
                        + "• equals()          : membandingkan isi teks (JANGAN pakai ==)\n"
                        + "• equalsIgnoreCase(): bandingkan tanpa peduli huruf besar/kecil\n"
                        + "• substring()       : memotong sebagian teks\n"
                        + "• trim(), split()   : merapikan spasi dan memecah teks",
                """
                        public class StringDemo {
                            public static void main(String[] args) {
                                String teks = "  JavaLogic Studio  ".trim();
                                System.out.println("Teks       : " + teks);
                                System.out.println("Panjang    : " + teks.length());
                                System.out.println("Uppercase  : " + teks.toUpperCase());
                                System.out.println("Mengandung : " + teks.contains("Logic"));
                                System.out.println("Sama?      : " + teks.equalsIgnoreCase("javalogic studio"));
                            }
                        }""",
                "Teks       : JavaLogic Studio\nPanjang    : 16\nUppercase  : JAVALOGIC STUDIO\nMengandung : true\nSama?      : true"
        ));

        lessons.add(new Lesson(
                "basic-array",
                "Array",
                LessonCategory.BASIC_JAVA,
                "Menyimpan kumpulan data bertipe sama dalam satu struktur berindeks.",
                "Array memiliki ukuran tetap (fixed length) yang ditentukan saat pembuatan. Indeks selalu dimulai dari 0 hingga length - 1.\n\n"
                        + "Keunggulan array:\n"
                        + "• Akses elemen sangat cepat O(1) melalui indeks.\n"
                        + "• Mudah diiterasi menggunakan for loop atau enhanced for-each.\n"
                        + "• Mendukung array multidimensi (misalnya matriks int[][]).",
                """
                        public class ArrayDemo {
                            public static void main(String[] args) {
                                int[] nilai = {80, 92, 75, 88, 95};
                                int total = 0;

                                for (int n : nilai) {
                                    total += n;
                                }

                                double rataRata = (double) total / nilai.length;
                                System.out.println("Jumlah data : " + nilai.length);
                                System.out.println("Total nilai : " + total);
                                System.out.printf("Rata-rata   : %.2f%n", rataRata);
                            }
                        }""",
                "Jumlah data : 5\nTotal nilai : 430\nRata-rata   : 86.00"
        ));

        lessons.add(new Lesson(
                "basic-method",
                "Method",
                LessonCategory.BASIC_JAVA,
                "Memecah logika program menjadi blok fungsi yang reusable dan rapi.",
                "Method membantu menerapkan prinsip DRY (Don't Repeat Yourself). Setiap method memiliki:\n"
                        + "• Access modifier (public, private, protected)\n"
                        + "• Return type (void jika tidak mengembalikan nilai)\n"
                        + "• Nama method (camelCase)\n"
                        + "• Parameter input\n\n"
                        + "Java juga mendukung Method Overloading: beberapa method dengan nama sama namun daftar parameter berbeda.",
                """
                        public class MethodDemo {
                            public static int tambah(int a, int b) {
                                return a + b;
                            }

                            public static double tambah(double a, double b) {
                                return a + b;
                            }

                            public static void main(String[] args) {
                                System.out.println("Int    : " + tambah(10, 20));
                                System.out.println("Double : " + tambah(3.5, 4.2));
                            }
                        }""",
                "Int    : 30\nDouble : 7.7"
        ));

        lessons.add(new Lesson(
                "basic-conditional",
                "Conditional Statement",
                LessonCategory.BASIC_JAVA,
                "Mengambil keputusan program berdasarkan kondisi logika true atau false.",
                "Conditional statement menentukan alur eksekusi berdasarkan ekspresi boolean.\n\n"
                        + "Bentuk umum di Java:\n"
                        + "• if (kondisi) { ... }\n"
                        + "• if (...) { ... } else { ... }\n"
                        + "• Ternary operator: kondisi ? nilaiTrue : nilaiFalse\n\n"
                        + "Gunakan conditional statement untuk validasi input, klasifikasi nilai, dan kontrol alur bisnis.",
                """
                        public class ConditionalDemo {
                            public static void main(String[] args) {
                                int nilai = 82;
                                String status = (nilai >= 75) ? "LULUS" : "REMIDI";
                                System.out.println("Nilai  : " + nilai);
                                System.out.println("Status : " + status);
                            }
                        }""",
                "Nilai  : 82\nStatus : LULUS"
        ));
    }

    private void loadLogicLessons() {
        lessons.add(new Lesson(
                "logic-if-else",
                "If, Else If, Else",
                LessonCategory.LOGIC,
                "Percabangan bertingkat untuk menangani banyak rentang kondisi.",
                "Gunakan if - else if - else ketika ada lebih dari dua kemungkinan kondisi.\n"
                        + "Evaluasi dilakukan berurutan dari atas ke bawah. Begitu satu kondisi bernilai true, blok lainnya dilewati.\n"
                        + "Blok else di akhir berfungsi sebagai fallback bila tidak ada kondisi yang terpenuhi.",
                """
                        public class IfElseDemo {
                            public static String konversiGrade(int skor) {
                                if (skor >= 85) {
                                    return "A";
                                } else if (skor >= 75) {
                                    return "B";
                                } else if (skor >= 65) {
                                    return "C";
                                } else if (skor >= 50) {
                                    return "D";
                                } else {
                                    return "E";
                                }
                            }

                            public static void main(String[] args) {
                                System.out.println("Skor 90 -> " + konversiGrade(90));
                                System.out.println("Skor 72 -> " + konversiGrade(72));
                            }
                        }""",
                "Skor 90 -> A\nSkor 72 -> C"
        ));

        lessons.add(new Lesson(
                "logic-switch",
                "Switch Case",
                LessonCategory.LOGIC,
                "Percabangan modern dengan Java switch expression (arrow syntax).",
                "Sejak Java 14+ (dan sempurna di Java 21), switch mendukung expression modern dengan tanda panah (->) yang lebih aman karena tidak membutuhkan break dan bebas fall-through bug.",
                """
                        public class SwitchDemo {
                            public static String namaHari(int kode) {
                                return switch (kode) {
                                    case 1 -> "Senin";
                                    case 2 -> "Selasa";
                                    case 3 -> "Rabu";
                                    case 4 -> "Kamis";
                                    case 5 -> "Jumat";
                                    case 6, 7 -> "Akhir Pekan";
                                    default -> "Kode tidak valid";
                                };
                            }

                            public static void main(String[] args) {
                                System.out.println("Hari 3 -> " + namaHari(3));
                                System.out.println("Hari 6 -> " + namaHari(6));
                            }
                        }""",
                "Hari 3 -> Rabu\nHari 6 -> Akhir Pekan"
        ));

        lessons.add(new Lesson(
                "logic-for",
                "For Loop",
                LessonCategory.LOGIC,
                "Perulangan dengan jumlah iterasi yang sudah diketahui pasti.",
                "For loop terdiri dari tiga bagian: inisialisasi, kondisi berhenti, dan pembaruan counter.\n"
                        + "Cocok digunakan untuk iterasi rentang angka atau indeks array.",
                """
                        public class ForLoopDemo {
                            public static void main(String[] args) {
                                int jumlah = 0;
                                for (int i = 1; i <= 5; i++) {
                                    System.out.println("Iterasi ke-" + i);
                                    jumlah += i;
                                }
                                System.out.println("Total 1..5 = " + jumlah);
                            }
                        }""",
                "Iterasi ke-1\nIterasi ke-2\nIterasi ke-3\nIterasi ke-4\nIterasi ke-5\nTotal 1..5 = 15"
        ));

        lessons.add(new Lesson(
                "logic-while",
                "While Loop",
                LessonCategory.LOGIC,
                "Perulangan yang berjalan selama kondisi bernilai true.",
                "While loop mengecek kondisi sebelum menjalankan isi blok. Jika kondisi awal false, blok tidak akan dijalankan sama sekali.\n"
                        + "Pastikan variabel kondisi berubah di dalam loop agar tidak terjadi infinite loop.",
                """
                        public class WhileLoopDemo {
                            public static void main(String[] args) {
                                int count = 5;
                                while (count > 0) {
                                    System.out.print(count + " ");
                                    count--;
                                }
                                System.out.println("Go!");
                            }
                        }""",
                "5 4 3 2 1 Go!"
        ));

        lessons.add(new Lesson(
                "logic-do-while",
                "Do While",
                LessonCategory.LOGIC,
                "Perulangan yang menjamin isi blok dijalankan minimal satu kali.",
                "Berbeda dengan while, do-while mengevaluasi kondisi di akhir blok. Sangat berguna untuk menu konsol atau validasi input yang harus tampil minimal sekali.",
                """
                        public class DoWhileDemo {
                            public static void main(String[] args) {
                                int percobaan = 1;
                                do {
                                    System.out.println("Percobaan ke-" + percobaan);
                                    percobaan++;
                                } while (percobaan <= 3);
                            }
                        }""",
                "Percobaan ke-1\nPercobaan ke-2\nPercobaan ke-3"
        ));

        lessons.add(new Lesson(
                "logic-nested-loop",
                "Nested Loop",
                LessonCategory.LOGIC,
                "Perulangan di dalam perulangan untuk pola, tabel, dan matriks 2D.",
                "Pada nested loop, setiap satu iterasi loop luar akan menjalankan seluruh iterasi loop dalam.\n"
                        + "Kompleksitas waktunya biasanya O(n²) sehingga perlu diperhatikan pada data besar.",
                """
                        public class NestedLoopDemo {
                            public static void main(String[] args) {
                                for (int baris = 1; baris <= 4; baris++) {
                                    for (int kolom = 1; kolom <= baris; kolom++) {
                                        System.out.print("* ");
                                    }
                                    System.out.println();
                                }
                            }
                        }""",
                "* \n* * \n* * * \n* * * * "
        ));

        lessons.add(new Lesson(
                "logic-boolean",
                "Boolean Logic",
                LessonCategory.LOGIC,
                "Membangun ekspresi logika benar/salah dengan hukum De Morgan & truth table.",
                "Tipe boolean hanya memiliki dua nilai: true dan false.\n"
                        + "Penerapan logika boolean yang baik membuat kondisi program mudah dibaca, misalnya menyimpan ekspresi kompleks ke variabel boolean bernama deskriptif.",
                """
                        public class BooleanLogicDemo {
                            public static void main(String[] args) {
                                int umur = 21;
                                boolean punyaKtp = true;
                                boolean syaratTerpenuhi = (umur >= 17) && punyaKtp;

                                System.out.println("Boleh mendaftar? " + syaratTerpenuhi);
                                System.out.println("Ditolak?         " + !syaratTerpenuhi);
                            }
                        }""",
                "Boleh mendaftar? true\nDitolak?         false"
        ));

        lessons.add(new Lesson(
                "logic-operators",
                "Logical Operators",
                LessonCategory.LOGIC,
                "Operator && (AND), || (OR), dan ! (NOT) dengan perilaku short-circuit.",
                "Operator logika Java:\n"
                        + "• && (AND) : true jika KEDUA kondisi true\n"
                        + "• || (OR)  : true jika SALAH SATU kondisi true\n"
                        + "• !  (NOT) : membalik nilai boolean\n\n"
                        + "Java menggunakan short-circuit evaluation: pada (A && B), jika A false maka B tidak dievaluasi.",
                """
                        public class LogicalOpsDemo {
                            public static void main(String[] args) {
                                String teks = null;
                                // Aman karena short-circuit: teks != null dievaluasi lebih dulu
                                if (teks != null && !teks.isEmpty()) {
                                    System.out.println("Panjang: " + teks.length());
                                } else {
                                    System.out.println("Teks kosong atau null (aman tanpa NPE!)");
                                }
                            }
                        }""",
                "Teks kosong atau null (aman tanpa NPE!)"
        ));
    }

    private void loadOopLessons() {
        lessons.add(new Lesson(
                "oop-class-object",
                "Class dan Object",
                LessonCategory.OOP,
                "Class sebagai cetakan (blueprint) dan Object sebagai instance nyata.",
                "Dalam OOP, Class mendefinisikan atribut (state) dan method (behavior). Object dibuat menggunakan keyword `new`.\n"
                        + "Satu class dapat menghasilkan banyak objek dengan nilai atribut masing-masing.",
                """
                        class Mobil {
                            String merk;
                            int kecepatan;

                            void tambahKecepatan(int delta) {
                                kecepatan += delta;
                            }
                        }

                        public class ClassObjectDemo {
                            public static void main(String[] args) {
                                Mobil m1 = new Mobil();
                                m1.merk = "Honda Civic";
                                m1.tambahKecepatan(60);
                                System.out.println(m1.merk + " melaju " + m1.kecepatan + " km/jam");
                            }
                        }""",
                "Honda Civic melaju 60 km/jam"
        ));

        lessons.add(new Lesson(
                "oop-constructor",
                "Constructor",
                LessonCategory.OOP,
                "Method khusus untuk menginisialisasi objek saat pertama kali dibuat.",
                "Constructor memiliki nama yang sama dengan nama class dan tidak memiliki return type.\n"
                        + "Kita dapat membuat constructor overloading untuk memberikan nilai default maupun nilai khusus.",
                """
                        class Akun {
                            private final String pemilik;
                            private double saldo;

                            public Akun(String pemilik) {
                                this(pemilik, 0);
                            }

                            public Akun(String pemilik, double saldoAwal) {
                                this.pemilik = pemilik;
                                this.saldo = saldoAwal;
                            }

                            public String info() {
                                return pemilik + ": Rp" + saldo;
                            }
                        }""",
                "Akun(\"Rina\", 500000) -> Rina: Rp500000.0"
        ));

        lessons.add(new Lesson(
                "oop-encapsulation",
                "Encapsulation",
                LessonCategory.OOP,
                "Menyembunyikan data internal (private) dan mengaksesnya lewat getter/setter.",
                "Encapsulation melindungi integritas data objek. Dengan menjadikan field private, kita bisa menambahkan validasi di dalam setter agar state objek tidak pernah tidak valid.",
                """
                        class RekeningBank {
                            private double saldo;

                            public double getSaldo() {
                                return saldo;
                            }

                            public void setor(double jumlah) {
                                if (jumlah <= 0) {
                                    throw new IllegalArgumentException("Nominal setor harus positif");
                                }
                                saldo += jumlah;
                            }
                        }""",
                "setor(100000) -> saldo menjadi 100000.0\nsetor(-500) -> IllegalArgumentException!"
        ));

        lessons.add(new Lesson(
                "oop-inheritance",
                "Inheritance",
                LessonCategory.OOP,
                "Pewarisan atribut dan perilaku dari superclass ke subclass dengan extends.",
                "Inheritance memungkinkan penggunaan ulang kode (code reuse) dan membentuk hierarki class (hubungan IS-A). Subclass dapat memanggil constructor superclass menggunakan keyword `super`.",
                """
                        class Hewan {
                            String nama;
                            Hewan(String nama) { this.nama = nama; }
                            void makan() { System.out.println(nama + " sedang makan."); }
                        }

                        class Kucing extends Hewan {
                            Kucing(String nama) { super(nama); }
                            void suara() { System.out.println(nama + ": Meow!"); }
                        }""",
                "Kucing k = new Kucing(\"Milo\");\nMilo sedang makan.\nMilo: Meow!"
        ));

        lessons.add(new Lesson(
                "oop-polymorphism",
                "Polymorphism",
                LessonCategory.OOP,
                "Satu tipe referensi dapat memanggil implementasi method yang berbeda.",
                "Runtime polymorphism terjadi melalui Method Overriding (@Override). Objek subclass dapat disimpan dalam referensi bertipe superclass dan perilaku yang dijalankan ditentukan pada saat runtime.",
                """
                        class BangunDatar {
                            double luas() { return 0; }
                        }

                        class Persegi extends BangunDatar {
                            double sisi;
                            Persegi(double sisi) { this.sisi = sisi; }
                            @Override double luas() { return sisi * sisi; }
                        }

                        class Lingkaran extends BangunDatar {
                            double r;
                            Lingkaran(double r) { this.r = r; }
                            @Override double luas() { return Math.PI * r * r; }
                        }""",
                "Persegi(4).luas()   = 16.0\nLingkaran(7).luas() = 153.94"
        ));

        lessons.add(new Lesson(
                "oop-abstraction",
                "Abstraction",
                LessonCategory.OOP,
                "Menyederhanakan kompleksitas dengan abstract class dan abstract method.",
                "Abstract class tidak bisa diinstansiasi langsung. Ia mendefinisikan kerangka umum dan memaksa subclass mengimplementasikan abstract method yang spesifik.",
                """
                        abstract class Pembayaran {
                            abstract void proses(double jumlah);

                            void cetakStruk(double jumlah) {
                                System.out.println("Struk pembayaran: Rp" + jumlah);
                            }
                        }

                        class TransferBank extends Pembayaran {
                            @Override
                            void proses(double jumlah) {
                                System.out.println("Transfer bank sebesar Rp" + jumlah);
                                cetakStruk(jumlah);
                            }
                        }""",
                "Transfer bank sebesar Rp250000.0\nStruk pembayaran: Rp250000.0"
        ));

        lessons.add(new Lesson(
                "oop-interface",
                "Interface",
                LessonCategory.OOP,
                "Kontrak perilaku yang dapat diimplementasikan oleh banyak class.",
                "Berbeda dari inheritance tunggal, satu class di Java dapat mengimplementasikan banyak interface sekaligus (`implements A, B`). Interface sangat penting untuk desain modular dan dependency injection.",
                """
                        interface DapatDicetak {
                            void cetak();
                        }

                        class Laporan implements DapatDicetak {
                            private final String judul;
                            Laporan(String judul) { this.judul = judul; }

                            @Override
                            public void cetak() {
                                System.out.println("Mencetak laporan: " + judul);
                            }
                        }""",
                "Mencetak laporan: Progres Semester Ganjil"
        ));
    }

    private void loadAlgorithmLessons() {
        lessons.add(new Lesson(
                "algo-searching",
                "Searching Algorithm",
                LessonCategory.ALGORITHMS,
                "Konsep dasar pencarian elemen dalam kumpulan data.",
                "Searching algorithm bertujuan menemukan posisi (indeks) suatu nilai target di dalam struktur data.\n\n"
                        + "Dua pendekatan utama:\n"
                        + "• Linear Search : memeriksa satu per satu, cocok untuk data belum terurut.\n"
                        + "• Binary Search : membagi ruang pencarian menjadi dua, jauh lebih cepat O(log n) tetapi data WAJIB terurut.",
                """
                        // Perbandingan kompleksitas waktu:
                        // Linear Search : Best O(1), Average O(n), Worst O(n)
                        // Binary Search : Best O(1), Average O(log n), Worst O(log n)
                        // Gunakan tab 'Algorithm Lab' untuk simulasi langkah demi langkah!""",
                "Coba jalankan simulasi langsung pada menu Algorithm Lab."
        ));

        lessons.add(new Lesson(
                "algo-sorting",
                "Sorting Algorithm",
                LessonCategory.ALGORITHMS,
                "Konsep pengurutan data untuk mempercepat pencarian dan analisis.",
                "Sorting mengatur elemen data secara menaik (ascending) atau menurun (descending).\n\n"
                        + "Algoritma dasar yang wajib dikuasai:\n"
                        + "• Bubble Sort    : menukar elemen bersebelahan yang salah urutan.\n"
                        + "• Selection Sort : memilih elemen terkecil lalu menempatkannya di posisi depan.",
                """
                        // Kompleksitas waktu:
                        // Bubble Sort    : O(n^2) worst/avg, O(n) best (dengan optimasi flag swapped)
                        // Selection Sort : O(n^2) untuk semua kasus, namun jumlah swap minimal O(n)""",
                "Coba jalankan simulasi langsung pada menu Algorithm Lab."
        ));

        lessons.add(new Lesson(
                "algo-linear-search",
                "Linear Search",
                LessonCategory.ALGORITHMS,
                "Mencari target dengan menelusuri elemen dari indeks 0 sampai akhir.",
                "Linear Search sangat sederhana dan bekerja pada array terurut maupun tidak terurut. Mengembalikan indeks elemen jika ditemukan, atau -1 jika tidak ditemukan.",
                """
                        public static int linearSearch(int[] arr, int target) {
                            for (int i = 0; i < arr.length; i++) {
                                if (arr[i] == target) {
                                    return i;
                                }
                            }
                            return -1;
                        }""",
                "arr = [12, 7, 25, 4, 19], target = 25 -> Ditemukan di indeks 2"
        ));

        lessons.add(new Lesson(
                "algo-binary-search",
                "Binary Search",
                LessonCategory.ALGORITHMS,
                "Pencarian cepat divide-and-conquer pada array yang sudah terurut.",
                "Binary Search selalu memeriksa elemen tengah (mid). Jika target lebih kecil dari arr[mid], cari di sisi kiri; jika lebih besar, cari di sisi kanan.\n"
                        + "Gunakan `low + (high - low) / 2` untuk menghindari integer overflow.",
                """
                        public static int binarySearch(int[] sortedArr, int target) {
                            int low = 0, high = sortedArr.length - 1;
                            while (low <= high) {
                                int mid = low + (high - low) / 2;
                                if (sortedArr[mid] == target) return mid;
                                if (sortedArr[mid] < target) low = mid + 1;
                                else high = mid - 1;
                            }
                            return -1;
                        }""",
                "sortedArr = [4, 7, 12, 19, 25], target = 19 -> Ditemukan di indeks 3"
        ));

        lessons.add(new Lesson(
                "algo-bubble-sort",
                "Bubble Sort",
                LessonCategory.ALGORITHMS,
                "Mengurutkan data dengan menukar pasangan bersebelahan secara berulang.",
                "Pada setiap pass, elemen terbesar akan 'menggelembung' ke posisi paling akhir. Dengan flag `swapped`, algoritma berhenti lebih cepat jika array sudah terurut.",
                """
                        public static void bubbleSort(int[] arr) {
                            int n = arr.length;
                            for (int i = 0; i < n - 1; i++) {
                                boolean swapped = false;
                                for (int j = 0; j < n - 1 - i; j++) {
                                    if (arr[j] > arr[j + 1]) {
                                        int temp = arr[j];
                                        arr[j] = arr[j + 1];
                                        arr[j + 1] = temp;
                                        swapped = true;
                                    }
                                }
                                if (!swapped) break;
                            }
                        }""",
                "[64, 34, 25, 12] -> [12, 25, 34, 64]"
        ));

        lessons.add(new Lesson(
                "algo-selection-sort",
                "Selection Sort",
                LessonCategory.ALGORITHMS,
                "Mencari elemen terkecil pada bagian belum terurut lalu menukarnya.",
                "Selection Sort membagi array menjadi dua bagian: bagian terurut di kiri dan belum terurut di kanan. Di setiap iterasi, elemen terkecil dari sisi kanan dipilih dan ditukar ke posisi paling kiri sisi kanan.",
                """
                        public static void selectionSort(int[] arr) {
                            int n = arr.length;
                            for (int i = 0; i < n - 1; i++) {
                                int minIdx = i;
                                for (int j = i + 1; j < n; j++) {
                                    if (arr[j] < arr[minIdx]) minIdx = j;
                                }
                                int temp = arr[minIdx];
                                arr[minIdx] = arr[i];
                                arr[i] = temp;
                            }
                        }""",
                "[29, 10, 14, 37, 13] -> [10, 13, 14, 29, 37]"
        ));

        lessons.add(new Lesson(
                "ds-stack",
                "Stack",
                LessonCategory.ALGORITHMS,
                "Struktur data LIFO (Last In, First Out) — tumpukan.",
                "Elemen yang terakhir masuk adalah yang pertama keluar.\n"
                        + "Operasi utama: push() menambah ke puncak, pop() menghapus dari puncak, peek() melihat puncak.\n"
                        + "Contoh nyata: tombol Undo/Redo, call stack pemrograman.",
                """
                        // Operasi Stack (LIFO):
                        stack.push("A"); // [A]
                        stack.push("B"); // [A, B]
                        stack.peek();    // "B"
                        stack.pop();     // mengembalikan "B", sisa [A]""",
                "Push A, Push B, Pop -> B"
        ));

        lessons.add(new Lesson(
                "ds-queue",
                "Queue",
                LessonCategory.ALGORITHMS,
                "Struktur data FIFO (First In, First Out) — antrean.",
                "Elemen yang pertama masuk adalah yang pertama dilayani.\n"
                        + "Operasi utama: enqueue() menambah ke belakang, dequeue() mengambil dari depan, peek() melihat elemen depan.\n"
                        + "Contoh nyata: antrean printer, antrean layanan pelanggan.",
                """
                        // Operasi Queue (FIFO):
                        queue.enqueue("Pelanggan 1"); // [Pelanggan 1]
                        queue.enqueue("Pelanggan 2"); // [Pelanggan 1, Pelanggan 2]
                        queue.dequeue();              // "Pelanggan 1", sisa [Pelanggan 2]""",
                "Enqueue 1, Enqueue 2, Dequeue -> Pelanggan 1"
        ));

        lessons.add(new Lesson(
                "ds-linked-list",
                "Linked List",
                LessonCategory.ALGORITHMS,
                "Kumpulan node yang saling terhubung melalui referensi (pointer next).",
                "Berbeda dengan array, elemen Linked List tidak disimpan secara bersebelahan di memori. Setiap node menyimpan data dan pointer ke node berikutnya.\n"
                        + "Keunggulan: penyisipan dan penghapusan di kepala (head) sangat cepat O(1).",
                """
                        class Node<T> {
                            T data;
                            Node<T> next;
                            Node(T data) { this.data = data; }
                        }
                        // [10] -> [20] -> [30] -> null""",
                "Add 10, Add 20, Add 30 -> 10 -> 20 -> 30 -> null"
        ));
    }
}
