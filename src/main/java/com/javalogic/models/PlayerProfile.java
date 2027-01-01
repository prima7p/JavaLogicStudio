package com.javalogic.models;

import java.time.LocalDate;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/**
 * Profil pemain lengkap: XP, level, misi selesai, badge, quest harian, dan streak.
 */
public class PlayerProfile {
    public static final int XP_PER_LEVEL = 120;

    private String playerName = "Adventurer";
    private int xp;
    private int totalCodeRuns;
    private int dailyCodeRuns;
    private int dailyMissionsCompleted;
    private int dailyXpEarned;
    private int streakDays = 1;
    private String lastActiveDate = LocalDate.now().toString();
    private String lastWorldId = "village";
    private String lastMissionId = "v-hello";

    private final Set<String> completedMissionIds = new HashSet<>();
    private final Set<String> unlockedBadgeIds = new HashSet<>();
    private final Set<String> claimedQuestIds = new HashSet<>();

    public void checkDailyReset(String today) {
        if (!today.equals(lastActiveDate)) {
            dailyCodeRuns = 0;
            dailyMissionsCompleted = 0;
            dailyXpEarned = 0;
            claimedQuestIds.clear();
            try {
                LocalDate prev = LocalDate.parse(lastActiveDate);
                LocalDate curr = LocalDate.parse(today);
                if (prev.plusDays(1).equals(curr)) {
                    streakDays++;
                } else if (curr.isAfter(prev.plusDays(1))) {
                    streakDays = 1;
                }
            } catch (Exception ignored) {
                streakDays = 1;
            }
            lastActiveDate = today;
        }
    }

    public int getLevel() {
        return 1 + (xp / XP_PER_LEVEL);
    }

    public int getXpIntoCurrentLevel() {
        return xp % XP_PER_LEVEL;
    }

    public int getXpForNextLevel() {
        return XP_PER_LEVEL;
    }

    public String getRankTitle() {
        int lvl = getLevel();
        if (lvl >= 10) return "Java Grandmaster";
        if (lvl >= 7) return "Code Architect";
        if (lvl >= 5) return "Algorithm Knight";
        if (lvl >= 3) return "Logic Explorer";
        return "Village Apprentice";
    }

    public void addXp(int amount) {
        if (amount > 0) {
            xp += amount;
            dailyXpEarned += amount;
        }
    }

    public void recordCodeRun() {
        totalCodeRuns++;
        dailyCodeRuns++;
    }

    public boolean completeMission(String missionId, int xpReward) {
        if (completedMissionIds.add(missionId)) {
            dailyMissionsCompleted++;
            addXp(xpReward);
            return true;
        }
        return false;
    }

    public boolean isMissionCompleted(String missionId) {
        return completedMissionIds.contains(missionId);
    }

    public boolean unlockBadge(String badgeId) {
        return unlockedBadgeIds.add(badgeId);
    }

    public boolean isBadgeUnlocked(String badgeId) {
        return unlockedBadgeIds.contains(badgeId);
    }

    public boolean claimQuest(String questId, int xpReward) {
        if (claimedQuestIds.add(questId)) {
            addXp(xpReward);
            return true;
        }
        return false;
    }

    public boolean isQuestClaimed(String questId) {
        return claimedQuestIds.contains(questId);
    }

    // Getters & Setters
    public String getPlayerName() { return playerName; }
    public void setPlayerName(String playerName) { this.playerName = playerName; }
    public int getXp() { return xp; }
    public void setXp(int xp) { this.xp = xp; }
    public int getTotalCodeRuns() { return totalCodeRuns; }
    public void setTotalCodeRuns(int totalCodeRuns) { this.totalCodeRuns = totalCodeRuns; }
    public int getDailyCodeRuns() { return dailyCodeRuns; }
    public void setDailyCodeRuns(int dailyCodeRuns) { this.dailyCodeRuns = dailyCodeRuns; }
    public int getDailyMissionsCompleted() { return dailyMissionsCompleted; }
    public void setDailyMissionsCompleted(int dailyMissionsCompleted) { this.dailyMissionsCompleted = dailyMissionsCompleted; }
    public int getDailyXpEarned() { return dailyXpEarned; }
    public void setDailyXpEarned(int dailyXpEarned) { this.dailyXpEarned = dailyXpEarned; }
    public int getStreakDays() { return streakDays; }
    public void setStreakDays(int streakDays) { this.streakDays = streakDays; }
    public String getLastActiveDate() { return lastActiveDate; }
    public void setLastActiveDate(String lastActiveDate) { this.lastActiveDate = lastActiveDate; }
    public String getLastWorldId() { return lastWorldId; }
    public void setLastWorldId(String lastWorldId) { this.lastWorldId = lastWorldId; }
    public String getLastMissionId() { return lastMissionId; }
    public void setLastMissionId(String lastMissionId) { this.lastMissionId = lastMissionId; }

    public Set<String> getCompletedMissionIds() { return Collections.unmodifiableSet(completedMissionIds); }
    public Set<String> getUnlockedBadgeIds() { return Collections.unmodifiableSet(unlockedBadgeIds); }
    public Set<String> getClaimedQuestIds() { return Collections.unmodifiableSet(claimedQuestIds); }

    public void loadCompleted(String id) { completedMissionIds.add(id); }
    public void loadBadge(String id) { unlockedBadgeIds.add(id); }
    public void loadClaimedQuest(String id) { claimedQuestIds.add(id); }
}
