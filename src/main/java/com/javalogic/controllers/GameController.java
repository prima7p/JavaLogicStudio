package com.javalogic.controllers;

import com.javalogic.models.Badge;
import com.javalogic.models.DailyQuest;
import com.javalogic.models.MissionLesson;
import com.javalogic.models.PlayerProfile;
import com.javalogic.models.World;
import com.javalogic.services.GameProgressService;
import com.javalogic.services.QuestService;
import com.javalogic.services.SafeJavaRunnerService;
import com.javalogic.services.WorldRepository;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

/**
 * Controller utama pengalaman gamifikasi JavaLogic Studio.
 */
public class GameController {
    @FunctionalInterface
    public interface RewardListener {
        void onReward(String title, String subtitle, Color accent);
    }

    private final WorldRepository worldRepository;
    private final QuestService questService;
    private final GameProgressService saveService;
    private final SafeJavaRunnerService javaRunner;
    private final PlayerProfile profile;
    private final List<Runnable> stateListeners = new ArrayList<>();
    private final List<RewardListener> rewardListeners = new ArrayList<>();

    public GameController() {
        this.worldRepository = new WorldRepository();
        this.questService = new QuestService();
        this.saveService = new GameProgressService();
        this.javaRunner = new SafeJavaRunnerService();
        this.profile = saveService.load();
    }

    public void addStateListener(Runnable listener) { stateListeners.add(listener); }
    public void addRewardListener(RewardListener listener) { rewardListeners.add(listener); }

    private void notifyStateChanged() {
        saveService.save(profile);
        stateListeners.forEach(Runnable::run);
    }

    private void emitReward(String title, String subtitle, Color accent) {
        rewardListeners.forEach(l -> l.onReward(title, subtitle, accent));
    }

    public WorldRepository getWorldRepository() { return worldRepository; }
    public QuestService getQuestService() { return questService; }
    public SafeJavaRunnerService getJavaRunner() { return javaRunner; }
    public PlayerProfile getProfile() { return profile; }

    public boolean isWorldUnlocked(World world) {
        return questService.isWorldUnlocked(profile, world, worldRepository);
    }

    public int countCompletedInWorld(World world) {
        return (int) world.getLessons().stream()
                .filter(l -> profile.isMissionCompleted(l.getId()))
                .count();
    }

    public int getOverallCompletionPercent() {
        int total = worldRepository.getTotalMissions();
        if (total == 0) return 0;
        return (int) Math.round((profile.getCompletedMissionIds().size() * 100.0) / total);
    }

    public void setActiveMission(MissionLesson lesson) {
        profile.setLastWorldId(lesson.getWorldId());
        profile.setLastMissionId(lesson.getId());
        saveService.save(profile);
    }

    public SafeJavaRunnerService.ExecutionResult runCode(String sourceCode) {
        SafeJavaRunnerService.ExecutionResult res = javaRunner.execute(sourceCode);
        profile.recordCodeRun();
        List<Badge> newBadges = questService.evaluateNewBadges(profile, worldRepository);
        notifyStateChanged();
        if (!newBadges.isEmpty()) {
            Badge b = newBadges.get(0);
            emitReward("Badge Unlocked!", b.getSymbol() + " " + b.getTitle(), b.getAccentColor());
        }
        return res;
    }

    public boolean tryCompleteMission(MissionLesson lesson, SafeJavaRunnerService.ExecutionResult result) {
        if (!result.succeeded()) return false;
        String output = result.stdout() == null ? "" : result.stdout();
        if (!output.contains(lesson.getExpectedOutputContains())) {
            return false;
        }

        int oldLevel = profile.getLevel();
        boolean firstTime = profile.completeMission(lesson.getId(), lesson.getXpReward());
        List<Badge> newBadges = questService.evaluateNewBadges(profile, worldRepository);
        notifyStateChanged();

        if (firstTime) {
            if (profile.getLevel() > oldLevel) {
                emitReward("LEVEL UP! Level " + profile.getLevel(),
                        "+" + lesson.getXpReward() + " XP • " + profile.getRankTitle(),
                        com.javalogic.config.Theme.GOLD);
            } else if (!newBadges.isEmpty()) {
                Badge b = newBadges.get(0);
                emitReward("+" + lesson.getXpReward() + " XP • Badge Baru!",
                        b.getSymbol() + " " + b.getTitle(), b.getAccentColor());
            } else {
                emitReward("Mission Complete! +" + lesson.getXpReward() + " XP",
                        lesson.getTitle() + " berhasil diselesaikan!",
                        com.javalogic.config.Theme.SUCCESS);
            }
        }
        return true;
    }

    public boolean claimQuest(DailyQuest quest) {
        if (!questService.isQuestReadyToClaim(profile, quest)) return false;
        int oldLevel = profile.getLevel();
        if (profile.claimQuest(quest.getId(), quest.getXpReward())) {
            questService.evaluateNewBadges(profile, worldRepository);
            notifyStateChanged();
            if (profile.getLevel() > oldLevel) {
                emitReward("LEVEL UP! Level " + profile.getLevel(),
                        "Quest reward +" + quest.getXpReward() + " XP!",
                        com.javalogic.config.Theme.GOLD);
            } else {
                emitReward("Quest Claimed! +" + quest.getXpReward() + " XP",
                        quest.getTitle(), com.javalogic.config.Theme.GOLD);
            }
            return true;
        }
        return false;
    }

    public MissionLesson getContinueMission() {
        return worldRepository.findMissionById(profile.getLastMissionId())
                .orElse(worldRepository.getAllWorlds().get(0).getLessons().get(0));
    }
}
