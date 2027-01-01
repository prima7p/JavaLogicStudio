package com.javalogic.models;

import java.awt.Color;

/**
 * Lencana pencapaian (achievement badge) yang dapat dikoleksi pemain.
 */
public class Badge {
    private final String id;
    private final String title;
    private final String description;
    private final String symbol;
    private final Color accentColor;
    private final String unlockHint;

    public Badge(String id, String title, String description,
                 String symbol, Color accentColor, String unlockHint) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.symbol = symbol;
        this.accentColor = accentColor;
        this.unlockHint = unlockHint;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getSymbol() { return symbol; }
    public Color getAccentColor() { return accentColor; }
    public String getUnlockHint() { return unlockHint; }
}
