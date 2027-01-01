package com.javalogic.views;

import com.javalogic.config.Theme;
import com.javalogic.controllers.GameController;
import com.javalogic.controllers.QuizController;
import com.javalogic.models.Difficulty;
import com.javalogic.models.QuizQuestion;
import com.javalogic.views.components.CardPanel;
import com.javalogic.views.components.CodeViewerPane;
import com.javalogic.views.components.RoundedButton;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.Timer;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.List;

/**
 * Antarmuka Ujian & Kuis Java bergaya IDE (Exam IDE):
 * - Tema gelap cozy fantasy selaras dengan JavaLogic Studio 2.0
 * - Countdown timer ujian
 * - Panel navigator nomor soal (Lembar Ujian)
 * - CodeViewerPane dengan syntax highlighting untuk soal kode Java
 * - Pilihan jawaban besar A/B/C/D, penilaian otomatis, pembahasan, & bonus XP
 */
public class QuizPanel extends JPanel {
    private static final int EXAM_DURATION_SECONDS = 600; // 10 menit

    private final QuizController quizController;
    private final GameController gameController;
    private final JComboBox<String> difficultyFilter;
    private final JLabel timerLbl = new JLabel("10:00");
    private final JLabel progressLbl = new JLabel();
    private final JLabel badgeLbl = new JLabel();
    private final JLabel summaryLbl = new JLabel();
    private final JPanel navGrid = new JPanel(new GridLayout(0, 4, 8, 8));
    private final JTextArea questionArea = new JTextArea();
    private final CodeViewerPane codeSnippetPane = new CodeViewerPane();
    private final JPanel optionsPanel = new JPanel();
    private final JTextArea explanationArea = new JTextArea();
    private final JLabel resultBanner = new JLabel();
    private final RoundedButton prevBtn = new RoundedButton("Sebelumnya", Theme.SURFACE_ALT, Theme.SURFACE_HOVER, Theme.TEXT);
    private final RoundedButton nextBtn = new RoundedButton("Berikutnya", Theme.PRIMARY, Theme.PRIMARY_HOVER, Color.WHITE);
    private final RoundedButton submitBtn = new RoundedButton("Kumpulkan Ujian", Theme.SUCCESS_DARK, Theme.SUCCESS, Color.WHITE);

    private int remainingSeconds = EXAM_DURATION_SECONDS;
    private final Timer examTimer;

    public QuizPanel(QuizController quizController) {
        this(quizController, null);
    }

    public QuizPanel(QuizController quizController, GameController gameController) {
        this.quizController = quizController;
        this.gameController = gameController;

        setBackground(Theme.BACKGROUND);
        setLayout(new BorderLayout(0, 14));
        setBorder(new EmptyBorder(20, 24, 22, 24));

        // Top Exam Bar
        JPanel topBar = new JPanel(new BorderLayout(12, 0));
        topBar.setOpaque(false);
        JPanel headText = new JPanel(new BorderLayout(0, 2));
        headText.setOpaque(false);
        JLabel title = new JLabel("Java Exam & Quiz IDE");
        title.setFont(Theme.FONT_TITLE);
        title.setForeground(Theme.TEXT);
        JLabel sub = new JLabel("Latihan ujian pilihan ganda dengan snippet kode Java, timer, pembahasan otomatis, dan bonus XP.");
        sub.setFont(Theme.FONT_BODY);
        sub.setForeground(Theme.TEXT_MUTED);
        headText.add(title, BorderLayout.NORTH);
        headText.add(sub, BorderLayout.CENTER);

        JPanel controls = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 4));
        controls.setOpaque(false);
        timerLbl.setFont(Theme.FONT_SUBTITLE);
        timerLbl.setForeground(Theme.GOLD);
        timerLbl.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.GOLD_DARK, 1, true),
                new EmptyBorder(6, 12, 6, 12)
        ));

        difficultyFilter = new JComboBox<>(new String[]{"Semua Level", "Easy", "Medium", "Hard"});
        difficultyFilter.setFont(Theme.FONT_BODY);
        RoundedButton resetBtn = new RoundedButton("Mulai Ulang", Theme.SURFACE_ALT, Theme.SURFACE_HOVER, Theme.TEXT);
        resetBtn.addActionListener(e -> restartQuiz());
        difficultyFilter.addActionListener(e -> restartQuiz());

        controls.add(timerLbl);
        controls.add(difficultyFilter);
        controls.add(resetBtn);
        topBar.add(headText, BorderLayout.CENTER);
        topBar.add(controls, BorderLayout.EAST);
        add(topBar, BorderLayout.NORTH);

        // Body: Left navigator sheet + Right IDE exam card
        JPanel body = new JPanel(new BorderLayout(16, 0));
        body.setOpaque(false);

        CardPanel navCard = new CardPanel(new BorderLayout(0, 12));
        navCard.setPreferredSize(new Dimension(235, 0));
        JLabel navTitle = new JLabel("Navigator Soal");
        navTitle.setFont(Theme.FONT_SECTION);
        navTitle.setForeground(Theme.GOLD);
        navGrid.setOpaque(false);
        summaryLbl.setFont(Theme.FONT_SMALL);
        summaryLbl.setForeground(Theme.TEXT_MUTED);
        JPanel navWrap = new JPanel(new BorderLayout(0, 10));
        navWrap.setOpaque(false);
        navWrap.add(navGrid, BorderLayout.NORTH);
        navCard.add(navTitle, BorderLayout.NORTH);
        navCard.add(navWrap, BorderLayout.CENTER);
        navCard.add(summaryLbl, BorderLayout.SOUTH);

        CardPanel examCard = new CardPanel(new BorderLayout(0, 12));
        JPanel meta = new JPanel(new BorderLayout());
        meta.setOpaque(false);
        progressLbl.setFont(Theme.FONT_BODY_BOLD);
        progressLbl.setForeground(Theme.TEXT_MUTED);
        badgeLbl.setFont(Theme.FONT_BADGE);
        badgeLbl.setForeground(Theme.GOLD);
        meta.add(progressLbl, BorderLayout.WEST);
        meta.add(badgeLbl, BorderLayout.EAST);

        questionArea.setEditable(false);
        questionArea.setLineWrap(true);
        questionArea.setWrapStyleWord(true);
        questionArea.setFont(Theme.FONT_SUBTITLE);
        questionArea.setForeground(Theme.TEXT);
        questionArea.setOpaque(false);
        questionArea.setAlignmentX(LEFT_ALIGNMENT);

        codeSnippetPane.setPreferredSize(new Dimension(0, 130));
        codeSnippetPane.setMaximumSize(new Dimension(Integer.MAX_VALUE, 155));
        codeSnippetPane.setAlignmentX(LEFT_ALIGNMENT);

        optionsPanel.setOpaque(false);
        optionsPanel.setLayout(new BoxLayout(optionsPanel, BoxLayout.Y_AXIS));
        optionsPanel.setAlignmentX(LEFT_ALIGNMENT);

        resultBanner.setFont(Theme.FONT_SUBTITLE);
        resultBanner.setVisible(false);
        resultBanner.setAlignmentX(LEFT_ALIGNMENT);

        explanationArea.setEditable(false);
        explanationArea.setLineWrap(true);
        explanationArea.setWrapStyleWord(true);
        explanationArea.setFont(Theme.FONT_BODY);
        explanationArea.setBackground(new Color(17, 25, 45));
        explanationArea.setForeground(Theme.ACCENT);
        explanationArea.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.BORDER_LIGHT, 1, true),
                new EmptyBorder(10, 14, 10, 14)
        ));
        explanationArea.setVisible(false);
        explanationArea.setAlignmentX(LEFT_ALIGNMENT);

        JPanel center = new JPanel();
        center.setOpaque(false);
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.add(questionArea);
        center.add(Box.createVerticalStrut(10));
        center.add(codeSnippetPane);
        center.add(Box.createVerticalStrut(14));
        center.add(optionsPanel);
        center.add(Box.createVerticalStrut(12));
        center.add(resultBanner);
        center.add(Box.createVerticalStrut(8));
        center.add(explanationArea);

        JScrollPane scroll = new JScrollPane(center);
        scroll.setBorder(null);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        scroll.getVerticalScrollBar().setUnitIncrement(16);

        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        footer.setOpaque(false);
        prevBtn.addActionListener(e -> { quizController.previous(); renderQuestion(); });
        nextBtn.addActionListener(e -> { quizController.next(); renderQuestion(); });
        submitBtn.addActionListener(e -> submitExam());
        footer.add(prevBtn);
        footer.add(nextBtn);
        footer.add(submitBtn);

        examCard.add(meta, BorderLayout.NORTH);
        examCard.add(scroll, BorderLayout.CENTER);
        examCard.add(footer, BorderLayout.SOUTH);

        body.add(navCard, BorderLayout.WEST);
        body.add(examCard, BorderLayout.CENTER);
        add(body, BorderLayout.CENTER);

        examTimer = new Timer(1000, e -> {
            if (!quizController.isSubmitted() && remainingSeconds > 0) {
                remainingSeconds--;
                updateTimerLabel();
                if (remainingSeconds == 0) {
                    submitExam();
                }
            }
        });
        examTimer.start();

        renderQuestion();
    }

    private void updateTimerLabel() {
        int m = remainingSeconds / 60;
        int s = remainingSeconds % 60;
        timerLbl.setText(String.format("%02d:%02d", m, s));
        timerLbl.setForeground(remainingSeconds <= 60 ? Theme.DANGER : Theme.GOLD);
    }

    private void submitExam() {
        if (quizController.isSubmitted()) return;
        int score = quizController.submit();
        int bonusXp = Math.max(10, score / 2);
        if (gameController != null) {
            gameController.getProfile().addXp(bonusXp);
            gameController.getQuestService().evaluateNewBadges(
                    gameController.getProfile(), gameController.getWorldRepository());
        }
        String grade = score >= 85 ? "A (LULUS)" : score >= 70 ? "B (LULUS)" : score >= 55 ? "C (CUKUP)" : "D (ULANGI)";
        resultBanner.setText(String.format("Skor Ujian: %d%%  •  %d/%d Benar  •  Grade: %s  (+%d XP)",
                score, quizController.getCorrectCount(), quizController.getQuestions().size(), grade, bonusXp));
        resultBanner.setForeground(score >= 70 ? Theme.SUCCESS : Theme.WARNING);
        resultBanner.setVisible(true);
        renderQuestion();
    }

    private void restartQuiz() {
        String level = (String) difficultyFilter.getSelectedItem();
        Difficulty diff = switch (level) {
            case "Easy" -> Difficulty.EASY;
            case "Medium" -> Difficulty.MEDIUM;
            case "Hard" -> Difficulty.HARD;
            default -> null;
        };
        quizController.startQuiz(diff);
        remainingSeconds = EXAM_DURATION_SECONDS;
        updateTimerLabel();
        resultBanner.setVisible(false);
        renderQuestion();
    }

    private void renderNavigator() {
        navGrid.removeAll();
        List<QuizQuestion> questions = quizController.getQuestions();
        int current = quizController.getCurrentIndex();
        boolean submitted = quizController.isSubmitted();

        for (int i = 0; i < questions.size(); i++) {
            final int qIdx = i;
            Integer chosen = quizController.getSelectedAnswer(i);
            JButton btn = new JButton(String.valueOf(i + 1));
            btn.setFont(Theme.FONT_BODY_BOLD);
            btn.setFocusPainted(false);
            btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            btn.setPreferredSize(new Dimension(42, 38));

            Color bg = Theme.SURFACE_ALT;
            Color fg = Theme.TEXT_MUTED;
            Color border = Theme.BORDER;

            if (submitted) {
                boolean correct = chosen != null && questions.get(i).isCorrect(chosen);
                bg = correct ? Theme.SUCCESS_DARK : new Color(136, 36, 56);
                fg = Color.WHITE;
                border = correct ? Theme.SUCCESS : Theme.DANGER;
            } else if (chosen != null) {
                bg = Theme.PRIMARY;
                fg = Color.WHITE;
                border = Theme.ACCENT;
            }
            if (i == current) {
                border = Theme.GOLD;
            }

            btn.setBackground(bg);
            btn.setForeground(fg);
            btn.setOpaque(true);
            btn.setBorder(BorderFactory.createLineBorder(border, i == current ? 2 : 1, true));
            btn.addActionListener(e -> {
                jumpToQuestion(qIdx);
            });
            navGrid.add(btn);
        }
        navGrid.revalidate();
        navGrid.repaint();

        int answered = quizController.getAnsweredCount();
        int total = questions.size();
        summaryLbl.setText("<html>Terjawab: <b>" + answered + "</b> / " + total
                + "<br>Sisa belum dijawab: <b>" + (total - answered) + "</b></html>");
    }

    private void jumpToQuestion(int targetIndex) {
        while (quizController.getCurrentIndex() < targetIndex) {
            if (!quizController.next()) break;
        }
        while (quizController.getCurrentIndex() > targetIndex) {
            if (!quizController.previous()) break;
        }
        renderQuestion();
    }

    private void renderQuestion() {
        List<QuizQuestion> questions = quizController.getQuestions();
        int idx = quizController.getCurrentIndex();
        QuizQuestion q = quizController.getCurrentQuestion();
        boolean submitted = quizController.isSubmitted();
        Integer chosen = quizController.getSelectedAnswer(idx);

        progressLbl.setText(String.format("Soal %d dari %d", idx + 1, questions.size()));
        badgeLbl.setText(q.getTopic().toUpperCase() + "  •  " + q.getDifficulty().getLabel().toUpperCase());
        questionArea.setText(q.getQuestion());

        if (q.getCodeSnippet() != null && !q.getCodeSnippet().isBlank()) {
            codeSnippetPane.setCode(q.getCodeSnippet());
            codeSnippetPane.setVisible(true);
        } else {
            codeSnippetPane.setVisible(false);
        }

        optionsPanel.removeAll();
        String[] letters = {"A", "B", "C", "D", "E"};
        List<String> opts = q.getOptions();
        for (int i = 0; i < opts.size(); i++) {
            final int optionIdx = i;
            String prefix = i < letters.length ? letters[i] : String.valueOf(i + 1);
            String label = prefix + ".   " + opts.get(i);

            Color bg = Theme.SURFACE_ALT;
            Color border = Theme.BORDER;
            Color fg = Theme.TEXT;

            if (submitted) {
                if (i == q.getCorrectIndex()) {
                    bg = new Color(18, 68, 52);
                    border = Theme.SUCCESS;
                    fg = Theme.SUCCESS;
                    label += "   (Benar)";
                } else if (chosen != null && chosen == i) {
                    bg = new Color(82, 26, 38);
                    border = Theme.DANGER;
                    fg = Theme.DANGER;
                    label += "   (Pilihanmu)";
                }
            } else if (chosen != null && chosen == i) {
                bg = new Color(34, 62, 118);
                border = Theme.GOLD;
                fg = Color.WHITE;
            }

            JButton optBtn = new JButton(label);
            optBtn.setHorizontalAlignment(JButton.LEFT);
            optBtn.setFont(Theme.FONT_BODY_BOLD);
            optBtn.setBackground(bg);
            optBtn.setForeground(fg);
            optBtn.setFocusPainted(false);
            optBtn.setOpaque(true);
            optBtn.setEnabled(!submitted);
            optBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            optBtn.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(border, 2, true),
                    new EmptyBorder(11, 14, 11, 14)
            ));
            optBtn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 46));
            optBtn.setAlignmentX(LEFT_ALIGNMENT);
            optBtn.addActionListener(e -> {
                quizController.setAnswer(idx, optionIdx);
                renderQuestion();
            });

            optionsPanel.add(optBtn);
            optionsPanel.add(Box.createVerticalStrut(8));
        }
        optionsPanel.revalidate();
        optionsPanel.repaint();

        if (submitted) {
            explanationArea.setText("Pembahasan: " + q.getExplanation());
            explanationArea.setVisible(true);
        } else {
            explanationArea.setVisible(false);
        }

        prevBtn.setEnabled(idx > 0);
        nextBtn.setEnabled(idx < questions.size() - 1);
        submitBtn.setEnabled(!submitted);
        renderNavigator();
    }
}
