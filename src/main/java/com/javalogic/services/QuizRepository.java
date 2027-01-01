package com.javalogic.services;

import com.javalogic.models.Difficulty;
import com.javalogic.models.QuizQuestion;

import java.util.List;

/**
 * Repositori soal ujian & kuis Java pilihan ganda lengkap dengan
 * tingkat kesulitan Easy, Medium, Hard, potongan kode IDE, dan pembahasan.
 */
public class QuizRepository {
    private final List<QuizQuestion> questions;

    public QuizRepository() {
        this.questions = List.of(
                // EASY
                new QuizQuestion(
                        "q-easy-1", "Basic Java", Difficulty.EASY,
                        "Tipe data primitif manakah yang digunakan untuk menyimpan nilai true atau false di Java?",
                        "boolean aktif = true;",
                        List.of("int", "boolean", "char", "String"),
                        1,
                        "Tipe data `boolean` hanya dapat menampung dua nilai logika: `true` atau `false`."
                ),
                new QuizQuestion(
                        "q-easy-2", "Basic Java", Difficulty.EASY,
                        "Apa output dari potongan kode Java berikut?",
                        """
                                int x = 10;
                                int y = 3;
                                System.out.println(x % y);""",
                        List.of("3", "3.33", "1", "0"),
                        2,
                        "Operator modulo `%` mengembalikan sisa bagi. 10 dibagi 3 adalah 3 dengan sisa 1."
                ),
                new QuizQuestion(
                        "q-easy-3", "Logic", Difficulty.EASY,
                        "Perulangan manakah yang menjamin blok kode dijalankan minimal satu kali?",
                        """
                                int i = 1;
                                do {
                                    System.out.println(i);
                                    i++;
                                } while (i <= 0);""",
                        List.of("for", "while", "do-while", "enhanced for"),
                        2,
                        "Pada `do-while`, kondisi diperiksa di akhir blok sehingga isi perulangan selalu dijalankan minimal sekali."
                ),
                new QuizQuestion(
                        "q-easy-4", "Basic Java", Difficulty.EASY,
                        "Indeks pertama dari sebuah Array di Java selalu dimulai dari angka...",
                        "int[] nilai = {80, 90, 100};\nSystem.out.println(nilai[0]);",
                        List.of("0", "1", "-1", "tergantung deklarasi"),
                        0,
                        "Array di Java menggunakan zero-based indexing, sehingga elemen pertama (80) berada di indeks 0."
                ),

                // MEDIUM
                new QuizQuestion(
                        "q-med-1", "Basic Java", Difficulty.MEDIUM,
                        "Cara yang benar untuk membandingkan isi dua objek String `a` dan `b` adalah...",
                        """
                                String a = new String("Java");
                                String b = new String("Java");
                                boolean sama = a.equals(b);""",
                        List.of("a == b", "a.equals(b)", "a.compare(b)", "a === b"),
                        1,
                        "Operator `==` membandingkan referensi memori, sedangkan `.equals()` membandingkan isi karakter String."
                ),
                new QuizQuestion(
                        "q-med-2", "OOP", Difficulty.MEDIUM,
                        "Prinsip OOP yang menyembunyikan field dengan modifier `private` dan menyediakan getter/setter disebut...",
                        """
                                class Vault {
                                    private int gold;
                                    public int getGold() { return gold; }
                                }""",
                        List.of("Polymorphism", "Inheritance", "Encapsulation", "Abstraction"),
                        2,
                        "Encapsulation menjaga keamanan dan integritas data dengan membatasi akses langsung ke field internal objek."
                ),
                new QuizQuestion(
                        "q-med-3", "Algorithm & DS", Difficulty.MEDIUM,
                        "Apa output dari operasi Stack berikut (prinsip LIFO)?",
                        """
                                stack.push("A");
                                stack.push("B");
                                stack.push("C");
                                System.out.println(stack.pop());""",
                        List.of("A", "B", "C", "Error"),
                        2,
                        "Stack (tumpukan) selalu mengeluarkan elemen yang terakhir dimasukkan (LIFO), yaitu \"C\"."
                ),
                new QuizQuestion(
                        "q-med-4", "Logic", Difficulty.MEDIUM,
                        "Apa hasil evaluasi ekspresi boolean berikut?",
                        "boolean hasil = (5 > 3) && !(4 < 2);\nSystem.out.println(hasil);",
                        List.of("true", "false", "Error kompilasi", "null"),
                        0,
                        "(5 > 3) bernilai true. (4 < 2) bernilai false, lalu dinegasikan `!` menjadi true. `true && true` = true."
                ),

                // HARD
                new QuizQuestion(
                        "q-hard-1", "Algorithm & DS", Difficulty.HARD,
                        "Berapakah kompleksitas waktu kasus terburuk (worst-case) dari Binary Search pada array terurut berukuran n?",
                        """
                                while (low <= high) {
                                    int mid = low + (high - low) / 2;
                                    if (arr[mid] == target) return mid;
                                    ...
                                }""",
                        List.of("O(1)", "O(log n)", "O(n)", "O(n log n)"),
                        1,
                        "Binary Search memotong setengah ruang pencarian di setiap iterasi, sehingga kompleksitasnya O(log n)."
                ),
                new QuizQuestion(
                        "q-hard-2", "Algorithm & DS", Difficulty.HARD,
                        "Syarat mutlak sebelum menjalankan algoritma Binary Search pada sebuah array adalah...",
                        null,
                        List.of("Panjang array harus genap", "Data harus unik tanpa duplikat", "Data harus sudah terurut", "Data harus bertipe int"),
                        2,
                        "Binary Search membandingkan target dengan elemen tengah untuk membuang separuh sisi pencarian; ini hanya valid jika data sudah terurut."
                ),
                new QuizQuestion(
                        "q-hard-3", "OOP", Difficulty.HARD,
                        "Di Java, satu class dapat mewarisi berapa superclass (`extends`) dan mengimplementasikan berapa interface?",
                        "class Hero extends Character implements Movable, Attacker { }",
                        List.of("Banyak superclass, 1 interface", "1 superclass, banyak interface", "Banyak superclass, banyak interface", "1 superclass, 1 interface"),
                        1,
                        "Java menerapkan single inheritance untuk class (`extends`) guna menghindari diamond problem, namun mendukung multiple implementation untuk `interface`."
                ),
                new QuizQuestion(
                        "q-hard-4", "Algorithm & DS", Difficulty.HARD,
                        "Pada Bubble Sort dengan optimasi flag `swapped`, berapa kompleksitas waktu terbaiknya (best-case) ketika array sudah terurut?",
                        """
                                for (int i = 0; i < n - 1; i++) {
                                    boolean swapped = false;
                                    // inner loop...
                                    if (!swapped) break;
                                }""",
                        List.of("O(1)", "O(n)", "O(n log n)", "O(n^2)"),
                        1,
                        "Jika tidak ada pertukaran sama sekali pada iterasi pertama, loop langsung berhenti sehingga hanya butuh satu kali pass: O(n)."
                )
        );
    }

    public List<QuizQuestion> getAll() {
        return questions;
    }

    public List<QuizQuestion> getByDifficulty(Difficulty difficulty) {
        if (difficulty == null) {
            return questions;
        }
        return questions.stream()
                .filter(q -> q.getDifficulty() == difficulty)
                .toList();
    }
}
