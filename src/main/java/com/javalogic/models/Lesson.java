package com.javalogic.models;

import java.util.Objects;

/**
 * Model data untuk satu materi pembelajaran.
 */
public class Lesson {
    private final String id;
    private final String title;
    private final LessonCategory category;
    private final String summary;
    private final String explanation;
    private final String codeExample;
    private final String sampleOutput;

    public Lesson(String id, String title, LessonCategory category,
                  String summary, String explanation,
                  String codeExample, String sampleOutput) {
        this.id = Objects.requireNonNull(id, "id tidak boleh null");
        this.title = Objects.requireNonNull(title, "title tidak boleh null");
        this.category = Objects.requireNonNull(category, "category tidak boleh null");
        this.summary = summary;
        this.explanation = explanation;
        this.codeExample = codeExample;
        this.sampleOutput = sampleOutput;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public LessonCategory getCategory() {
        return category;
    }

    public String getSummary() {
        return summary;
    }

    public String getExplanation() {
        return explanation;
    }

    public String getCodeExample() {
        return codeExample;
    }

    public String getSampleOutput() {
        return sampleOutput;
    }

    @Override
    public String toString() {
        return title;
    }
}
