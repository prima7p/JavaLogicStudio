package com.javalogic;

import com.javalogic.models.PlayerProfile;
import com.javalogic.services.GameProgressService;
import com.javalogic.services.QuestService;
import com.javalogic.services.SafeJavaRunnerService;
import com.javalogic.services.WorldRepository;

import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Pengujian sistem gamifikasi, 5 dunia, quest, badge, persistensi save, dan sandbox runner Java.
 */
public class GameSystemTest {

    public static int runAll() throws Exception {
        int passed = 0;

        WorldRepository repo = new WorldRepository();
        AlgorithmsTest.assertEquals(5, repo.getAllWorlds().size(), "5 worlds exist");
        AlgorithmsTest.assertEquals(20, repo.getTotalMissions(), "20 missions exist");
        passed += 2;

        // Unlock rules & progression
        QuestService qs = new QuestService();
        PlayerProfile profile = new PlayerProfile();
        AlgorithmsTest.assertTrue(qs.isWorldUnlocked(profile, repo.findWorldById("village").orElseThrow(), repo),
                "village unlocked by default");
        AlgorithmsTest.assertTrue(!qs.isWorldUnlocked(profile, repo.findWorldById("forest").orElseThrow(), repo),
                "forest locked initially");

        profile.recordCodeRun();
        profile.completeMission("v-hello", 60);
        profile.completeMission("v-vars", 70);
        AlgorithmsTest.assertTrue(qs.isWorldUnlocked(profile, repo.findWorldById("forest").orElseThrow(), repo),
                "forest unlocks after 2 village missions");
        AlgorithmsTest.assertEquals(2, profile.getLevel(), "level up after 130 XP");

        var newBadges = qs.evaluateNewBadges(profile, repo);
        AlgorithmsTest.assertTrue(newBadges.size() >= 2, "first-run and first-mission badges unlocked");
        passed += 5;

        // Save/Load round-trip
        Path tempSave = Files.createTempFile("javalogic-adv-test-", ".properties");
        try {
            GameProgressService gps = new GameProgressService(tempSave);
            gps.save(profile);
            PlayerProfile loaded = gps.load();
            AlgorithmsTest.assertEquals(profile.getXp(), loaded.getXp(), "XP persisted");
            AlgorithmsTest.assertTrue(loaded.isMissionCompleted("v-hello"), "completed mission persisted");
            AlgorithmsTest.assertTrue(loaded.isBadgeUnlocked("b-first-run"), "badge persisted");
            passed += 3;
        } finally {
            Files.deleteIfExists(tempSave);
        }

        // Real SafeJavaRunnerService execution test
        SafeJavaRunnerService runner = new SafeJavaRunnerService();
        var okRes = runner.execute("""
                public class Main {
                    public static void main(String[] args) {
                        System.out.println("Hello Java Village");
                    }
                }""");
        AlgorithmsTest.assertTrue(okRes.compiled() && okRes.succeeded(), "real java execution compiles and runs");
        AlgorithmsTest.assertTrue(okRes.stdout().contains("Hello Java Village"), "stdout captured");

        var secRes = runner.execute("public class Main { public static void main(String[] a){ Runtime.getRuntime(); } }");
        AlgorithmsTest.assertTrue(!secRes.succeeded() && secRes.stderr().contains("SECURITY"), "security guard blocks Runtime");

        var errRes = runner.execute("public class Main { broken code }");
        AlgorithmsTest.assertTrue(!errRes.compiled(), "compiler error reported cleanly");
        passed += 4;

        return passed;
    }
}
