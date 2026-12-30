package com.javalogic.views;

import com.javalogic.config.Theme;
import com.javalogic.controllers.QuizController;
import com.javalogic.models.Difficulty;
import com.javalogic.models.QuizQuestion;
import com.javalogic.utils.UIHelper;
import com.javalogic.views.components.CardPanel;
import com.javalogic.views.components.RoundedButton;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.util.List;

/**
 * Panel latihan soal pilihan ganda dengan filter tingkat kesulitan (Easy, Medium, Hard),
 * penilaian otomatis, dan pembahasan jawaban.
 */
public class QuizPanel extends JPanel {
    private final QuizController quizController;
    private final JComboBox<String> difficultyFilter;
    private final JLabel progressLbl = new JLabel();
    private final JLabel badgeLbl = new JLabel();
    private final JTextArea questionArea = new JTextArea();
    private final JPanel optionsPanel = new JPanel();
    private final JTextArea explanationArea = new JTextArea();
    private final JLabel resultBanner = new JLabel();
    private final RoundedButton prevBtn = new RoundedButton("Sebelumnya", Theme.SECONDARY, Theme.SECONDARY_LIGHT, Color.WHITE);
    private final RoundedButton nextBtn = new RoundedButton("Berikutnya");
    private final RoundedButton submitBtn = new RoundedButton("Kirim Jawaban", Theme.SUCCESS, Theme.SUCCESS.darker(), Color.WHITE);

    public QuizPanel(QuizController quizController) {
        this.quizController = quizController;
        setBackground(Theme.BACKGROUND);
        setLayout(new BorderLayout(0, 12));
        setBorder(new EmptyBorder(24, 28, 24, 28));

        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setOpaque(false);
        topBar.add(UIHelper.createPageHeader(
                "Practice & Quiz",
                "Uji pemahaman Java, Logika, OOP, serta Algoritma & Struktur Data dengan pembahasan otomatis."
        ), BorderLayout.CENTER);

        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 8));
        filterPanel.setOpaque(false);
        difficultyFilter = new JComboBox<>(new String[]{"Semua Level", "Easy", "Medium", "Hard"});
        difficultyFilter.setFont(Theme.FONT_BODY);
        RoundedButton resetBtn = new RoundedButton("Mulai Ulang");
        resetBtn.addActionListener(e -> restartQuiz());
        difficultyFilter.addActionListener(e -> restartQuiz());
        filterPanel.add(new JLabel("Kesulitan:"));
        filterPanel.add(difficultyFilter);
        filterPanel.add(resetBtn);
        topBar.add(filterPanel, BorderLayout.EAST);
        add(topBar, BorderLayout.NORTH);

        CardPanel card = new CardPanel(new BorderLayout(0, 14));

        JPanel meta = new JPanel(new BorderLayout());
        meta.setOpaque(false);
        progressLbl.setFont(Theme.FONT_BODY_BOLD);
        progressLbl.setForeground(Theme.TEXT_MUTED);
        badgeLbl.setFont(Theme.FONT_BADGE);
        badgeLbl.setForeground(Theme.PRIMARY);
        meta.add(progressLbl, BorderLayout.WEST);
        meta.add(badgeLbl, BorderLayout.EAST);

        questionArea.setEditable(false);
        questionArea.setLineWrap(true);
        questionArea.setWrapStyleWord(true);
        questionArea.setFont(Theme.FONT_SUBTITLE);
        questionArea.setForeground(Theme.TEXT);
        questionArea.setOpaque(false);

        optionsPanel.setOpaque(false);
        optionsPanel.setLayout(new BoxLayout(optionsPanel, BoxLayout.Y_AXIS));

        explanationArea.setEditable(false);
        explanationArea.setLineWrap(true);
        explanationArea.setWrapStyleWord(true);
        explanationArea.setFont(Theme.FONT_BODY);
        explanationArea.setBackground(new Color(241, 245, 249));
        explanationArea.setForeground(Theme.TEXT);
        explanationArea.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.BORDER, 1, true),
                new EmptyBorder(10, 12, 10, 12)
        ));
        explanationArea.setVisible(false);

        resultBanner.setFont(Theme.FONT_SECTION);
        resultBanner.setForeground(Theme.PRIMARY);
        resultBanner.setVisible(false);

        JPanel center = new JPanel();
        center.setOpaque(false);
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        questionArea.setAlignmentX(LEFT_ALIGNMENT);
        optionsPanel.setAlignmentX(LEFT_ALIGNMENT);
        explanationArea.setAlignmentX(LEFT_ALIGNMENT);
        resultBanner.setAlignmentX(LEFT_ALIGNMENT);

        center.add(questionArea);
        center.add(Box.createVerticalStrut(12));
        center.add(optionsPanel);
        center.add(Box.createVerticalStrut(14));
        center.add(resultBanner);
        center.add(Box.createVerticalStrut(8));
        center.add(explanationArea);

        JScrollPane scroll = new JScrollPane(center);
        scroll.setBorder(null);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);

        JPanel nav = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        nav.setOpaque(false);
        prevBtn.addActionListener(e -> {
            quizController.previous();
            renderQuestion();
        });
        nextBtn.addActionListener(e -> {
            quizController.next();
            renderQuestion();
        });
        submitBtn.addActionListener(e -> {
            int score = quizController.submit();
            resultBanner.setText(String.format(
                    "Skor Anda: %d%% (%d dari %d benar)",
                    score, quizController.getCorrectCount(), quizController.getQuestions().size()));
            resultBanner.setForeground(score >= 70 ? Theme.SUCCESS : Theme.WARNING.darker());
            resultBanner.setVisible(true);
            renderQuestion();
        });
        nav.add(prevBtn);
        nav.add(nextBtn);
        nav.add(submitBtn);

        card.add(meta, BorderLayout.NORTH);
        card.add(scroll, BorderLayout.CENTER);
        card.add(nav, BorderLayout.SOUTH);
        add(card, BorderLayout.CENTER);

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
        resultBanner.setVisible(false);
        renderQuestion();
    }

    private void renderQuestion() {
        List<QuizQuestion> questions = quizController.getQuestions();
        int idx = quizController.getCurrentIndex();
        QuizQuestion q = quizController.getCurrentQuestion();
        boolean submitted = quizController.isSubmitted();
        Integer chosen = quizController.getSelectedAnswer(idx);

        progressLbl.setText(String.format("Soal %d dari %d  •  Terjawab: %d/%d",
                idx + 1, questions.size(), quizController.getAnsweredCount(), questions.size()));
        badgeLbl.setText(q.getTopic() + "  |  " + q.getDifficulty().getLabel().toUpperCase());

        questionArea.setText(q.getQuestion());

        optionsPanel.removeAll();
        ButtonGroup group = new ButtonGroup();
        List<String> opts = q.getOptions();
        for (int i = 0; i < opts.size(); i++) {
            final int optionIdx = i;
            String label = opts.get(i);
            JRadioButton rb = new JRadioButton(label);
            rb.setFont(Theme.FONT_BODY);
            rb.setOpaque(false);
            rb.setEnabled(!submitted);
            rb.setSelected(chosen != null && chosen == optionIdx);

            if (submitted) {
                if (i == q.getCorrectIndex()) {
                    rb.setForeground(Theme.SUCCESS.darker());
                    rb.setText("✓ " + label + "  (Jawaban Benar)");
                } else if (chosen != null && chosen == i) {
                    rb.setForeground(Theme.DANGER);
                    rb.setText("✗ " + label + "  (Pilihan Anda)");
                }
            } else {
                rb.setForeground(Theme.TEXT);
            }

            rb.addActionListener(e -> {
                quizController.setAnswer(idx, optionIdx);
                progressLbl.setText(String.format("Soal %d dari %d  •  Terjawab: %d/%d",
                        idx + 1, questions.size(), quizController.getAnsweredCount(), questions.size()));
            });

            group.add(rb);
            optionsPanel.add(rb);
            optionsPanel.add(Box.createVerticalStrut(6));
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
    }
}
