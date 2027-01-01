package com.javalogic;

/**
 * Runner pengujian otomatis standalone yang dapat dijalankan langsung dengan JDK 21+
 * tanpa ketergantungan framework eksternal.
 */
public class TestRunner {
    public static void main(String[] args) throws Exception {
        int totalPassed = 0;

        int algo = AlgorithmsTest.runAll();
        System.out.println("[PASS] AlgorithmsTest: " + algo + " assertions passed.");
        totalPassed += algo;

        int svc = ServicesAndValidationTest.runAll();
        System.out.println("[PASS] ServicesAndValidationTest: " + svc + " assertions passed.");
        totalPassed += svc;

        int samples = SampleProgramsTest.runAll();
        System.out.println("[PASS] SampleProgramsTest: " + samples + " assertions passed.");
        totalPassed += samples;

        int game = GameSystemTest.runAll();
        System.out.println("[PASS] GameSystemTest: " + game + " assertions passed.");
        totalPassed += game;

        System.out.println("\nALL TESTS PASSED! Total assertions: " + totalPassed);
    }
}
