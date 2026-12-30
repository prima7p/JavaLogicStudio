package com.javalogic.views;

import com.javalogic.config.AppConfig;
import com.javalogic.config.Theme;
import com.javalogic.controllers.AppController;
import com.javalogic.controllers.ProgressController;
import com.javalogic.models.LessonCategory;
import com.javalogic.utils.UIHelper;
import com.javalogic.views.components.CardPanel;
import com.javalogic.views.components.ProgressBarPanel;
import com.javalogic.views.components.RoundedButton;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;
import java.util.EnumMap;
import java.util.Map;
import java.util.function.Consumer;

/**
 * Dashboard utama JavaLogic Studio dengan statistik progres belajar
 * dan kartu akses cepat ke setiap modul pembelajaran.
 */
public class DashboardPanel extends JPanel {
    private final ProgressController progressController;
    private final Consumer<String> onNavigate;

    private JLabel overallValueLbl;
    private JLabel completedValueLbl;
    private JLabel bestQuizValueLbl;
    private JLabel examplesRunValueLbl;
    private ProgressBarPanel overallBar;
    private final Map<LessonCategory, JLabel> catStats = new EnumMap<>(LessonCategory.class);
    private final Map<LessonCategory, ProgressBarPanel> catBars = new EnumMap<>(LessonCategory.class);

    public DashboardPanel(AppController controller, Consumer<String> onNavigate) {
        this.progressController = controller.getProgressController();
        this.onNavigate = onNavigate;

        setBackground(Theme.BACKGROUND);
        setLayout(new BorderLayout());

        JPanel content = new JPanel();
        content.setOpaque(false);
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBorder(new EmptyBorder(24, 28, 28, 28));

        JPanel header = UIHelper.createPageHeader(
                "Selamat datang di " + AppConfig.APP_NAME,
                "Kuasai logika pemrograman, algoritma, struktur data, dan OOP dengan contoh Java 21 interaktif."
        );
        header.setAlignmentX(LEFT_ALIGNMENT);
        content.add(header);

        content.add(buildStatsRow());
        content.add(Box.createVerticalStrut(18));
        content.add(buildOverallProgressCard());
        content.add(Box.createVerticalStrut(20));

        JLabel modulesTitle = new JLabel("Modul Pembelajaran");
        modulesTitle.setFont(Theme.FONT_SUBTITLE);
        modulesTitle.setForeground(Theme.TEXT);
        modulesTitle.setAlignmentX(LEFT_ALIGNMENT);
        content.add(modulesTitle);
        content.add(Box.createVerticalStrut(10));

        content.add(buildModulesGrid());
        content.add(Box.createVerticalStrut(20));

        JLabel quickTitle = new JLabel("Akses Cepat Praktikum");
        quickTitle.setFont(Theme.FONT_SUBTITLE);
        quickTitle.setForeground(Theme.TEXT);
        quickTitle.setAlignmentX(LEFT_ALIGNMENT);
        content.add(quickTitle);
        content.add(Box.createVerticalStrut(10));

        content.add(buildQuickActionsRow());

        JScrollPane scroll = new JScrollPane(content);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(Theme.BACKGROUND);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        add(scroll, BorderLayout.CENTER);

        progressController.addChangeListener(this::refreshStats);
        refreshStats();
    }

    private JPanel buildStatsRow() {
        JPanel grid = new JPanel(new GridLayout(1, 4, 14, 0));
        grid.setOpaque(false);
        grid.setAlignmentX(LEFT_ALIGNMENT);

        overallValueLbl = new JLabel("0%");
        completedValueLbl = new JLabel("0 / 0");
        bestQuizValueLbl = new JLabel("0%");
        examplesRunValueLbl = new JLabel("0");

        grid.add(createStatCard("Progres Keseluruhan", overallValueLbl, Theme.PRIMARY));
        grid.add(createStatCard("Materi Selesai", completedValueLbl, Theme.SUCCESS));
        grid.add(createStatCard("Skor Kuis Terbaik", bestQuizValueLbl, Theme.ACCENT.darker()));
        grid.add(createStatCard("Program Dijalankan", examplesRunValueLbl, Theme.WARNING));
        return grid;
    }

    private CardPanel createStatCard(String label, JLabel valueLabel, Color accent) {
        CardPanel card = new CardPanel(new BorderLayout(0, 8));
        JLabel title = new JLabel(label);
        title.setFont(Theme.FONT_SMALL);
        title.setForeground(Theme.TEXT_MUTED);

        valueLabel.setFont(Theme.FONT_TITLE);
        valueLabel.setForeground(accent);

        card.add(title, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);
        return card;
    }

    private CardPanel buildOverallProgressCard() {
        CardPanel card = new CardPanel(new BorderLayout(0, 10));
        card.setAlignmentX(LEFT_ALIGNMENT);

        JLabel title = new JLabel("Progres Belajar Keseluruhan");
        title.setFont(Theme.FONT_SECTION);
        title.setForeground(Theme.TEXT);

        overallBar = new ProgressBarPanel();
        overallBar.setFillColor(Theme.PRIMARY);

        JLabel tip = new JLabel("Tips: Buka tiap materi lalu klik \"Tandai Selesai\" untuk meningkatkan progres belajar Anda.");
        tip.setFont(Theme.FONT_SMALL);
        tip.setForeground(Theme.TEXT_MUTED);

        card.add(title, BorderLayout.NORTH);
        card.add(overallBar, BorderLayout.CENTER);
        card.add(tip, BorderLayout.SOUTH);
        return card;
    }

    private JPanel buildModulesGrid() {
        JPanel grid = new JPanel(new GridLayout(2, 2, 14, 14));
        grid.setOpaque(false);
        grid.setAlignmentX(LEFT_ALIGNMENT);

        grid.add(createModuleCard(
                LessonCategory.BASIC_JAVA,
                "Variabel, tipe data, operator, I/O, String, Array, Method, dan percabangan.",
                "basic", Theme.PRIMARY));
        grid.add(createModuleCard(
                LessonCategory.LOGIC,
                "If-Else, Switch expression, For/While/Do-While, Nested Loop, dan logika boolean.",
                "logic", new Color(14, 165, 233)));
        grid.add(createModuleCard(
                LessonCategory.OOP,
                "Class & Object, Constructor, Encapsulation, Inheritance, Polymorphism, Abstraction, Interface.",
                "oop", Theme.SUCCESS));
        grid.add(createModuleCard(
                LessonCategory.ALGORITHMS,
                "Linear & Binary Search, Bubble & Selection Sort, Stack, Queue, dan Linked List.",
                "algo-lessons", Theme.WARNING));

        return grid;
    }

    private CardPanel createModuleCard(LessonCategory cat, String desc, String route, Color color) {
        CardPanel card = new CardPanel(new BorderLayout(0, 10));

        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);
        JLabel title = new JLabel(cat.getDisplayName());
        title.setFont(Theme.FONT_SUBTITLE);
        title.setForeground(Theme.TEXT);

        JLabel count = new JLabel("0 / 0");
        count.setFont(Theme.FONT_BODY_BOLD);
        count.setForeground(color);
        catStats.put(cat, count);

        top.add(title, BorderLayout.WEST);
        top.add(count, BorderLayout.EAST);

        JLabel descLbl = new JLabel("<html>" + desc + "</html>");
        descLbl.setFont(Theme.FONT_BODY);
        descLbl.setForeground(Theme.TEXT_MUTED);

        JPanel bottom = new JPanel(new BorderLayout(12, 0));
        bottom.setOpaque(false);

        ProgressBarPanel bar = new ProgressBarPanel();
        bar.setFillColor(color);
        catBars.put(cat, bar);

        RoundedButton openBtn = new RoundedButton("Buka Modul", color, color.darker(), Color.WHITE);
        openBtn.addActionListener(e -> onNavigate.accept(route));

        bottom.add(bar, BorderLayout.CENTER);
        bottom.add(openBtn, BorderLayout.EAST);

        card.add(top, BorderLayout.NORTH);
        card.add(descLbl, BorderLayout.CENTER);
        card.add(bottom, BorderLayout.SOUTH);
        return card;
    }

    private JPanel buildQuickActionsRow() {
        JPanel row = new JPanel(new GridLayout(1, 3, 14, 0));
        row.setOpaque(false);
        row.setAlignmentX(LEFT_ALIGNMENT);

        row.add(createQuickCard(
                "Algorithm Lab",
                "Jalankan Linear/Binary Search, Bubble/Selection Sort, Stack, Queue & Linked List.",
                "Buka Lab", "algo-lab"));
        row.add(createQuickCard(
                "8 Contoh Program Java",
                "Kalkulator, Ganjil/Genap, Nilai, Luas, Login, CRUD Mahasiswa, Kasir, Perpustakaan.",
                "Lihat Contoh", "examples"));
        row.add(createQuickCard(
                "Practice & Quiz",
                "Uji pemahaman dengan soal Easy, Medium, Hard lengkap dengan penilaian otomatis.",
                "Mulai Kuis", "quiz"));

        return row;
    }

    private CardPanel createQuickCard(String title, String desc, String btnText, String route) {
        CardPanel card = new CardPanel(new BorderLayout(0, 10));
        JLabel t = new JLabel(title);
        t.setFont(Theme.FONT_SECTION);
        t.setForeground(Theme.TEXT);

        JLabel d = new JLabel("<html>" + desc + "</html>");
        d.setFont(Theme.FONT_SMALL);
        d.setForeground(Theme.TEXT_MUTED);

        RoundedButton btn = new RoundedButton(btnText, Theme.SECONDARY, Theme.SECONDARY_LIGHT, Color.WHITE);
        btn.addActionListener(e -> onNavigate.accept(route));

        card.add(t, BorderLayout.NORTH);
        card.add(d, BorderLayout.CENTER);
        card.add(btn, BorderLayout.SOUTH);
        return card;
    }

    public final void refreshStats() {
        int overall = progressController.getOverallPercentage();
        overallValueLbl.setText(overall + "%");
        completedValueLbl.setText(progressController.getCompletedLessonsCount()
                + " / " + progressController.getTotalLessons());
        bestQuizValueLbl.setText(progressController.getProgress().getBestQuizScore() + "%");
        examplesRunValueLbl.setText(String.valueOf(progressController.getProgress().getTotalExamplesRun()));
        overallBar.setPercentage(overall);

        for (LessonCategory cat : LessonCategory.values()) {
            int done = progressController.getCompletedCountByCategory(cat);
            int total = progressController.getTotalCountByCategory(cat);
            int pct = total == 0 ? 0 : (int) Math.round((done * 100.0) / total);
            JLabel stat = catStats.get(cat);
            ProgressBarPanel bar = catBars.get(cat);
            if (stat != null) stat.setText(done + " / " + total);
            if (bar != null) bar.setPercentage(pct);
        }
    }
}
