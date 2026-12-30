package com.javalogic.services;

import com.javalogic.models.Difficulty;
import com.javalogic.models.QuizQuestion;

import java.util.List;

/**
 * Repositori soal latihan dan kuis pilihan ganda lengkap
 * dengan tingkat kesulitan Easy, Medium, dan Hard serta pembahasan.
 */
public class QuizRepository {
    private final List<QuizQuestion> questions;

    public QuizRepository() {
        this.questions = List.of(
                // EASY
                new QuizQuestion(
                        "q-easy-1",
                        "Basic Java",
                        Difficulty.EASY,
                        "Tipe data primitif manakah yang digunakan untuk menyimpan nilai true atau false di Java?",
                        List.of("int", "boolean", "char", "String"),
                        1,
                        "Tipe data `boolean` hanya dapat menampung dua nilai logika: `true` atau `false`."
                ),
                new QuizQuestion(
                        "q-easy-2",
                        "Basic Java",
                        Difficulty.EASY,
                        "Berapakah hasil dari ekspresi Java: `10 % 3` ?",
                        List.of("3", "3.33", "1", "0"),
                        2,
                        "Operator modulo `%` mengembalikan sisa bagi. 10 dibagi 3 adalah 3 dengan sisa 1."
                ),
                new QuizQuestion(
                        "q-easy-3",
                        "Logic",
                        Difficulty.EASY,
                        "Perulangan manakah yang menjamin blok kode dijalankan minimal satu kali?",
                        List.of("for", "while", "do-while", "enhanced for"),
                        2,
                        "Pada `do-while`, kondisi diperiksa di akhir blok sehingga isi perulangan selalu dijalankan minimal sekali."
                ),
                new QuizQuestion(
                        "q-easy-4",
                        "Basic Java",
                        Difficulty.EASY,
                        "Indeks pertama dari sebuah Array di Java selalu dimulai dari angka...",
                        List.of("0", "1", "-1", "tergantung deklarasi"),
                        0,
                        "Array di Java menggunakan zero-based indexing, sehingga elemen pertama berada di indeks 0."
                ),

                // MEDIUM
                new QuizQuestion(
                        "q-med-1",
                        "Basic Java",
                        Difficulty.MEDIUM,
                        "Cara yang benar untuk membandingkan isi dua objek String `a` dan `b` adalah...",
                        List.of("a == b", "a.equals(b)", "a.compare(b)", "a === b"),
                        1,
                        "Operator `==` membandingkan referensi memori, sedangkan `.equals()` membandingkan isi karakter String."
                ),
                new QuizQuestion(
                        "q-med-2",
                        "OOP",
                        Difficulty.MEDIUM,
                        "Prinsip OOP yang menyembunyikan field dengan modifier `private` dan menyediakan getter/setter disebut...",
                        List.of("Polymorphism", "Inheritance", "Encapsulation", "Abstraction"),
                        2,
                        "Encapsulation menjaga keamanan dan integritas data dengan membatasi akses langsung ke field internal objek."
                ),
                new QuizQuestion(
                        "q-med-3",
                        "Algorithm & DS",
                        Difficulty.MEDIUM,
                        "Struktur data yang menggunakan prinsip LIFO (Last In, First Out) adalah...",
                        List.of("Queue", "Stack", "Array", "Linked List"),
                        1,
                        "Stack (tumpukan) selalu mengeluarkan elemen yang terakhir dimasukkan (pop dari puncak/top)."
                ),
                new QuizQuestion(
                        "q-med-4",
                        "Logic",
                        Difficulty.MEDIUM,
                        "Apa hasil dari ekspresi boolean: `(5 > 3) && !(4 < 2)` ?",
                        List.of("true", "false", "Error kompilasi", "null"),
                        0,
                        "(5 > 3) bernilai true. (4 < 2) bernilai false, lalu dinegasikan `!` menjadi true. `true && true` = true."
                ),

                // HARD
                new QuizQuestion(
                        "q-hard-1",
                        "Algorithm & DS",
                        Difficulty.HARD,
                        "Berapakah kompleksitas waktu kasus terburuk (worst-case) dari Binary Search pada array terurut berukuran n?",
                        List.of("O(1)", "O(log n)", "O(n)", "O(n log n)"),
                        1,
                        "Binary Search memotong setengah ruang pencarian di setiap iterasi, sehingga kompleksitasnya O(log n)."
                ),
                new QuizQuestion(
                        "q-hard-2",
                        "Algorithm & DS",
                        Difficulty.HARD,
                        "Syarat mutlak sebelum menjalankan algoritma Binary Search pada sebuah array adalah...",
                        List.of("Panjang array harus genap", "Data harus unik tanpa duplikat", "Data harus sudah terurut", "Data harus bertipe int"),
                        2,
                        "Binary Search membandingkan target dengan elemen tengah untuk membuang separuh sisi pencarian; ini hanya valid jika data sudah terurut."
                ),
                new QuizQuestion(
                        "q-hard-3",
                        "OOP",
                        Difficulty.HARD,
                        "Di Java, satu class dapat mewarisi berapa superclass (dengan `extends`) dan mengimplementasikan berapa interface?",
                        List.of("Banyak superclass, 1 interface", "1 superclass, banyak interface", "Banyak superclass, banyak interface", "1 superclass, 1 interface"),
                        1,
                        "Java menerapkan single inheritance untuk class (`extends`) guna menghindari diamond problem, namun mendukung multiple implementation untuk `interface`."
                ),
                new QuizQuestion(
                        "q-hard-4",
                        "Algorithm & DS",
                        Difficulty.HARD,
                        "Pada Bubble Sort dengan optimasi flag `swapped`, berapa kompleksitas waktu terbaiknya (best-case) ketika array sudah terurut?",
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
