package com.javalogic.controllers;

import com.javalogic.models.Difficulty;
import com.javalogic.models.QuizQuestion;
import com.javalogic.services.QuizRepository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Controller logika sesi kuis, navigasi soal, dan penilaian otomatis.
 */
public class QuizController {
    private final QuizRepository quizRepository;
    private final ProgressController progressController;
    private List<QuizQuestion> currentQuestions;
    private final Map<Integer, Integer> selectedAnswers = new HashMap<>();
    private int currentIndex;
    private boolean submitted;

    public QuizController(QuizRepository quizRepository, ProgressController progressController) {
        this.quizRepository = quizRepository;
        this.progressController = progressController;
        startQuiz(null);
    }

    public void startQuiz(Difficulty difficulty) {
        this.currentQuestions = quizRepository.getByDifficulty(difficulty);
        this.selectedAnswers.clear();
        this.currentIndex = 0;
        this.submitted = false;
    }

    public List<QuizQuestion> getQuestions() {
        return currentQuestions;
    }

    public int getCurrentIndex() {
        return currentIndex;
    }

    public QuizQuestion getCurrentQuestion() {
        return currentQuestions.get(currentIndex);
    }

    public void setAnswer(int questionIndex, int optionIndex) {
        if (!submitted) {
            selectedAnswers.put(questionIndex, optionIndex);
        }
    }

    public Integer getSelectedAnswer(int questionIndex) {
        return selectedAnswers.get(questionIndex);
    }

    public boolean next() {
        if (currentIndex < currentQuestions.size() - 1) {
            currentIndex++;
            return true;
        }
        return false;
    }

    public boolean previous() {
        if (currentIndex > 0) {
            currentIndex--;
            return true;
        }
        return false;
    }

    public int getCorrectCount() {
        int correct = 0;
        for (int i = 0; i < currentQuestions.size(); i++) {
            Integer chosen = selectedAnswers.get(i);
            if (chosen != null && currentQuestions.get(i).isCorrect(chosen)) {
                correct++;
            }
        }
        return correct;
    }

    public int getScorePercentage() {
        if (currentQuestions.isEmpty()) return 0;
        return (int) Math.round((getCorrectCount() * 100.0) / currentQuestions.size());
    }

    public int submit() {
        if (!submitted) {
            submitted = true;
            int score = getScorePercentage();
            progressController.recordQuizScore(score);
            return score;
        }
        return getScorePercentage();
    }

    public boolean isSubmitted() {
        return submitted;
    }

    public int getAnsweredCount() {
        return selectedAnswers.size();
    }
}
