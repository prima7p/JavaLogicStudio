package com.javalogic.views;

import com.javalogic.config.Theme;
import com.javalogic.controllers.GameController;
import com.javalogic.models.MissionLesson;
import com.javalogic.models.World;
import com.javalogic.services.SafeJavaRunnerService;
import com.javalogic.views.components.CardPanel;
import com.javalogic.views.components.CodeEditorPane;
import com.javalogic.views.components.RoundedButton;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTextArea;
import javax.swing.SwingWorker;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.util.List;
import java.util.function.Consumer;

/**
 * Antarmuka pembelajaran & IDE interaktif:
 * - Penjelasan Java & Coding Mission card
 * - Editor kode dengan syntax highlighting
 * - Eksekusi Java NYATA via SafeJavaRunnerService (proses terpisah + timeout)
 * - Validasi misi otomatis & animasi reward XP
 */
public class LessonIdeView extends JPanel {
    private final GameController gameController;
    private final Consumer<World> onBackToWorld;

    private MissionLesson currentLesson;
    private World currentWorld;

    private final JLabel missionTitle = new JLabel();
    private final JLabel missionMeta = new JLabel();
    private final JTextArea explanationArea = new JTextArea();
    private final JTextArea promptArea = new JTextArea();
    private final JTextArea hintArea = new JTextArea();
    private final JLabel statusBadge = new JLabel();
    private final CodeEditorPane codeEditor = new CodeEditorPane();
    private final JTextArea consoleArea = new JTextArea();
    private final RoundedButton runBtn = new RoundedButton("Run & Check", Theme.SUCCESS_DARK, Theme.SUCCESS, Color.WHITE);
    private final RoundedButton nextBtn = new RoundedButton("Next Mission →", Theme.PRIMARY, Theme.PRIMARY_HOVER, Color.WHITE);

    public LessonIdeView(GameController gameController, Consumer<World> onBackToWorld) {
        this.gameController = gameController;
        this.onBackToWorld = onBackToWorld;

        setBackground(Theme.BACKGROUND);
        setLayout(new BorderLayout(0, 10));
        setBorder(new EmptyBorder(16, 22, 18, 22));

        // Top toolbar
        JPanel top = new JPanel(new BorderLayout(12, 0));
        top.setOpaque(false);
        RoundedButton backBtn = new RoundedButton("← Back", Theme.SURFACE_ALT, Theme.SURFACE_HOVER, Theme.TEXT);
        backBtn.addActionListener(e -> {
            if (currentWorld != null) onBackToWorld.accept(currentWorld);
        });

        JPanel titleStack = new JPanel(new BorderLayout(0, 2));
        titleStack.setOpaque(false);
        missionTitle.setFont(Theme.FONT_TITLE);
        missionTitle.setForeground(Theme.TEXT);
        missionMeta.setFont(Theme.FONT_SMALL);
        missionMeta.setForeground(Theme.GOLD);
        titleStack.add(missionTitle, BorderLayout.NORTH);
        titleStack.add(missionMeta, BorderLayout.CENTER);

        statusBadge.setFont(Theme.FONT_BODY_BOLD);
        statusBadge.setForeground(Theme.TEXT_MUTED);

        top.add(backBtn, BorderLayout.WEST);
        top.add(titleStack, BorderLayout.CENTER);
        top.add(statusBadge, BorderLayout.EAST);
        add(top, BorderLayout.NORTH);

        // Left panel: Story + Explanation + Mission Goal + Hint
        JPanel leftContent = new JPanel();
        leftContent.setOpaque(false);
        leftContent.setLayout(new BoxLayout(leftContent, BoxLayout.Y_AXIS));

        explanationArea.setEditable(false);
        explanationArea.setLineWrap(true);
        explanationArea.setWrapStyleWord(true);
        explanationArea.setFont(Theme.FONT_BODY);
        explanationArea.setForeground(Theme.TEXT);
        explanationArea.setOpaque(false);

        promptArea.setEditable(false);
        promptArea.setLineWrap(true);
        promptArea.setWrapStyleWord(true);
        promptArea.setFont(Theme.FONT_BODY_BOLD);
        promptArea.setForeground(Theme.GOLD);
        promptArea.setOpaque(false);

        hintArea.setEditable(false);
        hintArea.setLineWrap(true);
        hintArea.setWrapStyleWord(true);
        hintArea.setFont(Theme.FONT_SMALL);
        hintArea.setForeground(Theme.ACCENT);
        hintArea.setOpaque(false);
        hintArea.setVisible(false);

        CardPanel expCard = new CardPanel(new BorderLayout(0, 8));
        JLabel expH = new JLabel("Materi Pembelajaran");
        expH.setFont(Theme.FONT_SECTION);
        expH.setForeground(Theme.TEXT);
        expCard.add(expH, BorderLayout.NORTH);
        expCard.add(explanationArea, BorderLayout.CENTER);

        CardPanel missionCard = new CardPanel(new BorderLayout(0, 8),
                new Color(28, 39, 68), Theme.GOLD_DARK, 14, 14);
        JLabel mH = new JLabel("Coding Mission");
        mH.setFont(Theme.FONT_SECTION);
        mH.setForeground(Theme.GOLD);
        RoundedButton hintBtn = new RoundedButton("Show Hint", Theme.SURFACE_ALT, Theme.SURFACE_HOVER, Theme.ACCENT);
        hintBtn.addActionListener(e -> hintArea.setVisible(!hintArea.isVisible()));
        missionCard.add(mH, BorderLayout.NORTH);
        missionCard.add(promptArea, BorderLayout.CENTER);
        JPanel hintWrap = new JPanel(new BorderLayout(0, 6));
        hintWrap.setOpaque(false);
        hintWrap.add(hintBtn, BorderLayout.WEST);
        hintWrap.add(hintArea, BorderLayout.SOUTH);
        missionCard.add(hintWrap, BorderLayout.SOUTH);

        leftContent.add(expCard);
        leftContent.add(Box.createVerticalStrut(12));
        leftContent.add(missionCard);
        leftContent.add(Box.createVerticalGlue());

        JScrollPane leftScroll = new JScrollPane(leftContent);
        leftScroll.setBorder(null);
        leftScroll.getViewport().setBackground(Theme.BACKGROUND);
        leftScroll.setPreferredSize(new Dimension(410, 0));

        // Right panel: Code editor + controls + output console
        CardPanel editorCard = new CardPanel(new BorderLayout(0, 10));
        JPanel editorBar = new JPanel(new BorderLayout());
        editorBar.setOpaque(false);
        JLabel fileLbl = new JLabel("Main.java  •  Java 21 Sandbox");
        fileLbl.setFont(Theme.FONT_CODE_SMALL);
        fileLbl.setForeground(Theme.TEXT_MUTED);

        JPanel btns = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        btns.setOpaque(false);
        RoundedButton resetBtn = new RoundedButton("Reset", Theme.SURFACE_ALT, Theme.SURFACE_HOVER, Theme.TEXT);
        resetBtn.addActionListener(e -> {
            if (currentLesson != null) codeEditor.setCode(currentLesson.getStarterCode());
        });
        runBtn.addActionListener(e -> executeCode());
        nextBtn.addActionListener(e -> openNextMission());
        btns.add(resetBtn);
        btns.add(runBtn);
        btns.add(nextBtn);

        editorBar.add(fileLbl, BorderLayout.WEST);
        editorBar.add(btns, BorderLayout.EAST);

        consoleArea.setEditable(false);
        consoleArea.setFont(Theme.FONT_CODE_SMALL);
        consoleArea.setBackground(Theme.CODE_BG);
        consoleArea.setForeground(Theme.SUCCESS);
        consoleArea.setBorder(new EmptyBorder(10, 12, 10, 12));
        JScrollPane consoleScroll = new JScrollPane(consoleArea);
        consoleScroll.setBorder(BorderFactory.createLineBorder(Theme.BORDER, 1, true));
        consoleScroll.setPreferredSize(new Dimension(0, 155));

        JPanel consoleWrap = new JPanel(new BorderLayout(0, 6));
        consoleWrap.setOpaque(false);
        JLabel cLbl = new JLabel("Output Console");
        cLbl.setFont(Theme.FONT_BODY_BOLD);
        cLbl.setForeground(Theme.TEXT_MUTED);
        consoleWrap.add(cLbl, BorderLayout.NORTH);
        consoleWrap.add(consoleScroll, BorderLayout.CENTER);

        JSplitPane rightSplit = new JSplitPane(JSplitPane.VERTICAL_SPLIT, codeEditor, consoleWrap);
        rightSplit.setResizeWeight(0.66);
        rightSplit.setBorder(null);
        rightSplit.setOpaque(false);

        editorCard.add(editorBar, BorderLayout.NORTH);
        editorCard.add(rightSplit, BorderLayout.CENTER);

        JSplitPane mainSplit = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, leftScroll, editorCard);
        mainSplit.setDividerLocation(420);
        mainSplit.setBorder(null);
        mainSplit.setOpaque(false);
        add(mainSplit, BorderLayout.CENTER);
    }

    public void loadMission(MissionLesson lesson) {
        this.currentLesson = lesson;
        this.currentWorld = gameController.getWorldRepository().findWorldById(lesson.getWorldId()).orElse(null);
        gameController.setActiveMission(lesson);

        missionTitle.setText(lesson.getOrder() + ". " + lesson.getTitle());
        String wName = currentWorld != null ? currentWorld.getName() : "";
        missionMeta.setText(wName + "  •  Reward: +" + lesson.getXpReward() + " XP");
        explanationArea.setText(lesson.getExplanation());
        promptArea.setText(lesson.getMissionPrompt());
        hintArea.setText("Hint: " + lesson.getHint());
        hintArea.setVisible(false);
        codeEditor.setCode(lesson.getStarterCode());
        consoleArea.setForeground(Theme.TEXT_MUTED);
        consoleArea.setText("Tekan \"Run & Check\" untuk mengompilasi dan menjalankan kode Java-mu secara nyata.");
        updateStatusBadge();
    }

    private void updateStatusBadge() {
        if (currentLesson == null) return;
        boolean done = gameController.getProfile().isMissionCompleted(currentLesson.getId());
        statusBadge.setText(done ? "✓ Completed" : "In Progress");
        statusBadge.setForeground(done ? Theme.SUCCESS : Theme.WARNING);
    }

    private void executeCode() {
        if (currentLesson == null) return;
        String code = codeEditor.getCode();
        runBtn.setEnabled(false);
        runBtn.setText("Compiling...");
        consoleArea.setForeground(Theme.ACCENT);
        consoleArea.setText("Mengompilasi dan menjalankan kode Java 21 di sandbox terisolasi...");

        new SwingWorker<SafeJavaRunnerService.ExecutionResult, Void>() {
            @Override
            protected SafeJavaRunnerService.ExecutionResult doInBackground() {
                return gameController.runCode(code);
            }

            @Override
            protected void done() {
                runBtn.setEnabled(true);
                runBtn.setText("Run & Check");
                try {
                    SafeJavaRunnerService.ExecutionResult res = get();
                    String output = res.combinedOutput();
                    if (!res.compiled() || !res.succeeded()) {
                        consoleArea.setForeground(Theme.DANGER);
                        consoleArea.setText("[ERROR • " + res.durationMs() + " ms]\n"
                                + (output.isEmpty() ? "Program gagal dijalankan." : output));
                    } else {
                        boolean passed = gameController.tryCompleteMission(currentLesson, res);
                        if (passed) {
                            consoleArea.setForeground(Theme.SUCCESS);
                            consoleArea.setText("[SUCCESS • " + res.durationMs() + " ms]\n" + output
                                    + "\n\n★ Misi selesai! Output sesuai target.");
                            updateStatusBadge();
                        } else {
                            consoleArea.setForeground(Theme.WARNING);
                            consoleArea.setText("[RUNNING OK • " + res.durationMs() + " ms]\n" + output
                                    + "\n\n⚠ Output belum sesuai target misi. Target harus mengandung: \""
                                    + currentLesson.getExpectedOutputContains() + "\"");
                        }
                    }
                } catch (Exception ex) {
                    consoleArea.setForeground(Theme.DANGER);
                    consoleArea.setText("Terjadi kesalahan runner: " + ex.getMessage());
                }
            }
        }.execute();
    }

    private void openNextMission() {
        if (currentWorld == null || currentLesson == null) return;
        List<MissionLesson> list = currentWorld.getLessons();
        int idx = list.indexOf(currentLesson);
        if (idx >= 0 && idx + 1 < list.size()) {
            loadMission(list.get(idx + 1));
        } else {
            onBackToWorld.accept(currentWorld);
        }
    }
}
