package com.javalogic.views;

import com.javalogic.config.Theme;
import com.javalogic.controllers.GameController;
import com.javalogic.models.Badge;
import com.javalogic.models.DailyQuest;
import com.javalogic.models.MissionLesson;
import com.javalogic.models.PlayerProfile;
import com.javalogic.models.World;
import com.javalogic.utils.AssetLoader;
import com.javalogic.views.components.CardPanel;
import com.javalogic.views.components.ProgressBarPanel;
import com.javalogic.views.components.RoundedButton;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.Timer;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.util.List;
import java.util.function.Consumer;

/**
 * Dashboard utama JavaLogic Studio — Adventure Hub.
 */
public class DashboardView extends JPanel {
    private final GameController gameController;
    private final Consumer<String> onNavigate;
    private final Consumer<World> onOpenWorld;
    private final Consumer<MissionLesson> onOpenMission;

    private JLabel statXp;
    private JLabel statMissions;
    private JLabel statBadges;
    private JLabel statRuns;
    private ProgressBarPanel overallBar;
    private JLabel continueDesc;
    private JPanel questsPreview;
    private JPanel badgesPreview;
    private JPanel worldStrip;
    private float shimmerTick;

    public DashboardView(GameController gameController,
                         Consumer<String> onNavigate,
                         Consumer<World> onOpenWorld,
                         Consumer<MissionLesson> onOpenMission) {
        this.gameController = gameController;
        this.onNavigate = onNavigate;
        this.onOpenWorld = onOpenWorld;
        this.onOpenMission = onOpenMission;

        setBackground(Theme.BACKGROUND);
        setLayout(new BorderLayout());

        JPanel content = new JPanel();
        content.setOpaque(false);
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBorder(new EmptyBorder(20, 26, 28, 26));

        content.add(buildHeroBanner());
        content.add(Box.createVerticalStrut(16));
        content.add(buildStatsRow());
        content.add(Box.createVerticalStrut(18));

        JLabel worldTitle = sectionLabel("Interactive World Map");
        content.add(worldTitle);
        content.add(Box.createVerticalStrut(8));
        worldStrip = new JPanel(new GridLayout(1, 5, 12, 0));
        worldStrip.setOpaque(false);
        worldStrip.setAlignmentX(LEFT_ALIGNMENT);
        content.add(worldStrip);
        content.add(Box.createVerticalStrut(18));

        JPanel bottomGrid = new JPanel(new GridLayout(1, 2, 16, 0));
        bottomGrid.setOpaque(false);
        bottomGrid.setAlignmentX(LEFT_ALIGNMENT);
        bottomGrid.add(buildQuestsCard());
        bottomGrid.add(buildBadgesCard());
        content.add(bottomGrid);

        JScrollPane scroll = new JScrollPane(content);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(Theme.BACKGROUND);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        add(scroll, BorderLayout.CENTER);

        // Ambient floating fireflies animation on hero banner
        Timer t = new Timer(50, e -> {
            shimmerTick += 0.08f;
            repaint();
        });
        t.start();

        gameController.addStateListener(this::refresh);
        refresh();
    }

    private JPanel buildHeroBanner() {
        BufferedImage bg = AssetLoader.loadImage("/assets/world_village.jpg");
        JPanel hero = new JPanel(new BorderLayout(20, 0)) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setClip(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 18, 18));
                AssetLoader.drawCover(g2, bg, 0, 0, getWidth(), getHeight());
                g2.setPaint(new GradientPaint(0, 0, new Color(10, 16, 32, 225),
                        getWidth(), 0, new Color(10, 16, 32, 95)));
                g2.fillRect(0, 0, getWidth(), getHeight());

                // Ambient glowing firefly sparkles
                for (int i = 0; i < 8; i++) {
                    double px = (getWidth() * (0.12 + i * 0.11)) + Math.sin(shimmerTick + i) * 14;
                    double py = (getHeight() * (0.25 + (i % 3) * 0.25)) + Math.cos(shimmerTick * 1.2 + i) * 8;
                    int alpha = 120 + (int) (Math.sin(shimmerTick * 2 + i) * 80);
                    g2.setColor(new Color(245, 196, 81, Math.max(40, Math.min(220, alpha))));
                    g2.fillOval((int) px, (int) py, 5, 5);
                }

                g2.setClip(null);
                g2.setColor(Theme.GOLD_DARK);
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 18, 18);
                g2.dispose();
            }
        };
        hero.setOpaque(false);
        hero.setBorder(new EmptyBorder(26, 30, 26, 30));
        hero.setPreferredSize(new Dimension(0, 240));
        hero.setMinimumSize(new Dimension(0, 240));
        hero.setMaximumSize(new Dimension(Integer.MAX_VALUE, 240));
        hero.setAlignmentX(LEFT_ALIGNMENT);

        JPanel left = new JPanel();
        left.setOpaque(false);
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));

        JLabel eyebrow = new JLabel("COZY 16-BIT JAVA ADVENTURE");
        eyebrow.setFont(Theme.FONT_BADGE);
        eyebrow.setForeground(Theme.GOLD);
        eyebrow.setAlignmentX(LEFT_ALIGNMENT);

        JLabel heading = new JLabel("Welcome back, Explorer!");
        heading.setFont(Theme.FONT_HERO);
        heading.setForeground(Color.WHITE);
        heading.setAlignmentX(LEFT_ALIGNMENT);

        continueDesc = new JLabel("Lanjutkan petualanganmu di Java Village.");
        continueDesc.setFont(Theme.FONT_BODY);
        continueDesc.setForeground(new Color(226, 232, 240));
        continueDesc.setAlignmentX(LEFT_ALIGNMENT);

        overallBar = new ProgressBarPanel();
        overallBar.setFillColor(Theme.SUCCESS);
        overallBar.setPreferredSize(new Dimension(380, 14));
        overallBar.setMaximumSize(new Dimension(380, 14));
        overallBar.setAlignmentX(LEFT_ALIGNMENT);

        JPanel actions = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 0, 0));
        actions.setOpaque(false);
        actions.setAlignmentX(LEFT_ALIGNMENT);
        RoundedButton continueBtn = new RoundedButton("Continue Learning", Theme.GOLD, Theme.WARNING, new Color(18, 20, 28));
        continueBtn.setPreferredSize(new Dimension(185, 42));
        continueBtn.addActionListener(e -> onOpenMission.accept(gameController.getContinueMission()));
        RoundedButton mapBtn = new RoundedButton("Open World Map", Theme.SURFACE_ALT, Theme.SURFACE_HOVER, Theme.TEXT);
        mapBtn.setPreferredSize(new Dimension(175, 42));
        mapBtn.addActionListener(e -> onNavigate.accept("worldmap"));
        actions.add(continueBtn);
        actions.add(Box.createHorizontalStrut(12));
        actions.add(mapBtn);

        left.add(eyebrow);
        left.add(Box.createVerticalStrut(6));
        left.add(heading);
        left.add(Box.createVerticalStrut(8));
        left.add(continueDesc);
        left.add(Box.createVerticalStrut(14));
        left.add(overallBar);
        left.add(Box.createVerticalStrut(18));
        left.add(actions);

        hero.add(left, BorderLayout.CENTER);
        return hero;
    }

    private JPanel buildStatsRow() {
        JPanel row = new JPanel(new GridLayout(1, 4, 14, 0));
        row.setOpaque(false);
        row.setAlignmentX(LEFT_ALIGNMENT);

        statXp = new JLabel("0 XP");
        statMissions = new JLabel("0 / 20");
        statBadges = new JLabel("0 / 8");
        statRuns = new JLabel("0");

        row.add(statCard("Total Experience", statXp, Theme.GOLD));
        row.add(statCard("Missions Cleared", statMissions, Theme.SUCCESS));
        row.add(statCard("Achievement Badges", statBadges, Theme.ACCENT));
        row.add(statCard("Code Executions", statRuns, Theme.PURPLE));
        return row;
    }

    private CardPanel statCard(String label, JLabel value, Color color) {
        CardPanel c = new CardPanel(new BorderLayout(0, 6));
        JLabel l = new JLabel(label);
        l.setFont(Theme.FONT_SMALL);
        l.setForeground(Theme.TEXT_MUTED);
        value.setFont(Theme.FONT_TITLE);
        value.setForeground(color);
        c.add(l, BorderLayout.NORTH);
        c.add(value, BorderLayout.CENTER);
        return c;
    }

    private CardPanel buildQuestsCard() {
        CardPanel card = new CardPanel(new BorderLayout(0, 10));
        JPanel head = new JPanel(new BorderLayout());
        head.setOpaque(false);
        head.add(sectionLabel("Daily Coding Quests"), BorderLayout.WEST);
        RoundedButton viewAll = new RoundedButton("Lihat Semua", Theme.SURFACE_ALT, Theme.SURFACE_HOVER, Theme.TEXT);
        viewAll.addActionListener(e -> onNavigate.accept("quests"));
        head.add(viewAll, BorderLayout.EAST);

        questsPreview = new JPanel();
        questsPreview.setOpaque(false);
        questsPreview.setLayout(new BoxLayout(questsPreview, BoxLayout.Y_AXIS));

        card.add(head, BorderLayout.NORTH);
        card.add(questsPreview, BorderLayout.CENTER);
        return card;
    }

    private CardPanel buildBadgesCard() {
        CardPanel card = new CardPanel(new BorderLayout(0, 10));
        JPanel head = new JPanel(new BorderLayout());
        head.setOpaque(false);
        head.add(sectionLabel("Achievement Badges"), BorderLayout.WEST);
        RoundedButton viewAll = new RoundedButton("Koleksi", Theme.SURFACE_ALT, Theme.SURFACE_HOVER, Theme.TEXT);
        viewAll.addActionListener(e -> onNavigate.accept("badges"));
        head.add(viewAll, BorderLayout.EAST);

        badgesPreview = new JPanel(new GridLayout(2, 4, 8, 8));
        badgesPreview.setOpaque(false);

        card.add(head, BorderLayout.NORTH);
        card.add(badgesPreview, BorderLayout.CENTER);
        return card;
    }

    private JLabel sectionLabel(String text) {
        JLabel l = new JLabel(text);
        l.setFont(Theme.FONT_SUBTITLE);
        l.setForeground(Theme.TEXT);
        l.setAlignmentX(LEFT_ALIGNMENT);
        return l;
    }

    public final void refresh() {
        PlayerProfile p = gameController.getProfile();
        int totalM = gameController.getWorldRepository().getTotalMissions();
        statXp.setText(p.getXp() + " XP");
        statMissions.setText(p.getCompletedMissionIds().size() + " / " + totalM);
        statBadges.setText(p.getUnlockedBadgeIds().size() + " / " + gameController.getQuestService().getBadges().size());
        statRuns.setText(String.valueOf(p.getTotalCodeRuns()));
        overallBar.setPercentage(gameController.getOverallCompletionPercent());

        MissionLesson next = gameController.getContinueMission();
        World nextWorld = gameController.getWorldRepository().findWorldById(next.getWorldId()).orElse(null);
        continueDesc.setText("Berikutnya: " + next.getTitle()
                + (nextWorld != null ? " • " + nextWorld.getName() : "")
                + " (+" + next.getXpReward() + " XP)");

        // Refresh 5 worlds mini strip
        worldStrip.removeAll();
        for (World w : gameController.getWorldRepository().getAllWorlds()) {
            boolean unlocked = gameController.isWorldUnlocked(w);
            int done = gameController.countCompletedInWorld(w);
            int total = w.getLessons().size();
            worldStrip.add(createMiniWorldCard(w, unlocked, done, total));
        }
        worldStrip.revalidate();
        worldStrip.repaint();

        // Refresh quests preview
        questsPreview.removeAll();
        List<DailyQuest> quests = gameController.getQuestService().getDailyQuests();
        for (DailyQuest q : quests) {
            int cur = gameController.getQuestService().getQuestProgress(p, q);
            JPanel row = new JPanel(new BorderLayout(8, 3));
            row.setOpaque(false);
            row.setBorder(new EmptyBorder(4, 0, 6, 0));
            JLabel qt = new JLabel(q.getTitle() + "  (" + cur + "/" + q.getTargetCount() + ")");
            qt.setFont(Theme.FONT_BODY_BOLD);
            qt.setForeground(p.isQuestClaimed(q.getId()) ? Theme.SUCCESS : Theme.TEXT);
            JLabel qr = new JLabel(p.isQuestClaimed(q.getId()) ? "Claimed" : "+" + q.getXpReward() + " XP");
            qr.setFont(Theme.FONT_BADGE);
            qr.setForeground(Theme.GOLD);
            ProgressBarPanel bar = new ProgressBarPanel();
            bar.setFillColor(p.isQuestClaimed(q.getId()) ? Theme.SUCCESS : Theme.ACCENT);
            bar.setPercentage((int) Math.round((cur * 100.0) / q.getTargetCount()));
            row.add(qt, BorderLayout.WEST);
            row.add(qr, BorderLayout.EAST);
            row.add(bar, BorderLayout.SOUTH);
            questsPreview.add(row);
        }
        questsPreview.revalidate();
        questsPreview.repaint();

        // Refresh badges preview
        badgesPreview.removeAll();
        for (Badge b : gameController.getQuestService().getBadges()) {
            boolean unlocked = p.isBadgeUnlocked(b.getId());
            JPanel chip = new JPanel(new BorderLayout());
            chip.setBackground(unlocked ? Theme.SURFACE_ALT : new Color(18, 24, 42));
            chip.setBorder(javax.swing.BorderFactory.createLineBorder(
                    unlocked ? b.getAccentColor() : Theme.BORDER, unlocked ? 2 : 1, true));
            JLabel sym = new JLabel(unlocked ? b.getSymbol() : "?", JLabel.CENTER);
            sym.setFont(Theme.FONT_TITLE);
            sym.setForeground(unlocked ? b.getAccentColor() : Theme.TEXT_DIM);
            JLabel name = new JLabel(b.getTitle(), JLabel.CENTER);
            name.setFont(new java.awt.Font(Theme.FONT_BADGE.getName(), java.awt.Font.PLAIN, 10));
            name.setForeground(unlocked ? Theme.TEXT : Theme.TEXT_DIM);
            chip.setToolTipText(b.getDescription() + " (" + b.getUnlockHint() + ")");
            chip.add(sym, BorderLayout.CENTER);
            chip.add(name, BorderLayout.SOUTH);
            chip.setPreferredSize(new Dimension(60, 62));
            badgesPreview.add(chip);
        }
        badgesPreview.revalidate();
        badgesPreview.repaint();
    }

    private JPanel createMiniWorldCard(World w, boolean unlocked, int done, int total) {
        BufferedImage img = AssetLoader.loadImage(w.getAssetPath());
        JPanel card = new JPanel(new BorderLayout()) {
            private boolean hovered;
            {
                addMouseListener(new MouseAdapter() {
                    @Override public void mouseEntered(MouseEvent e) { hovered = true; repaint(); }
                    @Override public void mouseExited(MouseEvent e) { hovered = false; repaint(); }
                    @Override public void mouseClicked(MouseEvent e) {
                        if (unlocked) onOpenWorld.accept(w);
                        else onNavigate.accept("worldmap");
                    }
                });
            }
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setClip(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 12, 12));
                AssetLoader.drawCover(g2, img, 0, 0, getWidth(), getHeight());
                g2.setColor(unlocked ? new Color(10, 14, 26, hovered ? 70 : 120) : new Color(8, 12, 22, 195));
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.setClip(null);
                g2.setColor(hovered && unlocked ? w.getThemeColor() : Theme.BORDER);
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 12, 12);
                g2.dispose();
            }
        };
        card.setOpaque(false);
        card.setPreferredSize(new Dimension(140, 124));
        card.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        card.setBorder(new EmptyBorder(10, 10, 10, 10));

        JLabel status = new JLabel(unlocked ? (done + "/" + total + " done") : "Locked • " + w.getRequiredXp() + " XP");
        status.setFont(Theme.FONT_BADGE);
        status.setForeground(unlocked ? w.getThemeColor() : Theme.TEXT_MUTED);

        JLabel name = new JLabel(w.getName());
        name.setFont(Theme.FONT_BODY_BOLD);
        name.setForeground(unlocked ? Color.WHITE : Theme.TEXT_MUTED);

        card.add(status, BorderLayout.NORTH);
        card.add(name, BorderLayout.SOUTH);
        return card;
    }
}
