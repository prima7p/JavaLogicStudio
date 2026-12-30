package com.javalogic;

import com.javalogic.models.Difficulty;
import com.javalogic.models.LessonCategory;
import com.javalogic.services.CodeExampleRepository;
import com.javalogic.services.LessonRepository;
import com.javalogic.services.ProgressService;
import com.javalogic.services.QuizRepository;
import com.javalogic.services.ValidationService;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;

/**
 * Pengujian layanan repositori, validasi input, dan persistensi progres belajar.
 */
public class ServicesAndValidationTest {

    public static int runAll() throws Exception {
        int passed = 0;

        // LessonRepository counts match specification
        LessonRepository lessonRepo = new LessonRepository();
        AlgorithmsTest.assertEquals(7, lessonRepo.countByCategory(LessonCategory.BASIC_JAVA), "7 basic lessons");
        AlgorithmsTest.assertEquals(8, lessonRepo.countByCategory(LessonCategory.LOGIC), "8 logic lessons");
        AlgorithmsTest.assertEquals(7, lessonRepo.countByCategory(LessonCategory.OOP), "7 OOP lessons");
        AlgorithmsTest.assertEquals(9, lessonRepo.countByCategory(LessonCategory.ALGORITHMS), "9 algo/ds lessons");
        passed += 4;

        // CodeExampleRepository
        CodeExampleRepository exampleRepo = new CodeExampleRepository();
        AlgorithmsTest.assertEquals(8, exampleRepo.getAll().size(), "8 code examples");
        passed++;

        // QuizRepository
        QuizRepository quizRepo = new QuizRepository();
        AlgorithmsTest.assertEquals(12, quizRepo.getAll().size(), "12 quiz questions");
        AlgorithmsTest.assertEquals(4, quizRepo.getByDifficulty(Difficulty.EASY).size(), "4 easy questions");
        AlgorithmsTest.assertEquals(4, quizRepo.getByDifficulty(Difficulty.MEDIUM).size(), "4 medium questions");
        AlgorithmsTest.assertEquals(4, quizRepo.getByDifficulty(Difficulty.HARD).size(), "4 hard questions");
        passed += 4;

        // ValidationService
        AlgorithmsTest.assertEquals("Halo", ValidationService.requireNonBlank("  Halo  ", "Test"), "trim valid text");
        AlgorithmsTest.assertThrows(IllegalArgumentException.class,
                () -> ValidationService.requireNonBlank("   ", "Test"), "blank rejected");
        AlgorithmsTest.assertEquals(42, ValidationService.parseInt("42", "Angka"), "parseInt valid");
        AlgorithmsTest.assertThrows(IllegalArgumentException.class,
                () -> ValidationService.parseInt("abc", "Angka"), "parseInt invalid");
        AlgorithmsTest.assertEquals(3.5, ValidationService.parseDouble("3,5", "Desimal"), "parseDouble comma");
        AlgorithmsTest.assertThrows(IllegalArgumentException.class,
                () -> ValidationService.parseDoubleInRange("120", "Nilai", 0, 100), "range check");
        int[] parsed = ValidationService.parseIntArray("5, 10 15,20");
        AlgorithmsTest.assertTrue(Arrays.equals(new int[]{5, 10, 15, 20}, parsed), "parseIntArray");
        passed += 7;

        // ProgressService round-trip save & load
        Path tempFile = Files.createTempFile("javalogic-test-", ".properties");
        try {
            ProgressService service = new ProgressService(tempFile);
            var p = service.load();
            p.markLessonCompleted("basic-vars");
            p.recordQuizResult(85);
            p.incrementExamplesRun();
            service.save(p);

            var loaded = service.load();
            AlgorithmsTest.assertTrue(loaded.isLessonCompleted("basic-vars"), "progress lesson saved");
            AlgorithmsTest.assertEquals(85, loaded.getBestQuizScore(), "progress best score saved");
            AlgorithmsTest.assertEquals(1, loaded.getTotalExamplesRun(), "progress example run saved");
            passed += 3;
        } finally {
            Files.deleteIfExists(tempFile);
        }

        return passed;
    }
}
