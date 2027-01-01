package com.javalogic.models;

import java.awt.Color;
import java.util.List;
import java.util.Objects;

/**
 * Representasi satu dunia petualangan belajar pada JavaLogic Studio.
 */
public class World {
    private final String id;
    private final String name;
    private final String subtitle;
    private final String description;
    private final String assetPath;
    private final Color themeColor;
    private final int requiredXp;
    private final String requiredWorldId;
    private final int requiredPrevMissions;
    private final double mapX;
    private final double mapY;
    private final List<MissionLesson> lessons;

    public World(String id, String name, String subtitle, String description,
                 String assetPath, Color themeColor, int requiredXp,
                 String requiredWorldId, int requiredPrevMissions,
                 double mapX, double mapY, List<MissionLesson> lessons) {
        this.id = Objects.requireNonNull(id);
        this.name = Objects.requireNonNull(name);
        this.subtitle = subtitle;
        this.description = description;
        this.assetPath = assetPath;
        this.themeColor = themeColor;
        this.requiredXp = requiredXp;
        this.requiredWorldId = requiredWorldId;
        this.requiredPrevMissions = requiredPrevMissions;
        this.mapX = mapX;
        this.mapY = mapY;
        this.lessons = List.copyOf(lessons);
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getSubtitle() { return subtitle; }
    public String getDescription() { return description; }
    public String getAssetPath() { return assetPath; }
    public Color getThemeColor() { return themeColor; }
    public int getRequiredXp() { return requiredXp; }
    public String getRequiredWorldId() { return requiredWorldId; }
    public int getRequiredPrevMissions() { return requiredPrevMissions; }
    public double getMapX() { return mapX; }
    public double getMapY() { return mapY; }
    public List<MissionLesson> getLessons() { return lessons; }
}
