package com.javalogic;

import com.javalogic.models.Book;
import com.javalogic.models.Student;
import com.javalogic.utils.SampleProgramsRunner;

/**
 * Pengujian 8 contoh program interaktif: matematika, logika percabangan,
 * login, kasir, serta operasi CRUD mahasiswa dan perpustakaan.
 */
public class SampleProgramsTest {

    public static int runAll() {
        int passed = 0;

        // Kalkulator
        AlgorithmsTest.assertEquals(19.0, SampleProgramsRunner.calculate(15, 4, "+"), "calc add");
        AlgorithmsTest.assertEquals(3.75, SampleProgramsRunner.calculate(15, 4, "/"), "calc div");
        AlgorithmsTest.assertThrows(ArithmeticException.class,
                () -> SampleProgramsRunner.calculate(10, 0, "/"), "calc div by zero");
        passed += 3;

        // Ganjil / Genap
        AlgorithmsTest.assertTrue(SampleProgramsRunner.checkOddEven(4).contains("GENAP"), "even check");
        AlgorithmsTest.assertTrue(SampleProgramsRunner.checkOddEven(-7).contains("GANJIL"), "odd negative check");
        AlgorithmsTest.assertTrue(SampleProgramsRunner.checkOddEven(0).contains("Nol"), "zero sign check");
        passed += 3;

        // Nilai Mahasiswa
        String gradeA = SampleProgramsRunner.evaluateStudentGrade("Rina", 90, 90, 90);
        AlgorithmsTest.assertTrue(gradeA.contains("Grade       : A"), "grade A");
        AlgorithmsTest.assertThrows(IllegalArgumentException.class,
                () -> SampleProgramsRunner.evaluateStudentGrade("X", 150, 50, 50), "grade out of range");
        passed += 2;

        // Luas Bangun Datar
        String circle = SampleProgramsRunner.calculateShapeArea("Lingkaran", 7, 1);
        AlgorithmsTest.assertTrue(circle.contains("153.94") || circle.contains("153,94"), "circle area");
        AlgorithmsTest.assertThrows(IllegalArgumentException.class,
                () -> SampleProgramsRunner.calculateShapeArea("Persegi", -5, 1), "negative shape rejected");
        passed += 2;

        // Login
        AlgorithmsTest.assertTrue(SampleProgramsRunner.authenticate("admin", "java21"), "valid login");
        AlgorithmsTest.assertTrue(!SampleProgramsRunner.authenticate("admin", "wrong"), "invalid login");
        passed += 2;

        // Kasir
        String receipt = SampleProgramsRunner.calculateCashierReceipt("Buku", 60000, 2, 200000);
        AlgorithmsTest.assertTrue(receipt.contains("STRUK KASIR"), "cashier receipt generated");
        AlgorithmsTest.assertThrows(IllegalArgumentException.class,
                () -> SampleProgramsRunner.calculateCashierReceipt("Buku", 60000, 2, 50000), "insufficient cash");
        passed += 2;

        // CRUD Mahasiswa
        var sm = new SampleProgramsRunner.StudentManager();
        int initialCount = sm.getAll().size();
        sm.add(new Student("2499999", "Test", "TI", 80));
        AlgorithmsTest.assertEquals(initialCount + 1, sm.getAll().size(), "student add");
        AlgorithmsTest.assertThrows(IllegalArgumentException.class,
                () -> sm.add(new Student("2499999", "Dup", "TI", 70)), "duplicate NIM rejected");
        AlgorithmsTest.assertTrue(sm.update("2499999", "Test Updated", "SI", 90), "student update");
        AlgorithmsTest.assertTrue(sm.delete("2499999"), "student delete");
        passed += 4;

        // CRUD Perpustakaan
        var lm = new SampleProgramsRunner.LibraryManager();
        int bookInitial = lm.getAll().size();
        lm.add(new Book("BK-999", "Java Concurrency", "Brian Goetz", false));
        AlgorithmsTest.assertEquals(bookInitial + 1, lm.getAll().size(), "book add");
        AlgorithmsTest.assertTrue(lm.toggleBorrow("BK-999"), "book borrow toggle");
        AlgorithmsTest.assertTrue(lm.delete("BK-999"), "book delete");
        passed += 3;

        return passed;
    }
}
