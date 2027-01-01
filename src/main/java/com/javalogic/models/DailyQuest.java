package com.javalogic.models;

/**
 * Misi harian (daily coding quest) yang memberikan bonus XP.
 */
public class DailyQuest {
    public enum TargetType { RUN_CODE, COMPLETE_MISSION, EARN_XP }

    private final String id;
    private final String title;
    private final String description;
    private final TargetType targetType;
    private final int targetCount;
    private final int xpReward;

    public DailyQuest(String id, String title, String description,
                      TargetType targetType, int targetCount, int xpReward) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.targetType = targetType;
        this.targetCount = targetCount;
        this.xpReward = xpReward;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public TargetType getTargetType() { return targetType; }
    public int getTargetCount() { return targetCount; }
    public int getXpReward() { return xpReward; }
}
