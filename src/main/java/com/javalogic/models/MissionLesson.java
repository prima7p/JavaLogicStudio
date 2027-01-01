package com.javalogic.models;

import java.util.Objects;

/**
 * Satu misi pembelajaran Java yang dapat dijalankan langsung dengan compiler nyata.
 */
public class MissionLesson {
    private final String id;
    private final String worldId;
    private final int order;
    private final String title;
    private final String summary;
    private final String explanation;
    private final String missionPrompt;
    private final String starterCode;
    private final String expectedOutputContains;
    private final String hint;
    private final int xpReward;
    private final double mapX; // 0.0..1.0 posisi relatif pada peta dunia
    private final double mapY; // 0.0..1.0 posisi relatif pada peta dunia

    public MissionLesson(String id, String worldId, int order, String title,
                         String summary, String explanation, String missionPrompt,
                         String starterCode, String expectedOutputContains,
                         String hint, int xpReward, double mapX, double mapY) {
        this.id = Objects.requireNonNull(id);
        this.worldId = Objects.requireNonNull(worldId);
        this.order = order;
        this.title = Objects.requireNonNull(title);
        this.summary = summary;
        this.explanation = explanation;
        this.missionPrompt = missionPrompt;
        this.starterCode = starterCode;
        this.expectedOutputContains = expectedOutputContains;
        this.hint = hint;
        this.xpReward = xpReward;
        this.mapX = mapX;
        this.mapY = mapY;
    }

    public String getId() { return id; }
    public String getWorldId() { return worldId; }
    public int getOrder() { return order; }
    public String getTitle() { return title; }
    public String getSummary() { return summary; }
    public String getExplanation() { return explanation; }
    public String getMissionPrompt() { return missionPrompt; }
    public String getStarterCode() { return starterCode; }
    public String getExpectedOutputContains() { return expectedOutputContains; }
    public String getHint() { return hint; }
    public int getXpReward() { return xpReward; }
    public double getMapX() { return mapX; }
    public double getMapY() { return mapY; }
}
