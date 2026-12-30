package com.javalogic.models;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/**
 * Model progres belajar pengguna yang dapat disimpan ke file lokal.
 */
public class UserProgress {
    private final Set<String> completedLessonIds = new HashSet<>();
    private int bestQuizScore;
    private int totalQuizAttempts;
    private int lastQuizScore;
    private int totalExamplesRun;

    public Set<String> getCompletedLessonIds() {
        return Collections.unmodifiableSet(completedLessonIds);
    }

    public boolean isLessonCompleted(String lessonId) {
        return completedLessonIds.contains(lessonId);
    }

    public void markLessonCompleted(String lessonId) {
        completedLessonIds.add(lessonId);
    }

    public void unmarkLessonCompleted(String lessonId) {
        completedLessonIds.remove(lessonId);
    }

    public int getCompletedCount() {
        return completedLessonIds.size();
    }

    public int getBestQuizScore() {
        return bestQuizScore;
    }

    public void setBestQuizScore(int bestQuizScore) {
        this.bestQuizScore = bestQuizScore;
    }

    public int getTotalQuizAttempts() {
        return totalQuizAttempts;
    }

    public void setTotalQuizAttempts(int totalQuizAttempts) {
        this.totalQuizAttempts = totalQuizAttempts;
    }

    public int getLastQuizScore() {
        return lastQuizScore;
    }

    public void setLastQuizScore(int lastQuizScore) {
        this.lastQuizScore = lastQuizScore;
    }

    public void recordQuizResult(int scorePercentage) {
        this.totalQuizAttempts++;
        this.lastQuizScore = scorePercentage;
        if (scorePercentage > this.bestQuizScore) {
            this.bestQuizScore = scorePercentage;
        }
    }

    public int getTotalExamplesRun() {
        return totalExamplesRun;
    }

    public void setTotalExamplesRun(int totalExamplesRun) {
        this.totalExamplesRun = totalExamplesRun;
    }

    public void incrementExamplesRun() {
        this.totalExamplesRun++;
    }
}
