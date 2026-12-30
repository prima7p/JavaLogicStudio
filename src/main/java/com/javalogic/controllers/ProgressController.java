package com.javalogic.controllers;

import com.javalogic.models.Lesson;
import com.javalogic.models.LessonCategory;
import com.javalogic.models.UserProgress;
import com.javalogic.services.LessonRepository;
import com.javalogic.services.ProgressService;

import java.util.ArrayList;
import java.util.List;

/**
 * Controller pengelolaan progres belajar pengguna dan sinkronisasi antar view.
 */
public class ProgressController {
    private final ProgressService progressService;
    private final LessonRepository lessonRepository;
    private final UserProgress progress;
    private final List<Runnable> listeners = new ArrayList<>();

    public ProgressController(ProgressService progressService, LessonRepository lessonRepository) {
        this.progressService = progressService;
        this.lessonRepository = lessonRepository;
        this.progress = progressService.load();
    }

    public void addChangeListener(Runnable listener) {
        listeners.add(listener);
    }

    private void notifyListeners() {
        for (Runnable listener : listeners) {
            listener.run();
        }
    }

    public UserProgress getProgress() {
        return progress;
    }

    public boolean isLessonCompleted(String lessonId) {
        return progress.isLessonCompleted(lessonId);
    }

    public void toggleLessonCompleted(String lessonId) {
        if (progress.isLessonCompleted(lessonId)) {
            progress.unmarkLessonCompleted(lessonId);
        } else {
            progress.markLessonCompleted(lessonId);
        }
        progressService.save(progress);
        notifyListeners();
    }

    public void recordQuizScore(int scorePercentage) {
        progress.recordQuizResult(scorePercentage);
        progressService.save(progress);
        notifyListeners();
    }

    public void recordExampleRun() {
        progress.incrementExamplesRun();
        progressService.save(progress);
        notifyListeners();
    }

    public int getTotalLessons() {
        return lessonRepository.getAllLessons().size();
    }

    public int getCompletedLessonsCount() {
        return progress.getCompletedCount();
    }

    public int getOverallPercentage() {
        int total = getTotalLessons();
        if (total == 0) return 0;
        return (int) Math.round((getCompletedLessonsCount() * 100.0) / total);
    }

    public int getCompletedCountByCategory(LessonCategory category) {
        int count = 0;
        for (Lesson lesson : lessonRepository.getByCategory(category)) {
            if (progress.isLessonCompleted(lesson.getId())) {
                count++;
            }
        }
        return count;
    }

    public int getTotalCountByCategory(LessonCategory category) {
        return lessonRepository.countByCategory(category);
    }
}
