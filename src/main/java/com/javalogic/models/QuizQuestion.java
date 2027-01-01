package com.javalogic.models;

import java.util.List;
import java.util.Objects;

/**
 * Model data untuk satu soal pilihan ganda pada fitur Practice & Quiz.
 */
public class QuizQuestion {
    private final String id;
    private final String topic;
    private final Difficulty difficulty;
    private final String question;
    private final String codeSnippet;
    private final List<String> options;
    private final int correctIndex;
    private final String explanation;

    public QuizQuestion(String id, String topic, Difficulty difficulty,
                        String question, List<String> options,
                        int correctIndex, String explanation) {
        this(id, topic, difficulty, question, null, options, correctIndex, explanation);
    }

    public QuizQuestion(String id, String topic, Difficulty difficulty,
                        String question, String codeSnippet, List<String> options,
                        int correctIndex, String explanation) {
        this.id = Objects.requireNonNull(id);
        this.topic = Objects.requireNonNull(topic);
        this.difficulty = Objects.requireNonNull(difficulty);
        this.question = Objects.requireNonNull(question);
        this.codeSnippet = codeSnippet;
        this.options = List.copyOf(Objects.requireNonNull(options));
        if (correctIndex < 0 || correctIndex >= this.options.size()) {
            throw new IllegalArgumentException("Indeks jawaban benar tidak valid: " + correctIndex);
        }
        this.correctIndex = correctIndex;
        this.explanation = explanation;
    }

    public String getCodeSnippet() {
        return codeSnippet;
    }

    public String getId() {
        return id;
    }

    public String getTopic() {
        return topic;
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public String getQuestion() {
        return question;
    }

    public List<String> getOptions() {
        return options;
    }

    public int getCorrectIndex() {
        return correctIndex;
    }

    public String getExplanation() {
        return explanation;
    }

    public boolean isCorrect(int selectedIndex) {
        return selectedIndex == correctIndex;
    }
}
