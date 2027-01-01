export const COURSES = [
  {
    id: 'java',
    name: 'Java',
    level: 'BEGINNER',
    accent: '#34d399',
    banner: '/assets/world_village.jpg',
    tagline: 'Master Java by exploring object-oriented programming, algorithms, and essential data structures to build scalable applications.',
    chapters: [
      {
        id: 'java-ch1',
        title: 'Hello World',
        lessons: [
          {
            id: 'java-1',
            title: 'Setting Up & Print',
            xp: 25,
            mode: 'simulated',
            summary: 'Cetak sapaan pertamamu menggunakan System.out.println().',
            explanation: 'Setiap aplikasi Java dimulai dari method `main`. Gunakan `System.out.println("...")` untuk menampilkan teks ke konsol.',
            mission: 'Ubah kode agar mencetak teks yang mengandung: Hello JavaLogic',
            hint: 'Pastikan kalimat di dalam tanda kutip berisi: Hello JavaLogic',
            starterCode: `public class Main {\n    public static void main(String[] args) {\n        System.out.println("Hello JavaLogic!");\n    }\n}`,
            expectedPattern: 'Hello JavaLogic',
            sampleOutput: 'Hello JavaLogic!'
          },
          {
            id: 'java-2',
            title: 'Variables & Data Types',
            xp: 35,
            mode: 'simulated',
            summary: 'Deklarasikan int, double, boolean, dan String di Java.',
            explanation: 'Java adalah bahasa bertipe statis. Setiap variabel wajib memiliki tipe data seperti `int`, `double`, `boolean`, atau `String`.',
            mission: 'Pastikan kode memiliki `int level = 5;` lalu jalankan.',
            hint: 'Tulis: int level = 5;',
            starterCode: `public class Main {\n    public static void main(String[] args) {\n        String hero = "Explorer";\n        int level = 5;\n        System.out.println(hero + " Level " + level);\n    }\n}`,
            expectedPattern: 'level = 5',
            sampleOutput: 'Explorer Level 5'
          }
        ]
      },
      {
        id: 'java-ch2',
        title: 'Control Flow & Loops',
        lessons: [
          {
            id: 'java-3',
            title: 'If, Else If & Switch',
            xp: 40,
            mode: 'simulated',
            summary: 'Ambil keputusan dengan kondisi boolean dan switch expression.',
            explanation: 'Java 21 mendukung switch expression modern menggunakan tanda panah `->` yang rapi dan bebas bug fall-through.',
            mission: 'Gunakan `if` atau `switch` untuk menentukan grade nilai.',
            hint: 'Pastikan terdapat kata kunci `switch` atau `if` di dalam kode.',
            starterCode: `public class Main {\n    public static void main(String[] args) {\n        int score = 88;\n        String grade = (score >= 85) ? "A" : "B";\n        if (score >= 75) {\n            System.out.println("LULUS - Grade " + grade);\n        }\n    }\n}`,
            expectedPattern: 'if',
            sampleOutput: 'LULUS - Grade A'
          },
          {
            id: 'java-4',
            title: 'For & While Loops',
            xp: 45,
            mode: 'simulated',
            summary: 'Ulangi instruksi secara efisien dengan for dan while.',
            explanation: '`for` loop cocok saat jumlah iterasi sudah diketahui, sedangkan `while` loop berjalan selama kondisi bernilai true.',
            mission: 'Gunakan `for` loop untuk mencetak angka 1 sampai 5.',
            hint: 'Tulis: for (int i = 1; i <= 5; i++)',
            starterCode: `public class Main {\n    public static void main(String[] args) {\n        for (int i = 1; i <= 5; i++) {\n            System.out.println("Step " + i);\n        }\n    }\n}`,
            expectedPattern: 'for',
            sampleOutput: 'Step 1\nStep 2\nStep 3\nStep 4\nStep 5'
          }
        ]
      },
      {
        id: 'java-ch3',
        title: 'Object-Oriented Programming',
        lessons: [
          {
            id: 'java-5',
            title: 'Class & Constructor',
            xp: 55,
            mode: 'simulated',
            summary: 'Bangun blueprint objek dengan class, field, dan constructor.',
            explanation: 'Class adalah cetakan objek. Constructor otomatis dipanggil saat keyword `new` digunakan.',
            mission: 'Buat class `Hero` dan instansiasi dengan `new Hero(...)`.',
            hint: 'Pastikan ada `class Hero` dan `new Hero`.',
            starterCode: `class Hero {\n    String name;\n    Hero(String name) { this.name = name; }\n}\n\npublic class Main {\n    public static void main(String[] args) {\n        Hero h = new Hero("Lyra");\n        System.out.println("Hero: " + h.name);\n    }\n}`,
            expectedPattern: 'class Hero',
            sampleOutput: 'Hero: Lyra'
          }
        ]
      }
    ]
  },
  {
    id: 'html',
    name: 'HTML',
    level: 'BEGINNER',
    accent: '#fb923c',
    banner: '/assets/world_academy.jpg',
    tagline: 'Learn the backbone of the web by crafting clean, accessible, semantic HTML pages with headings, links, images, and forms.',
    chapters: [
      {
        id: 'html-ch1',
        title: 'HTML Elements',
        lessons: [
          {
            id: 'html-1',
            title: 'Headings & Paragraphs',
            xp: 25,
            mode: 'html',
            summary: 'Tampilkan judul dan paragraf di halaman web.',
            explanation: 'Gunakan `<h1>` untuk judul utama dan `<p>` untuk paragraf isi. Browser langsung merendernya di tab Preview!',
            mission: 'Tambahkan tag `<h1>` dan `<p>` pada editor HTML.',
            hint: 'Contoh: <h1>Halo Dunia</h1>',
            starterCode: `<div style="font-family:sans-serif;padding:24px;color:#fff;background:#1e293b;border-radius:12px;">\n  <h1>Hello HTML World!</h1>\n  <p>Saya sedang belajar membuat website modern.</p>\n</div>`,
            expectedPattern: '<h1',
            sampleOutput: 'Live preview dirender!'
          },
          {
            id: 'html-2',
            title: 'Buttons & Forms',
            xp: 35,
            mode: 'html',
            summary: 'Buat formulir input interaktif untuk pengguna.',
            explanation: 'Tag `<form>`, `<input>`, dan `<button>` adalah fondasi interaksi pengguna di aplikasi web.',
            mission: 'Buat elemen `<button>` di dalam kode HTML.',
            hint: 'Tambahkan <button>Kirim</button>',
            starterCode: `<form style="padding:20px;font-family:sans-serif;">\n  <input placeholder="Nama kamu..." style="padding:8px 12px;border-radius:8px;border:none;" />\n  <button type="button" style="margin-left:8px;padding:8px 14px;background:#facc15;border:none;border-radius:8px;font-weight:700;">Daftar</button>\n</form>`,
            expectedPattern: '<button',
            sampleOutput: 'Live preview dirender!'
          }
        ]
      }
    ]
  },
  {
    id: 'css',
    name: 'CSS',
    level: 'BEGINNER',
    accent: '#38bdf8',
    banner: '/assets/world_city.jpg',
    tagline: 'Style beautiful, responsive websites using colors, typography, Flexbox, Grid, and smooth modern transitions.',
    chapters: [
      {
        id: 'css-ch1',
        title: 'Flexbox & Cards',
        lessons: [
          {
            id: 'css-1',
            title: 'Styled Card & Gradient',
            xp: 30,
            mode: 'html',
            summary: 'Rancang kartu modern dengan CSS Flexbox dan gradient.',
            explanation: 'Dengan `display: flex`, `border-radius`, dan `linear-gradient`, kamu bisa membuat komponen UI profesional.',
            mission: 'Pastikan kode menggunakan `display: flex`.',
            hint: 'Gunakan style display: flex; pada container.',
            starterCode: `<style>\n  .wrap { display: flex; gap: 12px; padding: 20px; font-family: sans-serif; }\n  .card { flex: 1; padding: 18px; border-radius: 14px; color: white; background: linear-gradient(135deg, #2563eb, #38bdf8); }\n</style>\n<div class="wrap">\n  <div class="card"><h3>Flex A</h3><p>Modern Card</p></div>\n  <div class="card" style="background:linear-gradient(135deg,#7c3aed,#ec4899);"><h3>Flex B</h3><p>Responsive</p></div>\n</div>`,
            expectedPattern: 'flex',
            sampleOutput: 'Live preview dirender!'
          }
        ]
      }
    ]
  },
  {
    id: 'javascript',
    name: 'JavaScript',
    level: 'BEGINNER',
    accent: '#facc15',
    banner: '/assets/world_forest.jpg',
    tagline: 'Bring websites to life! Master variables, functions, arrays, DOM manipulation, and asynchronous programming.',
    chapters: [
      {
        id: 'js-ch1',
        title: 'JS Fundamentals',
        lessons: [
          {
            id: 'js-1',
            title: 'Console & Arrow Functions',
            xp: 35,
            mode: 'js',
            summary: 'Jalankan kode JavaScript ASLI langsung di browser!',
            explanation: 'Arrow function `const greet = (name) => ...` membuat kode JavaScript lebih ringkas dan ekspresif.',
            mission: 'Jalankan fungsi `greet` dan cetak hasil dengan `console.log`.',
            hint: 'Gunakan console.log(greet("Explorer"));',
            starterCode: `const greet = (name) => "Hello, " + name + "!";\nconsole.log(greet("JavaLogic Explorer"));\n\nconst scores = [80, 92, 95];\nconst total = scores.reduce((a, b) => a + b, 0);\nconsole.log("Total Score:", total);`,
            expectedPattern: 'Hello',
            sampleOutput: ''
          },
          {
            id: 'js-2',
            title: 'Array map & filter',
            xp: 45,
            mode: 'js',
            summary: 'Transformasi data koleksi dengan .filter() dan .map().',
            explanation: '`.filter()` memilih elemen yang memenuhi kondisi, sementara `.map()` mengubah tiap elemen menjadi bentuk baru.',
            mission: 'Cetak array bilangan genap dari `[1,2,3,4,5,6]`.',
            hint: 'nums.filter(n => n % 2 === 0)',
            starterCode: `const nums = [1, 2, 3, 4, 5, 6];\nconst evens = nums.filter(n => n % 2 === 0);\nconsole.log("Even numbers:", evens.join(", "));`,
            expectedPattern: '2, 4, 6',
            sampleOutput: ''
          }
        ]
      }
    ]
  },
  {
    id: 'python',
    name: 'Python',
    level: 'BEGINNER',
    accent: '#4ade80',
    banner: '/assets/world_forest.jpg',
    tagline: 'Learn clean, readable programming with Python for automation, algorithms, backend APIs, and data science.',
    chapters: [
      {
        id: 'py-ch1',
        title: 'Python Basics',
        lessons: [
          {
            id: 'py-1',
            title: 'Print & f-Strings',
            xp: 30,
            mode: 'simulated',
            summary: 'Cetak teks rapi dengan format f-string di Python.',
            explanation: 'Di Python, `print()` langsung menampilkan output ke layar dan `f"..."` menyisipkan variabel dengan mudah.',
            mission: 'Gunakan fungsi `print(...)` dengan f-string.',
            hint: 'Tulis: print(f"Halo {name}")',
            starterCode: `name = "Explorer"\nlevel = 3\nprint(f"Halo {name}, kamu di Level {level}!")`,
            expectedPattern: 'print(',
            sampleOutput: 'Halo Explorer, kamu di Level 3!'
          },
          {
            id: 'py-2',
            title: 'List Comprehension',
            xp: 45,
            mode: 'simulated',
            summary: 'Buat list baru hanya dalam satu baris Pythonic.',
            explanation: 'List comprehension `[x * 2 for x in nums]` adalah fitur favorit developer Python karena singkat dan cepat.',
            mission: 'Buat list kuadrat angka dengan `for x in`.',
            hint: 'squares = [x * x for x in range(1, 6)]',
            starterCode: `squares = [x * x for x in range(1, 6)]\nprint("Squares:", squares)`,
            expectedPattern: 'for x in',
            sampleOutput: 'Squares: [1, 4, 9, 16, 25]'
          }
        ]
      }
    ]
  },
  {
    id: 'php',
    name: 'PHP',
    level: 'INTERMEDIATE',
    accent: '#a78bfa',
    banner: '/assets/world_academy.jpg',
    tagline: 'Build dynamic server-side web applications with modern PHP 8 syntax, arrays, form handling, and OOP.',
    chapters: [
      {
        id: 'php-ch1',
        title: 'PHP 8 Essentials',
        lessons: [
          {
            id: 'php-1',
            title: 'Variables & Echo',
            xp: 35,
            mode: 'simulated',
            summary: 'Tulis skrip PHP dasar dengan variabel `$` dan `echo`.',
            explanation: 'Variabel PHP selalu diawali tanda `$`. Gunakan `echo` untuk mengirim output ke halaman web.',
            mission: 'Gunakan `echo` untuk menampilkan nama aplikasi.',
            hint: 'Pastikan ada tag <?php dan perintah echo.',
            starterCode: `<?php\n$app = "JavaLogic Studio";\n$version = 8.3;\necho "Running {$app} on PHP {$version}!";`,
            expectedPattern: 'echo',
            sampleOutput: 'Running JavaLogic Studio on PHP 8.3!'
          }
        ]
      }
    ]
  },
  {
    id: 'laravel',
    name: 'Laravel',
    level: 'FRAMEWORK',
    accent: '#fb7185',
    banner: '/assets/world_kingdom.jpg',
    tagline: 'Craft elegant full-stack PHP web apps using Laravel routes, controllers, Blade templates, and Eloquent ORM.',
    chapters: [
      {
        id: 'lar-ch1',
        title: 'Routes & Eloquent',
        lessons: [
          {
            id: 'lar-1',
            title: 'Defining Routes',
            xp: 50,
            mode: 'simulated',
            summary: 'Definisikan endpoint HTTP modern dengan `Route::get`.',
            explanation: 'Di Laravel (`routes/web.php`), `Route::get()` memetakan URL ke controller atau closure yang mengembalikan view/JSON.',
            mission: 'Daftarkan route `/courses` menggunakan `Route::get`.',
            hint: "Tulis: Route::get('/courses', ...);",
            starterCode: `<?php\nuse Illuminate\\Support\\Facades\\Route;\n\nRoute::get('/courses', function () {\n    return response()->json(['status' => 'ok', 'courses' => 8]);\n});`,
            expectedPattern: 'Route::get',
            sampleOutput: '{ "status": "ok", "courses": 8 }'
          },
          {
            id: 'lar-2',
            title: 'Eloquent Query',
            xp: 60,
            mode: 'simulated',
            summary: 'Ambil data database dengan sintaks elegan Eloquent ORM.',
            explanation: 'Eloquent membuat setiap tabel direpresentasikan oleh Model PHP sehingga query terasa seperti bahasa manusia.',
            mission: 'Gunakan `Course::where(...)` untuk memfilter kursus aktif.',
            hint: "Course::where('active', true)->get();",
            starterCode: `$courses = Course::where('active', true)\n    ->orderBy('title')\n    ->get();\n\nreturn view('courses.index', compact('courses'));`,
            expectedPattern: 'where(',
            sampleOutput: 'Rendered view: courses.index (8 active courses)'
          }
        ]
      }
    ]
  },
  {
    id: 'sql',
    name: 'SQL & Git',
    level: 'ESSENTIALS',
    accent: '#2dd4bf',
    banner: '/assets/world_city.jpg',
    tagline: 'Query relational databases with SQL and collaborate safely with Git branches, commits, and pull requests.',
    chapters: [
      {
        id: 'sql-ch1',
        title: 'Querying Data',
        lessons: [
          {
            id: 'sql-1',
            title: 'SELECT & WHERE',
            xp: 35,
            mode: 'simulated',
            summary: 'Ambil baris data spesifik dari tabel database.',
            explanation: 'Gunakan `SELECT` untuk memilih kolom, `FROM` untuk menentukan tabel, dan `WHERE` untuk memfilter baris.',
            mission: 'Tulis query `SELECT` dengan klausa `WHERE`.',
            hint: 'SELECT name, xp FROM students WHERE xp >= 100;',
            starterCode: `SELECT name, level, xp\nFROM students\nWHERE xp >= 100\nORDER BY xp DESC;`,
            expectedPattern: 'SELECT',
            sampleOutput: '| name     | level | xp  |\n| Lyra     | 4     | 420 |\n| Explorer | 2     | 140 |'
          }
        ]
      }
    ]
  }
];

export function getAllLessonsFlat() {
  const list = [];
  for (const c of COURSES) {
    for (const ch of c.chapters) {
      for (const l of ch.lessons) {
        list.push({ ...l, courseId: c.id, courseName: c.name, chapterTitle: ch.title });
      }
    }
  }
  return list;
}
