package com.javalogic.models;

import java.util.Objects;

/**
 * Model data mahasiswa untuk contoh program CRUD manajemen data mahasiswa.
 */
public class Student {
    private final String nim;
    private String name;
    private String major;
    private double score;

    public Student(String nim, String name, String major, double score) {
        this.nim = Objects.requireNonNull(nim, "NIM tidak boleh null").trim();
        this.name = Objects.requireNonNull(name, "Nama tidak boleh null").trim();
        this.major = Objects.requireNonNull(major, "Jurusan tidak boleh null").trim();
        this.score = score;
    }

    public String getNim() {
        return nim;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name.trim();
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major.trim();
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public String getGrade() {
        if (score >= 85) return "A";
        if (score >= 75) return "B";
        if (score >= 65) return "C";
        if (score >= 50) return "D";
        return "E";
    }

    @Override
    public String toString() {
        return String.format("%s - %s (%s) | Nilai: %.1f (%s)", nim, name, major, score, getGrade());
    }
}
