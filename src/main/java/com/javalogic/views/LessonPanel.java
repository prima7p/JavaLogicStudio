package com.javalogic.views;

import com.javalogic.config.Theme;
import com.javalogic.controllers.ProgressController;
import com.javalogic.models.Lesson;
import com.javalogic.models.LessonCategory;
import com.javalogic.utils.UIHelper;
import com.javalogic.views.components.CardPanel;
import com.javalogic.views.components.CodeViewerPane;
import com.javalogic.views.components.RoundedButton;

import javax.swing.BorderFactory;
import javax.swing.DefaultListCellRenderer;
import javax.swing.DefaultListModel;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTextArea;
import javax.swing.ListSelectionModel;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.util.List;

/**
 * Panel pembaca materi pembelajaran berdasarkan kategori
 * (Basic Java, Logic Programming, OOP, Algorithm & Data Structure).
 */
public class LessonPanel extends JPanel {
    private final ProgressController progressController;
    private final DefaultListModel<Lesson> listModel = new DefaultListModel<>();
    private final JList<Lesson> lessonList;
    private final JLabel lessonTitleLbl;
    private final JLabel lessonSummaryLbl;
    private final JTextArea explanationArea;
    private final CodeViewerPane codeViewer;
    private final JTextArea outputArea;
    private final RoundedButton completeBtn;
    private Lesson currentLesson;

    public LessonPanel(LessonCategory category, List<Lesson> lessons, ProgressController progressController) {
        this.progressController = progressController;

        setBackground(Theme.BACKGROUND);
        setLayout(new BorderLayout(0, 12));
        setBorder(new EmptyBorder(24, 28, 24, 28));

        add(UIHelper.createPageHeader(
                category.getDisplayName(),
                "Pilih topik di sebelah kiri untuk membaca materi, contoh kode Java, dan simulasi output."
        ), BorderLayout.NORTH);

        lessons.forEach(listModel::addElement);
        lessonList = new JList<>(listModel);
        lessonList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        lessonList.setFont(Theme.FONT_BODY);
        lessonList.setFixedCellHeight(38);
        lessonList.setCellRenderer(new LessonCellRenderer());

        CardPanel leftCard = new CardPanel(new BorderLayout(0, 8), Theme.SURFACE, Theme.BORDER, 14, 12);
        leftCard.setPreferredSize(new Dimension(260, 0));
        JLabel listHeader = new JLabel("Daftar Materi (" + lessons.size() + ")");
        listHeader.setFont(Theme.FONT_SECTION);
        listHeader.setForeground(Theme.TEXT);
        leftCard.add(listHeader, BorderLayout.NORTH);
        JScrollPane listScroll = new JScrollPane(lessonList);
        listScroll.setBorder(BorderFactory.createLineBorder(Theme.BORDER));
        leftCard.add(listScroll, BorderLayout.CENTER);

        // Right detail area
        lessonTitleLbl = new JLabel();
        lessonTitleLbl.setFont(Theme.FONT_SUBTITLE);
        lessonTitleLbl.setForeground(Theme.TEXT);

        lessonSummaryLbl = new JLabel();
        lessonSummaryLbl.setFont(Theme.FONT_BODY);
        lessonSummaryLbl.setForeground(Theme.TEXT_MUTED);

        completeBtn = new RoundedButton("Tandai Selesai", Theme.SUCCESS, Theme.SUCCESS.darker(), Color.WHITE);
        completeBtn.addActionListener(e -> {
            if (currentLesson != null) {
                progressController.toggleLessonCompleted(currentLesson.getId());
                updateCompleteButton();
                lessonList.repaint();
            }
        });

        JPanel detailHeader = new JPanel(new BorderLayout(12, 4));
        detailHeader.setOpaque(false);
        JPanel titleStack = new JPanel(new BorderLayout(0, 2));
        titleStack.setOpaque(false);
        titleStack.add(lessonTitleLbl, BorderLayout.NORTH);
        titleStack.add(lessonSummaryLbl, BorderLayout.CENTER);
        detailHeader.add(titleStack, BorderLayout.CENTER);
        detailHeader.add(completeBtn, BorderLayout.EAST);

        explanationArea = new JTextArea();
        explanationArea.setEditable(false);
        explanationArea.setLineWrap(true);
        explanationArea.setWrapStyleWord(true);
        explanationArea.setFont(Theme.FONT_BODY);
        explanationArea.setForeground(Theme.TEXT);
        explanationArea.setBackground(Theme.SURFACE);
        explanationArea.setBorder(new EmptyBorder(10, 12, 10, 12));
        JScrollPane expScroll = new JScrollPane(explanationArea);
        expScroll.setBorder(BorderFactory.createLineBorder(Theme.BORDER, 1, true));
        expScroll.setPreferredSize(new Dimension(0, 160));

        codeViewer = new CodeViewerPane();

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(Theme.FONT_CODE_SMALL);
        outputArea.setForeground(new Color(74, 222, 128));
        outputArea.setBackground(new Color(30, 41, 59));
        outputArea.setBorder(new EmptyBorder(10, 12, 10, 12));
        JScrollPane outScroll = new JScrollPane(outputArea);
        outScroll.setBorder(BorderFactory.createLineBorder(Theme.SECONDARY, 1, true));
        outScroll.setPreferredSize(new Dimension(0, 100));

        JPanel codeAndOut = new JPanel(new BorderLayout(0, 8));
        codeAndOut.setOpaque(false);
        JLabel codeLabel = new JLabel("Contoh Kode Java");
        codeLabel.setFont(Theme.FONT_BODY_BOLD);
        codeLabel.setForeground(Theme.TEXT);
        codeAndOut.add(codeLabel, BorderLayout.NORTH);
        codeAndOut.add(codeViewer, BorderLayout.CENTER);

        JPanel outWrap = new JPanel(new BorderLayout(0, 4));
        outWrap.setOpaque(false);
        JLabel outLabel = new JLabel("Output Program");
        outLabel.setFont(Theme.FONT_BODY_BOLD);
        outLabel.setForeground(Theme.TEXT);
        outWrap.add(outLabel, BorderLayout.NORTH);
        outWrap.add(outScroll, BorderLayout.CENTER);
        codeAndOut.add(outWrap, BorderLayout.SOUTH);

        JSplitPane rightSplit = new JSplitPane(JSplitPane.VERTICAL_SPLIT, expScroll, codeAndOut);
        rightSplit.setResizeWeight(0.32);
        rightSplit.setBorder(null);
        rightSplit.setOpaque(false);

        CardPanel rightCard = new CardPanel(new BorderLayout(0, 12));
        rightCard.add(detailHeader, BorderLayout.NORTH);
        rightCard.add(rightSplit, BorderLayout.CENTER);

        JSplitPane mainSplit = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, leftCard, rightCard);
        mainSplit.setDividerLocation(270);
        mainSplit.setBorder(null);
        mainSplit.setOpaque(false);
        add(mainSplit, BorderLayout.CENTER);

        lessonList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                showLesson(lessonList.getSelectedValue());
            }
        });

        if (!lessons.isEmpty()) {
            lessonList.setSelectedIndex(0);
        }
    }

    private void showLesson(Lesson lesson) {
        if (lesson == null) return;
        currentLesson = lesson;
        lessonTitleLbl.setText(lesson.getTitle());
        lessonSummaryLbl.setText(lesson.getSummary());
        explanationArea.setText(lesson.getExplanation());
        explanationArea.setCaretPosition(0);
        codeViewer.setCode(lesson.getCodeExample());
        outputArea.setText(lesson.getSampleOutput());
        updateCompleteButton();
    }

    private void updateCompleteButton() {
        if (currentLesson == null) return;
        boolean done = progressController.isLessonCompleted(currentLesson.getId());
        if (done) {
            completeBtn.setText("✓ Selesai");
            completeBtn.setButtonColors(Theme.PRIMARY, Theme.PRIMARY_HOVER);
        } else {
            completeBtn.setText("Tandai Selesai");
            completeBtn.setButtonColors(Theme.SUCCESS, Theme.SUCCESS.darker());
        }
    }

    private class LessonCellRenderer extends DefaultListCellRenderer {
        @Override
        public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                                                      boolean isSelected, boolean cellHasFocus) {
            JLabel label = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
            if (value instanceof Lesson lesson) {
                boolean done = progressController.isLessonCompleted(lesson.getId());
                label.setText((done ? "✓ " : "○ ") + lesson.getTitle());
                label.setBorder(new EmptyBorder(0, 10, 0, 8));
                if (isSelected) {
                    label.setBackground(Theme.PRIMARY);
                    label.setForeground(Color.WHITE);
                } else {
                    label.setBackground(Theme.SURFACE);
                    label.setForeground(done ? Theme.SUCCESS.darker() : Theme.TEXT);
                }
            }
            return label;
        }
    }
}
