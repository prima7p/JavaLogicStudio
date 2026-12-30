package com.javalogic.models;

import java.util.Objects;

/**
 * Model data buku untuk contoh program pengelolaan perpustakaan.
 */
public class Book {
    private final String code;
    private String title;
    private String author;
    private boolean borrowed;

    public Book(String code, String title, String author, boolean borrowed) {
        this.code = Objects.requireNonNull(code, "Kode buku tidak boleh null").trim();
        this.title = Objects.requireNonNull(title, "Judul tidak boleh null").trim();
        this.author = Objects.requireNonNull(author, "Penulis tidak boleh null").trim();
        this.borrowed = borrowed;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title.trim();
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author.trim();
    }

    public boolean isBorrowed() {
        return borrowed;
    }

    public void setBorrowed(boolean borrowed) {
        this.borrowed = borrowed;
    }

    public String getStatusLabel() {
        return borrowed ? "Dipinjam" : "Tersedia";
    }

    @Override
    public String toString() {
        return String.format("[%s] %s - %s (%s)", code, title, author, getStatusLabel());
    }
}
