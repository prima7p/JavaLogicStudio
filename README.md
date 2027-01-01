# JavaLogic Studio 2.0

Platform pembelajaran pemrograman bergaya **2D 16-bit cozy fantasy pixel-art** dengan **2 versi lengkap** dalam satu repository:

1. **Desktop App (Java 21 + Swing/Java2D)** — 5 dunia interaktif (*Java Village*, *Logic Forest*, *OOP Academy*, *Algorithm City*, *Java Master Kingdom*), 20 misi koding Java nyata dengan eksekusi sandbox terpisah (`SafeJavaRunnerService`), Algorithm Lab, 8 Contoh Program Interaktif, Daily Quests, Badges, dan Exam & Quiz IDE.
2. **Web Platform (`web/` — React + Vite)** — Platform multi-bahasa (**Java, HTML, CSS, JavaScript, Python, PHP, Laravel, SQL & Git**) dengan hero banner pixel-art beranimasi, timeline chapter interaktif, **Lesson IDE** (live JS runtime + live HTML/CSS preview), **Build Playground**, **Exam & Quiz IDE**, **Profile & Badges**, mode **Dark/Light**, serta pemilih bahasa negara (**ID / EN / JP**).

---

## Galeri Visual & Bukti Aset Pixel-Art

### Player Avatar
<p align="center">
  <img src="src/main/resources/assets/player_avatar.jpg" alt="JavaLogic Studio Player Avatar" width="220" />
</p>

### 5 Dunia Petualangan JavaLogic Studio

| Java Village | Logic Forest |
| :---: | :---: |
| <img src="src/main/resources/assets/world_village.jpg" alt="Java Village" width="440" /> | <img src="src/main/resources/assets/world_forest.jpg" alt="Logic Forest" width="440" /> |
| *Java Fundamentals (Hello World, Variables, Math, String)* | *Conditions & Loops (if/else, switch, for, while)* |

| OOP Academy | Algorithm City |
| :---: | :---: |
| <img src="src/main/resources/assets/world_academy.jpg" alt="OOP Academy" width="440" /> | <img src="src/main/resources/assets/world_city.jpg" alt="Algorithm City" width="440" /> |
| *Object-Oriented Magic (Class, Constructor, Encapsulation, Inheritance)* | *Algorithms & Data Structures (Arrays, Search, Sort, Stack)* |

<p align="center">
  <img src="src/main/resources/assets/world_kingdom.jpg" alt="Java Master Kingdom" width="640" />
  <br />
  <em><strong>Java Master Kingdom</strong> — Advanced Java Challenges (Recursion, HashMap, Streams, Crown Challenge)</em>
</p>

---

## Bukti Foto: Quiz & Ujian (Exam & Quiz IDE)

> *Catatan: Ilustrasi preview antarmuka di bawah menampilkan tampilan fitur Exam & Quiz IDE yang diimplementasikan di `src/main/java/com/javalogic/views/QuizPanel.java` dan `web/src/components/QuizIde.jsx`.*

<p align="center">
  <img src="docs/screenshots/exam_quiz_ide.jpg" alt="JavaLogic Studio Exam & Quiz IDE" width="820" />
  <br />
  <em><strong>Exam & Quiz IDE</strong> — Countdown Timer, Navigator Soal (1–12), Snippet Kode Java, Pilihan A–D, Penilaian Otomatis, Pembahasan & Bonus XP</em>
</p>

### Rincian Soal Quiz & Ujian

#### 1. Desktop Java 21 — `QuizPanel.java` & `QuizRepository.java` (12 Soal)
| Tingkat Kesulitan | Jumlah Soal | Cakupan Materi |
| --- | :---: | --- |
| **Easy** | 4 | Tipe data `boolean`, operator modulo `%`, perulangan `do-while`, zero-based indexing Array |
| **Medium** | 4 | Perbandingan String `.equals()`, Encapsulation, Stack (LIFO), logika boolean `&&` / `!` |
| **Hard** | 4 | Kompleksitas waktu Binary Search `O(log n)`, syarat array terurut, inheritance & interface Java, optimasi Bubble Sort `O(n)` |

#### 2. Web Platform (`web/`) — `QuizIde.jsx` & `quizzes.js` (6 Soal Multi-Bahasa)
| Track | Difficulty | Topik Ujian |
| --- | :---: | --- |
| **Java** | Easy | Operator modulo (`10 % 3`) |
| **Web (CSS)** | Easy | Properti Flexbox (`display: flex`) |
| **Web (JavaScript)** | Medium | Array `.filter()` & `.length` |
| **Python** | Easy | Format string modern (`f-string`) |
| **PHP & Laravel** | Medium | Lokasi file route web (`routes/web.php`) |
| **Java** | Hard | Kompleksitas waktu Binary Search (`O(log n)`) |

### Bukti Pengujian Otomatis
```text
[PASS] AlgorithmsTest: 19 assertions passed.
[PASS] ServicesAndValidationTest: 19 assertions passed.
[PASS] SampleProgramsTest: 21 assertions passed.
[PASS] GameSystemTest: 14 assertions passed.

ALL TESTS PASSED! Total assertions: 73
```

---

## Daftar Fitur

| Platform | Fitur Utama |
| --- | --- |
| **Desktop Java 21** | Dashboard Adventure Hub, 5 Dunia Interaktif, World Map dengan jalur animasi, Sidebar dengan ikon vektor Java2D, `SafeJavaRunnerService` (proses terpisah + timeout 5 detik + `-Xmx64m`), Algorithm Lab, 8 Contoh Program, Daily Quests, Badges, Exam & Quiz IDE |
| **Web Platform (`web/`)** | 8 jalur bahasa (**Java, HTML, CSS, JavaScript, Python, PHP, Laravel, SQL & Git**), Living Animated Hero + Fireflies, Floating Companion Tips, Live HTML/CSS Preview & JS Console, Build Playground, Exam & Quiz IDE, Profile & Badges, Dark/Light Mode, Multi-Bahasa (**ID / EN / JP**) |

---

## Cara Menjalankan

### A. Versi Website (`npm run dev`)
```bash
cd web
npm install
npm run dev
```
Lalu buka **http://localhost:5173** di browser.

### B. Versi Desktop Java 21 (Windows 64-bit)
```bat
.\build.bat
.\run.bat
```

### C. Pengujian Otomatis Java
```bat
javac --release 21 -encoding UTF-8 -cp target\classes -d target\test-classes src\test\java\com\javalogic\*.java
java -cp "target\classes;target\test-classes" com.javalogic.TestRunner
```

Hasil pengujian terbaru: **`73 / 73 assertions PASSED`**.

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
├── src/
│   ├── main/
│   │   ├── java/com/javalogic/    # Config, Models, Services, Algorithms, Controllers, Utils, Views
│   │   └── resources/
│   │       ├── assets/            # 6 aset pixel-art 16-bit orisinal
│   │       └── styles/
│   └── test/java/com/javalogic/   # 4 suite pengujian otomatis (73 assertions)
└── web/                           # Versi Website React + Vite (npm run dev)
    ├── public/assets/
    └── src/
        ├── data/                  # courses.js, quizzes.js, i18n.js
        └── components/            # CourseView, LessonIde, QuizIde, BuildPlayground, ProfileView, AmbientEffects
```
