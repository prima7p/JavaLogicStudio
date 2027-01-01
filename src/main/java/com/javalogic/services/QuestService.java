package com.javalogic.services;

import com.javalogic.config.Theme;
import com.javalogic.models.Badge;
import com.javalogic.models.DailyQuest;
import com.javalogic.models.PlayerProfile;
import com.javalogic.models.World;

import java.util.ArrayList;
import java.util.List;

/**
 * Mengelola daftar Daily Coding Quests dan evaluasi pembukaan Achievement Badges.
 */
public class QuestService {
    private final List<DailyQuest> dailyQuests;
    private final List<Badge> badges;

    public QuestService() {
        this.dailyQuests = List.of(
                new DailyQuest("dq-run-3", "Warm-Up Compiler",
                        "Jalankan kode Java sebanyak 3 kali hari ini.",
                        DailyQuest.TargetType.RUN_CODE, 3, 45),
                new DailyQuest("dq-mission-2", "Pathfinder",
                        "Selesaikan 2 misi koding hari ini.",
                        DailyQuest.TargetType.COMPLETE_MISSION, 2, 75),
                new DailyQuest("dq-xp-100", "XP Hunter",
                        "Kumpulkan 100 XP hari ini.",
                        DailyQuest.TargetType.EARN_XP, 100, 60)
        );

        this.badges = List.of(
                new Badge("b-first-run", "First Spark", "Menjalankan kode Java pertamamu.",
                        "01", Theme.ACCENT, "Jalankan 1 kode Java"),
                new Badge("b-first-mission", "Village Hero", "Menyelesaikan misi pertama.",
                        "02", Theme.SUCCESS, "Selesaikan 1 misi"),
                new Badge("b-village-clear", "Village Keeper", "Menaklukkan seluruh Java Village.",
                        "JV", Theme.SUCCESS, "Selesaikan semua misi Java Village"),
                new Badge("b-forest-clear", "Logic Sage", "Menaklukkan seluruh Logic Forest.",
                        "LF", Theme.ACCENT, "Selesaikan semua misi Logic Forest"),
                new Badge("b-academy-clear", "OOP Scholar", "Menaklukkan seluruh OOP Academy.",
                        "OA", Theme.PURPLE, "Selesaikan semua misi OOP Academy"),
                new Badge("b-city-clear", "Algo Tactician", "Menaklukkan seluruh Algorithm City.",
                        "AC", Theme.GOLD, "Selesaikan semua misi Algorithm City"),
                new Badge("b-level-5", "Rising Knight", "Mencapai Level 5.",
                        "L5", Theme.GOLD, "Capai Level 5"),
                new Badge("b-master", "Java Grandmaster", "Menaklukkan tantangan akhir Kingdom!",
                        "JM", Theme.DANGER, "Selesaikan misi Crown Challenge")
        );
    }

    public List<DailyQuest> getDailyQuests() {
        return dailyQuests;
    }

    public List<Badge> getBadges() {
        return badges;
    }

    public int getQuestProgress(PlayerProfile profile, DailyQuest quest) {
        return switch (quest.getTargetType()) {
            case RUN_CODE -> Math.min(profile.getDailyCodeRuns(), quest.getTargetCount());
            case COMPLETE_MISSION -> Math.min(profile.getDailyMissionsCompleted(), quest.getTargetCount());
            case EARN_XP -> Math.min(profile.getDailyXpEarned(), quest.getTargetCount());
        };
    }

    public boolean isQuestReadyToClaim(PlayerProfile profile, DailyQuest quest) {
        return !profile.isQuestClaimed(quest.getId())
                && getQuestProgress(profile, quest) >= quest.getTargetCount();
    }

    /**
     * Evaluasi seluruh badge dan kembalikan daftar badge yang BARU terbuka.
     */
    public List<Badge> evaluateNewBadges(PlayerProfile profile, WorldRepository worldRepo) {
        List<Badge> newlyUnlocked = new ArrayList<>();

        check(profile, newlyUnlocked, "b-first-run", profile.getTotalCodeRuns() >= 1);
        check(profile, newlyUnlocked, "b-first-mission", !profile.getCompletedMissionIds().isEmpty());
        check(profile, newlyUnlocked, "b-level-5", profile.getLevel() >= 5);
        check(profile, newlyUnlocked, "b-master", profile.isMissionCompleted("k-boss"));

        checkWorldComplete(profile, worldRepo, newlyUnlocked, "village", "b-village-clear");
        checkWorldComplete(profile, worldRepo, newlyUnlocked, "forest", "b-forest-clear");
        checkWorldComplete(profile, worldRepo, newlyUnlocked, "academy", "b-academy-clear");
        checkWorldComplete(profile, worldRepo, newlyUnlocked, "city", "b-city-clear");

        return newlyUnlocked;
    }

    private void checkWorldComplete(PlayerProfile profile, WorldRepository repo,
                                    List<Badge> newlyUnlocked, String worldId, String badgeId) {
        repo.findWorldById(worldId).ifPresent(world -> {
            boolean allDone = world.getLessons().stream()
                    .allMatch(l -> profile.isMissionCompleted(l.getId()));
            check(profile, newlyUnlocked, badgeId, allDone);
        });
    }

    private void check(PlayerProfile profile, List<Badge> out, String badgeId, boolean condition) {
        if (condition && profile.unlockBadge(badgeId)) {
            badges.stream().filter(b -> b.getId().equals(badgeId)).findFirst().ifPresent(out::add);
        }
    }

    public boolean isWorldUnlocked(PlayerProfile profile, World world, WorldRepository repo) {
        if (world.getRequiredWorldId() == null) return true;
        if (profile.getXp() >= world.getRequiredXp()) return true;
        World prev = repo.findWorldById(world.getRequiredWorldId()).orElse(null);
        if (prev == null) return true;
        long done = prev.getLessons().stream()
                .filter(l -> profile.isMissionCompleted(l.getId()))
                .count();
        return done >= world.getRequiredPrevMissions();
    }
}
