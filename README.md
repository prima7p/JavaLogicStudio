# JavaLogic Studio

**JavaLogic Studio** adalah aplikasi desktop pembelajaran dan pengembangan logika pemrograman berbasis **Java 21** dan **Java Swing** untuk Windows 64-bit. Aplikasi ini dirancang dengan arsitektur **Object-Oriented Programming (OOP)** yang bersih untuk membantu pengguna memahami dasar Java, logika pemrograman, OOP, algoritma, struktur data, contoh program nyata, dan latihan kuis interaktif.

---

## Fitur Utama

1. **Dashboard Modern**
   - Branding JavaLogic Studio dengan navigasi sidebar gelap (`#1E293B`) dan aksen biru langit (`#38BDF8`).
   - Statistik progres belajar keseluruhan, jumlah materi selesai, skor kuis terbaik, dan total program yang dijalankan.
   - Kartu akses cepat ke seluruh modul pembelajaran dan praktikum.
2. **Basic Java Programming (7 Materi)**
   - Variable dan Data Types, Operator, Input dan Output, String, Array, Method, Conditional Statement.
3. **Logic Programming (8 Materi)**
   - If / Else If / Else, Switch Case (Java 21 arrow expression), For Loop, While Loop, Do While, Nested Loop, Boolean Logic, Logical Operators.
4. **Object-Oriented Programming (7 Materi)**
   - Class dan Object, Constructor, Encapsulation, Inheritance, Polymorphism, Abstraction, Interface.
5. **Algorithm & Data Structure (9 Materi + Lab Interaktif)**
   - Materi lengkap: Searching Algorithm, Sorting Algorithm, Linear Search, Binary Search, Bubble Sort, Selection Sort, Stack, Queue, Linked List.
   - **Algorithm Lab**: Simulasi langsung dengan jejak langkah (trace) untuk Linear/Binary Search dan Bubble/Selection Sort, serta visualizer interaktif untuk Stack (LIFO), Queue (FIFO), dan Linked List.
6. **Java Code Examples (8 Program Interaktif)**
   1. Kalkulator Sederhana
   2. Program Bilangan Ganjil dan Genap
   3. Program Penentu Nilai Mahasiswa
   4. Program Menghitung Luas Bangun Datar
   5. Program Sistem Login Sederhana (`admin` / `java21` atau `user` / `logic123`)
   6. Program Manajemen Data Mahasiswa (CRUD)
   7. Program Kasir Sederhana (diskon & PPN otomatis)
   8. Program Pengelolaan Perpustakaan (CRUD + pinjam/kembali)
7. **Practice & Quiz**
   - 12 soal pilihan ganda terbagi dalam tingkat kesulitan **Easy**, **Medium**, dan **Hard**.
   - Penilaian otomatis, penanda jawaban benar/salah, dan pembahasan detail untuk setiap soal.
   - Progres belajar tersimpan otomatis secara lokal di `%USERPROFILE%\.javalogic-studio\progress.properties`.

---

## Struktur Proyek

```text
JavaLogicStudio/
├── pom.xml
├── build.bat
├── run.bat
├── README.md
├── docs/
│   └── ARCHITECTURE.md
└── src/
    ├── main/
    │   ├── java/com/javalogic/
    │   │   ├── Main.java
    │   │   ├── config/          # AppConfig, Theme
    │   │   ├── models/          # Lesson, QuizQuestion, CodeExample, Student, Book, UserProgress
    │   │   ├── services/        # Repositories, ProgressService, ValidationService
    │   │   ├── algorithms/      # Searching, Sorting, CustomStack, CustomQueue, CustomLinkedList
    │   │   ├── controllers/     # AppController, ProgressController, QuizController
    │   │   ├── utils/           # JavaSyntaxHighlighter, SampleProgramsRunner, UIHelper
    │   │   └── views/           # MainFrame, SidebarPanel, Dashboard, Lesson, Lab, Examples, Quiz
    │   └── resources/
    │       ├── icons/
    │       └── styles/theme.properties
    └── test/java/com/javalogic/
        ├── AlgorithmsTest.java
        ├── ServicesAndValidationTest.java
        ├── SampleProgramsTest.java
        └── TestRunner.java
```

---

## Prasyarat

- **JDK 21 atau lebih baru** (diuji dengan `--release 21` di Windows 64-bit).
- **Apache Maven** (opsional, karena tersedia skrip `build.bat` dan `run.bat` langsung).

---

## Cara Menjalankan di Windows 64-bit

### Opsi 1: Menggunakan Skrip Batch (Tanpa Perlu Maven)
```bat
build.bat
run.bat
```

### Opsi 2: Menggunakan Maven
```bash
mvn clean compile
mvn exec:java
```

### Opsi 3: Menjalankan Pengujian Otomatis
```bat
javac --release 21 -encoding UTF-8 -cp target\classes -d target\test-classes src\test\java\com\javalogic\*.java
java -cp "target\classes;target\test-classes" com.javalogic.TestRunner
```

---

## Skema Warna UI

| Peran | Hex |
| --- | --- |
| Primary | `#2563EB` |
| Secondary (Sidebar) | `#1E293B` |
| Background | `#F8FAFC` |
| Accent | `#38BDF8` |
| Text | `#0F172A` |
