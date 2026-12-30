package com.javalogic.controllers;

import com.javalogic.services.CodeExampleRepository;
import com.javalogic.services.LessonRepository;
import com.javalogic.services.ProgressService;
import com.javalogic.services.QuizRepository;

/**
 * Controller utama yang menyatukan seluruh layanan dan controller aplikasi.
 */
public class AppController {
    private final LessonRepository lessonRepository;
    private final CodeExampleRepository codeExampleRepository;
    private final QuizRepository quizRepository;
    private final ProgressController progressController;
    private final QuizController quizController;

    public AppController() {
        this.lessonRepository = new LessonRepository();
        this.codeExampleRepository = new CodeExampleRepository();
        this.quizRepository = new QuizRepository();
        ProgressService progressService = new ProgressService();
        this.progressController = new ProgressController(progressService, lessonRepository);
        this.quizController = new QuizController(quizRepository, progressController);
    }

    public LessonRepository getLessonRepository() {
        return lessonRepository;
    }

    public CodeExampleRepository getCodeExampleRepository() {
        return codeExampleRepository;
    }

    public QuizRepository getQuizRepository() {
        return quizRepository;
    }

    public ProgressController getProgressController() {
        return progressController;
    }

    public QuizController getQuizController() {
        return quizController;
    }
}
