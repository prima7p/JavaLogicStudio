# JavaLogic Studio 2.0

Platform pembelajaran pemrograman bergaya **2D 16-bit cozy fantasy pixel-art** dengan **2 versi lengkap** dalam satu repository:

1. **Desktop App (Java 21 + Swing/Java2D)** — 5 dunia interaktif (*Java Village*, *Logic Forest*, *OOP Academy*, *Algorithm City*, *Java Master Kingdom*), 20 misi koding Java nyata dengan eksekusi sandbox terpisah (`SafeJavaRunnerService`), Algorithm Lab, 8 Contoh Program Interaktif, Daily Quests, Badges, dan Exam & Quiz IDE.
2. **Web Platform (`web/` — React + Vite)** — Platform multi-bahasa (**Java, HTML, CSS, JavaScript, Python, PHP, Laravel, SQL & Git**) dengan hero banner pixel-art, timeline chapter interaktif, **Lesson IDE** (live JS runtime + live HTML/CSS preview), **Build Playground**, **Exam & Quiz IDE**, **Profile & Badges**, serta penyimpanan progres `localStorage`.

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
