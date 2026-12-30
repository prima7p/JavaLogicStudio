package com.javalogic.models;

import java.util.Objects;

/**
 * Model data untuk contoh program Java yang dapat dijalankan secara interaktif.
 */
public class CodeExample {
    private final String id;
    private final String title;
    private final String category;
    private final String description;
    private final String sourceCode;

    public CodeExample(String id, String title, String category,
                       String description, String sourceCode) {
        this.id = Objects.requireNonNull(id);
        this.title = Objects.requireNonNull(title);
        this.category = category;
        this.description = description;
        this.sourceCode = sourceCode;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    public String getSourceCode() {
        return sourceCode;
    }

    @Override
    public String toString() {
        return title;
    }
}
