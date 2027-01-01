export const QUIZZES = [
  {
    id: 'q1',
    track: 'Java',
    difficulty: 'Easy',
    question: 'Apa output dari potongan kode Java berikut?',
    code: 'int x = 10;\nint y = 3;\nSystem.out.println(x % y);',
    options: ['3', '3.33', '1', '0'],
    correct: 2,
    explanation: 'Operator modulo `%` menghasilkan sisa pembagian. 10 % 3 = 1.'
  },
  {
    id: 'q2',
    track: 'Web',
    difficulty: 'Easy',
    question: 'Properti CSS manakah yang mengaktifkan layout Flexbox?',
    code: '.container {\n  /* isi di sini */\n  gap: 12px;\n}',
    options: ['display: grid;', 'display: flex;', 'position: flex;', 'align: center;'],
    correct: 1,
    explanation: '`display: flex;` menjadikan elemen sebagai flex container agar anak-anaknya mudah diatur sejajar.'
  },
  {
    id: 'q3',
    track: 'Web',
    difficulty: 'Medium',
    question: 'Apa hasil dari ekspresi JavaScript berikut?',
    code: 'const nums = [1, 2, 3, 4];\nconsole.log(nums.filter(n => n % 2 === 0).length);',
    options: ['1', '2', '3', '4'],
    correct: 1,
    explanation: 'Angka genap dari array tersebut adalah `[2, 4]`, sehingga panjangnya adalah 2.'
  },
  {
    id: 'q4',
    track: 'Python',
    difficulty: 'Easy',
    question: 'Bagaimana cara menyisipkan variabel `nama` ke dalam f-string Python?',
    code: 'nama = "Budi"\n# Cetak Halo Budi',
    options: ['print("Halo {nama}")', 'print(f"Halo {nama}")', 'print($"Halo {nama}")', 'echo("Halo $nama")'],
    correct: 1,
    explanation: 'Prefix `f` sebelum tanda kutip menandakan f-string yang mengevaluasi `{variabel}` di Python.'
  },
  {
    id: 'q5',
    track: 'PHP & Laravel',
    difficulty: 'Medium',
    question: 'Di Laravel, file standar untuk mendefinisikan route halaman web adalah...',
    code: "Route::get('/dashboard', [DashboardController::class, 'index']);",
    options: ['app/routes.php', 'routes/web.php', 'config/web.php', 'public/index.php'],
    correct: 1,
    explanation: 'Seluruh route halaman web di Laravel disimpan pada `routes/web.php`.'
  },
  {
    id: 'q6',
    track: 'Java',
    difficulty: 'Hard',
    question: 'Berapakah kompleksitas waktu kasus terburuk dari Binary Search pada array terurut berukuran n?',
    code: 'while (low <= high) {\n  int mid = low + (high - low) / 2;\n  ...\n}',
    options: ['O(1)', 'O(log n)', 'O(n)', 'O(n log n)'],
    correct: 1,
    explanation: 'Setiap iterasi Binary Search memotong setengah ruang pencarian, sehingga kompleksitasnya O(log n).'
  }
];
