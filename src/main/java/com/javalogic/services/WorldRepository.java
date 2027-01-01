package com.javalogic.services;

import com.javalogic.models.MissionLesson;
import com.javalogic.models.World;

import java.awt.Color;
import java.util.List;
import java.util.Optional;

/**
 * Repositori 5 dunia petualangan JavaLogic Studio dengan 20 misi koding interaktif.
 */
public class WorldRepository {
    private final List<World> worlds;

    public WorldRepository() {
        this.worlds = List.of(
                buildJavaVillage(),
                buildLogicForest(),
                buildOopAcademy(),
                buildAlgorithmCity(),
                buildMasterKingdom()
        );
    }

    public List<World> getAllWorlds() {
        return worlds;
    }

    public Optional<World> findWorldById(String id) {
        return worlds.stream().filter(w -> w.getId().equals(id)).findFirst();
    }

    public Optional<MissionLesson> findMissionById(String missionId) {
        for (World w : worlds) {
            for (MissionLesson m : w.getLessons()) {
                if (m.getId().equals(missionId)) return Optional.of(m);
            }
        }
        return Optional.empty();
    }

    public int getTotalMissions() {
        return worlds.stream().mapToInt(w -> w.getLessons().size()).sum();
    }

    private World buildJavaVillage() {
        return new World(
                "village",
                "Java Village",
                "Java Fundamentals",
                "Desa hangat tempat para petualang baru mempelajari fondasi bahasa Java.",
                "/assets/world_village.jpg",
                new Color(52, 211, 153),
                0,
                null,
                0,
                0.14, 0.64,
                List.of(
                        new MissionLesson(
                                "v-hello", "village", 1, "Hello Village!",
                                "Cetak sapaan pertamamu ke konsol Java.",
                                "Di Java, setiap program dimulai dari method `main`. Gunakan `System.out.println(...)` untuk mencetak teks ke layar konsol.",
                                "Ubah kode agar mencetak teks yang mengandung: Hello Java Village",
                                """
                                        public class Main {
                                            public static void main(String[] args) {
                                                // Cetak sapaan untuk warga desa!
                                                System.out.println("Hello ...");
                                            }
                                        }""",
                                "Hello Java Village",
                                "Pastikan teks di dalam tanda kutip berisi persis: Hello Java Village",
                                40, 0.18, 0.72
                        ),
                        new MissionLesson(
                                "v-vars", "village", 2, "Variables & Lanterns",
                                "Simpan data nama, level, dan koin menggunakan tipe data Java.",
                                "Java memiliki tipe data statis seperti `String` untuk teks, `int` untuk bilangan bulat, `double` untuk desimal, dan `boolean` untuk true/false.",
                                "Buat variabel `int lanterns = 7;` lalu cetak: Lanterns: 7",
                                """
                                        public class Main {
                                            public static void main(String[] args) {
                                                String hero = "Explorer";
                                                int lanterns = 0; // ubah nilainya menjadi 7
                                                System.out.println(hero + " - Lanterns: " + lanterns);
                                            }
                                        }""",
                                "Lanterns: 7",
                                "Ubah nilai variabel `lanterns` dari 0 menjadi 7.",
                                50, 0.39, 0.57
                        ),
                        new MissionLesson(
                                "v-math", "village", 3, "Potion Math",
                                "Gunakan operator aritmatika untuk menghitung skor ramuan.",
                                "Operator dasar di Java: `+` (tambah), `-` (kurang), `*` (kali), `/` (bagi), dan `%` (sisa bagi/modulo).",
                                "Hitung total koin: 15 * 4 + 10 lalu cetak hasilnya (70).",
                                """
                                        public class Main {
                                            public static void main(String[] args) {
                                                int coins = 0; // hitung 15 * 4 + 10
                                                System.out.println("Total Coins: " + coins);
                                            }
                                        }""",
                                "Total Coins: 70",
                                "Gunakan ekspresi: int coins = 15 * 4 + 10;",
                                50, 0.61, 0.68
                        ),
                        new MissionLesson(
                                "v-string", "village", 4, "Village Scroll",
                                "Ubah dan gabungkan teks dengan method String.",
                                "String di Java menyediakan banyak method berguna seperti `.toUpperCase()`, `.length()`, `.trim()`, dan `.replace()`.",
                                "Cetak teks `village` dalam huruf kapital semua: JAVA VILLAGE",
                                """
                                        public class Main {
                                            public static void main(String[] args) {
                                                String village = "java village";
                                                // Gunakan .toUpperCase()
                                                System.out.println(village);
                                            }
                                        }""",
                                "JAVA VILLAGE",
                                "Panggil method: System.out.println(village.toUpperCase());",
                                60, 0.80, 0.50
                        )
                )
        );
    }

    private World buildLogicForest() {
        return new World(
                "forest",
                "Logic Forest",
                "Conditions & Loops",
                "Hutan bercahaya penuh teka-teki percabangan dan perulangan.",
                "/assets/world_forest.jpg",
                new Color(56, 189, 248),
                80,
                "village",
                2,
                0.32, 0.40,
                List.of(
                        new MissionLesson(
                                "f-if", "forest", 1, "Branching Path",
                                "Gunakan if-else untuk memilih jalan yang aman.",
                                "Percabangan `if / else if / else` menjalankan blok kode sesuai kondisi boolean (`true` atau `false`).",
                                "Dengan `energy = 85`, cetak `Path Open` jika energy >= 50.",
                                """
                                        public class Main {
                                            public static void main(String[] args) {
                                                int energy = 85;
                                                if (energy >= 50) {
                                                    // Cetak Path Open
                                                    System.out.println("Wait...");
                                                } else {
                                                    System.out.println("Rest First");
                                                }
                                            }
                                        }""",
                                "Path Open",
                                "Ganti \"Wait...\" dengan \"Path Open\".",
                                60, 0.19, 0.72
                        ),
                        new MissionLesson(
                                "f-switch", "forest", 2, "Rune Switch",
                                "Gunakan switch expression modern Java 21.",
                                "Switch expression dengan tanda panah `->` membuat kode percabangan jauh lebih bersih dan bebas fall-through bug.",
                                "Ubah `rune` menjadi 2 agar mencetak `Water Rune`.",
                                """
                                        public class Main {
                                            public static void main(String[] args) {
                                                int rune = 1; // ubah menjadi 2
                                                String power = switch (rune) {
                                                    case 1 -> "Leaf Rune";
                                                    case 2 -> "Water Rune";
                                                    default -> "Unknown";
                                                };
                                                System.out.println(power);
                                            }
                                        }""",
                                "Water Rune",
                                "Ubah nilai `int rune = 1;` menjadi `int rune = 2;`.",
                                65, 0.42, 0.56
                        ),
                        new MissionLesson(
                                "f-for", "forest", 3, "Firefly Loop",
                                "Jumlahkan angka 1 sampai 5 menggunakan for loop.",
                                "`for (int i = 1; i <= 5; i++)` mengulangi blok kode tepat 5 kali dengan counter `i`.",
                                "Gunakan loop untuk menjumlahkan 1+2+3+4+5 dan cetak `Sum: 15`.",
                                """
                                        public class Main {
                                            public static void main(String[] args) {
                                                int sum = 0;
                                                for (int i = 1; i <= 5; i++) {
                                                    // tambahkan i ke sum
                                                }
                                                System.out.println("Sum: " + sum);
                                            }
                                        }""",
                                "Sum: 15",
                                "Tambahkan baris: sum += i; di dalam for loop.",
                                70, 0.63, 0.64
                        ),
                        new MissionLesson(
                                "f-while", "forest", 4, "Guardian Gate",
                                "Hitung mundur dengan while loop.",
                                "`while (kondisi)` terus berjalan selama kondisi bernilai true. Pastikan variabel kondisi diperbarui agar tidak infinite loop.",
                                "Hitung mundur dari 3 sampai 1 lalu cetak `GO!`",
                                """
                                        public class Main {
                                            public static void main(String[] args) {
                                                int count = 3;
                                                while (count > 0) {
                                                    System.out.print(count + " ");
                                                    count--;
                                                }
                                                // Cetak GO! di akhir
                                                System.out.println("");
                                            }
                                        }""",
                                "3 2 1 GO!",
                                "Ubah `System.out.println(\"\");` menjadi `System.out.println(\"GO!\");`.",
                                75, 0.82, 0.46
                        )
                )
        );
    }

    private World buildOopAcademy() {
        return new World(
                "academy",
                "OOP Academy",
                "Object-Oriented Magic",
                "Akademi megah tempat penyihir kode menempa Class, Object, dan Inheritance.",
                "/assets/world_academy.jpg",
                new Color(167, 139, 250),
                220,
                "forest",
                2,
                0.50, 0.56,
                List.of(
                        new MissionLesson(
                                "a-class", "academy", 1, "First Blueprint",
                                "Buat class Spell dan instansiasi objeknya.",
                                "Class adalah cetakan (blueprint) untuk membuat object menggunakan keyword `new`.",
                                "Cetak nama spell dari objek `s`: `Spark`",
                                """
                                        public class Main {
                                            static class Spell {
                                                String name = "Spark";
                                            }
                                            public static void main(String[] args) {
                                                Spell s = new Spell();
                                                System.out.println("Cast: " + s.name);
                                            }
                                        }""",
                                "Cast: Spark",
                                "Jalankan saja kodenya untuk melihat kekuatan objek Spell!",
                                70, 0.20, 0.72
                        ),
                        new MissionLesson(
                                "a-ctor", "academy", 2, "Wizard Constructor",
                                "Inisialisasi atribut objek dengan constructor.",
                                "Constructor memiliki nama yang sama dengan class dan otomatis dipanggil saat `new ClassName(...)` dijalankan.",
                                "Buat wizard bernama `Lyra` dengan mana `120`.",
                                """
                                        public class Main {
                                            static class Wizard {
                                                String name;
                                                int mana;
                                                Wizard(String name, int mana) {
                                                    this.name = name;
                                                    this.mana = mana;
                                                }
                                            }
                                            public static void main(String[] args) {
                                                Wizard w = new Wizard("Novice", 50);
                                                System.out.println(w.name + " Mana: " + w.mana);
                                            }
                                        }""",
                                "Lyra Mana: 120",
                                "Ubah parameter menjadi: new Wizard(\"Lyra\", 120);",
                                80, 0.41, 0.58
                        ),
                        new MissionLesson(
                                "a-encap", "academy", 3, "Shielded Vault",
                                "Lindungi data internal dengan encapsulation (`private`).",
                                "Dengan field `private`, akses dan perubahan data dilakukan lewat getter/setter agar selalu tervalidasi.",
                                "Panggil `vault.deposit(250);` sehingga mencetak `Gold: 250`.",
                                """
                                        public class Main {
                                            static class Vault {
                                                private int gold = 0;
                                                public void deposit(int amount) {
                                                    if (amount > 0) gold += amount;
                                                }
                                                public int getGold() { return gold; }
                                            }
                                            public static void main(String[] args) {
                                                Vault vault = new Vault();
                                                // Panggil deposit(250)
                                                System.out.println("Gold: " + vault.getGold());
                                            }
                                        }""",
                                "Gold: 250",
                                "Tambahkan `vault.deposit(250);` sebelum println.",
                                80, 0.62, 0.66
                        ),
                        new MissionLesson(
                                "a-inherit", "academy", 4, "Tower Inheritance",
                                "Gunakan `extends` dan `@Override` untuk polymorphism.",
                                "Subclass mewarisi perilaku superclass dan dapat menimpa (`@Override`) method untuk perilaku spesifik.",
                                "Buat `Phoenix` mencetak `Rise with fire!`.",
                                """
                                        public class Main {
                                            static class Creature {
                                                String speak() { return "..."; }
                                            }
                                            static class Phoenix extends Creature {
                                                @Override
                                                String speak() { return "Rise with fire!"; }
                                            }
                                            public static void main(String[] args) {
                                                Creature c = new Phoenix();
                                                System.out.println(c.speak());
                                            }
                                        }""",
                                "Rise with fire!",
                                "Jalankan kode untuk menguji runtime polymorphism.",
                                90, 0.80, 0.48
                        )
                )
        );
    }

    private World buildAlgorithmCity() {
        return new World(
                "city",
                "Algorithm City",
                "Algorithms & Data Structures",
                "Kota mekanis yang digerakkan oleh pencarian cepat, pengurutan, dan struktur data.",
                "/assets/world_city.jpg",
                new Color(245, 196, 81),
                420,
                "academy",
                2,
                0.69, 0.36,
                List.of(
                        new MissionLesson(
                                "c-array", "city", 1, "Sky Rail Arrays",
                                "Temukan nilai terbesar dalam sebuah array.",
                                "Iterasi array dengan enhanced for-each `for (int n : nums)` memudahkan pemindaian semua elemen.",
                                "Cari nilai maksimum dari `{12, 47, 29, 88, 34}` dan cetak `Max: 88`.",
                                """
                                        public class Main {
                                            public static void main(String[] args) {
                                                int[] nums = {12, 47, 29, 88, 34};
                                                int max = nums[0];
                                                for (int n : nums) {
                                                    if (n > max) max = n;
                                                }
                                                System.out.println("Max: " + max);
                                            }
                                        }""",
                                "Max: 88",
                                "Jalankan kode untuk menemukan nilai maksimum.",
                                85, 0.20, 0.72
                        ),
                        new MissionLesson(
                                "c-search", "city", 2, "Lantern Search",
                                "Implementasikan Linear Search untuk mencari target.",
                                "Linear Search memeriksa elemen satu per satu dan mengembalikan indeks saat nilai cocok.",
                                "Cari indeks angka `23` di `{5, 14, 23, 42}` dan cetak `Index: 2`.",
                                """
                                        public class Main {
                                            public static void main(String[] args) {
                                                int[] arr = {5, 14, 23, 42};
                                                int target = 23;
                                                int found = -1;
                                                for (int i = 0; i < arr.length; i++) {
                                                    if (arr[i] == target) {
                                                        found = i;
                                                        break;
                                                    }
                                                }
                                                System.out.println("Index: " + found);
                                            }
                                        }""",
                                "Index: 2",
                                "Target 23 berada pada indeks ke-2 (dimulai dari 0).",
                                90, 0.41, 0.56
                        ),
                        new MissionLesson(
                                "c-sort", "city", 3, "Gear Bubble Sort",
                                "Urutkan array menggunakan Arrays.sort atau Bubble Sort.",
                                "Mengurutkan data mempercepat pencarian seperti Binary Search dari O(n) menjadi O(log n).",
                                "Urutkan `{9, 2, 7, 1}` dan cetak `[1, 2, 7, 9]`.",
                                """
                                        import java.util.Arrays;

                                        public class Main {
                                            public static void main(String[] args) {
                                                int[] gears = {9, 2, 7, 1};
                                                Arrays.sort(gears);
                                                System.out.println(Arrays.toString(gears));
                                            }
                                        }""",
                                "[1, 2, 7, 9]",
                                "Arrays.sort mengurutkan array secara ascending.",
                                95, 0.62, 0.68
                        ),
                        new MissionLesson(
                                "c-stack", "city", 4, "Clockwork Stack",
                                "Gunakan prinsip LIFO (Last In, First Out) dengan Deque.",
                                "Elemen terakhir yang dimasukkan (`push`) adalah yang pertama dikeluarkan (`pop`).",
                                "Push `Alpha` lalu `Beta`, dan cetak hasil pop pertama: `Beta`.",
                                """
                                        import java.util.ArrayDeque;
                                        import java.util.Deque;

                                        public class Main {
                                            public static void main(String[] args) {
                                                Deque<String> stack = new ArrayDeque<>();
                                                stack.push("Alpha");
                                                stack.push("Beta");
                                                System.out.println("Pop: " + stack.pop());
                                            }
                                        }""",
                                "Pop: Beta",
                                "Stack bersifat LIFO sehingga Beta keluar lebih dulu.",
                                100, 0.81, 0.48
                        )
                )
        );
    }

    private World buildMasterKingdom() {
        return new World(
                "kingdom",
                "Java Master Kingdom",
                "Advanced Java Challenges",
                "Kerajaan langit para Grandmaster Java untuk tantangan akhir.",
                "/assets/world_kingdom.jpg",
                new Color(251, 113, 133),
                660,
                "city",
                2,
                0.86, 0.60,
                List.of(
                        new MissionLesson(
                                "k-rec", "kingdom", 1, "Recursion Spire",
                                "Hitung faktorial menggunakan rekursi.",
                                "Fungsi rekursif memanggil dirinya sendiri hingga mencapai base case (`n <= 1`).",
                                "Hitung `factorial(5)` dan cetak `Factorial: 120`.",
                                """
                                        public class Main {
                                            static int factorial(int n) {
                                                if (n <= 1) return 1;
                                                return n * factorial(n - 1);
                                            }
                                            public static void main(String[] args) {
                                                System.out.println("Factorial: " + factorial(5));
                                            }
                                        }""",
                                "Factorial: 120",
                                "5! = 5 * 4 * 3 * 2 * 1 = 120.",
                                110, 0.22, 0.72
                        ),
                        new MissionLesson(
                                "k-map", "kingdom", 2, "Royal HashMap",
                                "Simpan dan cari pasangan key-value dengan HashMap O(1).",
                                "`HashMap<K, V>` memungkinkan pencarian nilai berdasarkan kunci dengan sangat cepat.",
                                "Cetak skor milik `Master` dari map (`99`).",
                                """
                                        import java.util.HashMap;
                                        import java.util.Map;

                                        public class Main {
                                            public static void main(String[] args) {
                                                Map<String, Integer> ranks = new HashMap<>();
                                                ranks.put("Novice", 50);
                                                ranks.put("Master", 99);
                                                System.out.println("Score: " + ranks.get("Master"));
                                            }
                                        }""",
                                "Score: 99",
                                "Gunakan ranks.get(\"Master\").",
                                110, 0.43, 0.56
                        ),
                        new MissionLesson(
                                "k-stream", "kingdom", 3, "Stream Cascade",
                                "Filter dan jumlahkan data dengan Java Stream API.",
                                "Stream API memungkinkan pemrosesan koleksi secara deklaratif dengan `.filter()`, `.map()`, dan `.sum()`.",
                                "Jumlahkan hanya bilangan genap dari `{1, 2, 3, 4, 5, 6}` -> `Even Sum: 12`.",
                                """
                                        import java.util.List;

                                        public class Main {
                                            public static void main(String[] args) {
                                                List<Integer> nums = List.of(1, 2, 3, 4, 5, 6);
                                                int sum = nums.stream()
                                                        .filter(n -> n % 2 == 0)
                                                        .mapToInt(Integer::intValue)
                                                        .sum();
                                                System.out.println("Even Sum: " + sum);
                                            }
                                        }""",
                                "Even Sum: 12",
                                "2 + 4 + 6 = 12.",
                                120, 0.63, 0.66
                        ),
                        new MissionLesson(
                                "k-boss", "kingdom", 4, "Crown Challenge",
                                "Tantangan akhir: balik kata dengan StringBuilder dan cetak gelar.",
                                "Gabungkan kemampuan string manipulation dan kontrol alur untuk menaklukkan Java Master Kingdom!",
                                "Cetak `MASTER UNLOCKED!` untuk meraih mahkota JavaLogic Studio.",
                                """
                                        public class Main {
                                            public static void main(String[] args) {
                                                String title = new StringBuilder("RETSAM").reverse().toString();
                                                System.out.println(title + " UNLOCKED!");
                                            }
                                        }""",
                                "MASTER UNLOCKED!",
                                "RETSAM dibalik menjadi MASTER!",
                                150, 0.80, 0.44
                        )
                )
        );
    }
}
