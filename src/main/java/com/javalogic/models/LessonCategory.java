package com.javalogic.models;

/**
 * Kategori materi pembelajaran pada JavaLogic Studio.
 */
public enum LessonCategory {
    BASIC_JAVA("Basic Java", "Dasar Pemrograman Java"),
    LOGIC("Logic Programming", "Logika & Control Flow"),
    OOP("OOP", "Object-Oriented Programming"),
    ALGORITHMS("Algorithm & DS", "Algoritma & Struktur Data");

    private final String shortLabel;
    private final String displayName;

    LessonCategory(String shortLabel, String displayName) {
        this.shortLabel = shortLabel;
        this.displayName = displayName;
    }

    public String getShortLabel() {
        return shortLabel;
    }

    public String getDisplayName() {
        return displayName;
    }
}
