# Arsitektur JavaLogic Studio

JavaLogic Studio menerapkan pemisahan tanggung jawab (Separation of Concerns) bergaya **MVC (Model-View-Controller)** dengan prinsip OOP:

## 1. `config/`
- `AppConfig`: menyimpan konstanta global (nama, versi, ukuran jendela, lokasi file progres lokal).
- `Theme`: memuat palet warna dari `src/main/resources/styles/theme.properties` serta mendefinisikan font Windows modern (`Segoe UI` dan `Consolas`).

## 2. `models/`
Entitas domain murni (immutable bila memungkinkan):
- `Lesson`, `LessonCategory`: representasi materi dan kategori.
- `CodeExample`: metadata dan kode sumber 8 contoh program.
- `QuizQuestion`, `Difficulty`: soal kuis, opsi jawaban, indeks jawaban benar, dan pembahasan.
- `UserProgress`: progres belajar pengguna (materi selesai, skor kuis terbaik, total eksekusi).
- `Student`, `Book`: model data untuk contoh CRUD mahasiswa dan perpustakaan.

## 3. `services/`
- `LessonRepository`, `CodeExampleRepository`, `QuizRepository`: menyediakan konten kurikulum terstruktur.
- `ProgressService`: menyimpan dan membaca progres pengguna dari `~/.javalogic-studio/progress.properties` (zero native DLL dependency).
- `ValidationService`: validasi dan parsing input pengguna yang aman dengan pesan error yang jelas.

## 4. `algorithms/`
Implementasi algoritma dan struktur data murni (independen dari UI):
- `SearchingAlgorithms`: Linear Search & Binary Search dengan `SearchResult` berisi log langkah.
- `SortingAlgorithms`: Bubble Sort & Selection Sort dengan `SortResult` berisi statistik perbandingan dan swap.
- `CustomStack<T>`, `CustomQueue<T>`, `CustomLinkedList<T>`: struktur data generik dari nol.

## 5. `controllers/`
- `AppController`: merangkai seluruh repository, service, dan controller.
- `ProgressController`: mengelola status materi selesai, skor kuis, dan pola observer (`ChangeListener`) agar Dashboard selalu sinkron secara real-time.
- `QuizController`: mengelola filter kesulitan, navigasi soal, penyimpanan jawaban, dan penilaian otomatis.

## 6. `views/` & `views/components/`
- `MainFrame`: jendela utama menggunakan `CardLayout` untuk berpindah antar halaman secara instan tanpa flicker.
- `SidebarPanel`: navigasi gelap dengan indikator aktif.
- `DashboardPanel`: kartu statistik, bar progres keseluruhan dan per kategori, serta akses cepat.
- `LessonPanel`, `AlgorithmLabPanel`, `CodeExamplesPanel`, `QuizPanel`: panel fitur utama.
- Komponen reusable: `CardPanel`, `RoundedButton`, `CodeViewerPane`, `ProgressBarPanel`.

## 7. `utils/`
- `JavaSyntaxHighlighter`: pewarna sintaks Java berbasis regex menggunakan `StyledDocument`.
- `SampleProgramsRunner`: logika bisnis untuk 8 contoh program interaktif sehingga dapat diuji langsung melalui unit test.
- `UIHelper`: pembuat header, field input, dan dialog pesan konsisten.
