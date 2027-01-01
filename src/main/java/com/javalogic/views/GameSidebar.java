package com.javalogic.views;

import com.javalogic.config.AppConfig;
import com.javalogic.config.Theme;
import com.javalogic.controllers.GameController;
import com.javalogic.models.PlayerProfile;
import com.javalogic.utils.AssetLoader;
import com.javalogic.views.components.ProgressBarPanel;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FontMetrics;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Path2D;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Consumer;

/**
 * Sidebar RPG visual dengan ikon vektor Java2D custom (zero tofu boxes!),
 * avatar pixel-art bercahaya, XP/Level HUD, badge counter, dan kartu progres mini.
 */
public class GameSidebar extends JPanel {
    private final GameController gameController;
    private final Map<String, NavButton> navButtons = new LinkedHashMap<>();
    private final Consumer<String> onNavigate;
    private String activeRoute = "dashboard";

    private JLabel levelLbl;
    private JLabel rankLbl;
    private JLabel xpLbl;
    private JLabel streakLbl;
    private ProgressBarPanel xpBar;
    private ProgressBarPanel worldMiniBar;
    private JLabel worldMiniLbl;

    public GameSidebar(GameController gameController, Consumer<String> onNavigate) {
        this.gameController = gameController;
        this.onNavigate = onNavigate;
        setBackground(Theme.SIDEBAR_BG);
        setPreferredSize(new Dimension(264, 0));
        setLayout(new BorderLayout());
        setBorder(new EmptyBorder(18, 14, 14, 14));

        JPanel top = new JPanel();
        top.setOpaque(false);
        top.setLayout(new BoxLayout(top, BoxLayout.Y_AXIS));
        top.add(buildBrandHeader());
        top.add(Box.createVerticalStrut(12));
        top.add(buildPlayerCard());
        top.add(Box.createVerticalStrut(16));

        add(top, BorderLayout.NORTH);
        add(buildNavMenu(), BorderLayout.CENTER);
        add(buildFooter(), BorderLayout.SOUTH);

        gameController.addStateListener(this::refreshProfile);
        refreshProfile();
        setActive("dashboard");
    }

    private JPanel buildBrandHeader() {
        JPanel p = new JPanel(new BorderLayout(10, 0));
        p.setOpaque(false);
        p.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel crest = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setPaint(new GradientPaint(0, 0, Theme.PRIMARY_HOVER, getWidth(), getHeight(), new Color(29, 78, 216)));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g2.setStroke(new BasicStroke(1.8f));
                g2.setColor(Theme.GOLD);
                g2.drawRoundRect(1, 1, getWidth() - 3, getHeight() - 3, 9, 9);
                g2.setFont(Theme.FONT_BODY_BOLD);
                g2.setColor(Theme.GOLD);
                g2.drawString("JL", 12, 23);
                g2.dispose();
            }
        };
        crest.setPreferredSize(new Dimension(38, 36));
        crest.setOpaque(false);

        JPanel titleBox = new JPanel();
        titleBox.setOpaque(false);
        titleBox.setLayout(new BoxLayout(titleBox, BoxLayout.Y_AXIS));
        JLabel name = new JLabel(AppConfig.APP_NAME);
        name.setFont(Theme.FONT_SUBTITLE);
        name.setForeground(Theme.TEXT);
        JLabel sub = new JLabel("Pixel-Art Adventure");
        sub.setFont(Theme.FONT_BADGE);
        sub.setForeground(Theme.GOLD);
        titleBox.add(name);
        titleBox.add(sub);

        p.add(crest, BorderLayout.WEST);
        p.add(titleBox, BorderLayout.CENTER);
        return p;
    }

    private JPanel buildPlayerCard() {
        JPanel card = new JPanel(new BorderLayout(10, 8)) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setPaint(new GradientPaint(0, 0, Theme.SURFACE_ALT, 0, getHeight(), Theme.SURFACE));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                g2.setColor(Theme.BORDER_LIGHT);
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 12, 12);
                g2.dispose();
            }
        };
        card.setOpaque(false);
        card.setBorder(new EmptyBorder(10, 10, 10, 10));
        card.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 112));

        BufferedImage avatar = AssetLoader.loadImage("/assets/player_avatar.jpg");
        JPanel avatarBox = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setClip(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 12, 12));
                AssetLoader.drawCover(g2, avatar, 0, 0, getWidth(), getHeight());
                g2.setClip(null);
                g2.setStroke(new BasicStroke(2f));
                g2.setColor(Theme.GOLD);
                g2.drawRoundRect(1, 1, getWidth() - 2, getHeight() - 2, 12, 12);
                g2.dispose();
            }
        };
        avatarBox.setPreferredSize(new Dimension(52, 52));
        avatarBox.setOpaque(false);

        JPanel info = new JPanel();
        info.setOpaque(false);
        info.setLayout(new BoxLayout(info, BoxLayout.Y_AXIS));
        levelLbl = new JLabel("Level 1");
        levelLbl.setFont(Theme.FONT_BODY_BOLD);
        levelLbl.setForeground(Theme.GOLD);
        rankLbl = new JLabel("Village Apprentice");
        rankLbl.setFont(Theme.FONT_BADGE);
        rankLbl.setForeground(Theme.TEXT);
        streakLbl = new JLabel("Streak: 1 hari");
        streakLbl.setFont(Theme.FONT_BADGE);
        streakLbl.setForeground(Theme.SUCCESS);
        info.add(levelLbl);
        info.add(rankLbl);
        info.add(Box.createVerticalStrut(2));
        info.add(streakLbl);

        JPanel xpBox = new JPanel(new BorderLayout(0, 4));
        xpBox.setOpaque(false);
        xpBar = new ProgressBarPanel();
        xpBar.setFillColor(Theme.GOLD);
        xpLbl = new JLabel("0 / 120 XP");
        xpLbl.setFont(Theme.FONT_BADGE);
        xpLbl.setForeground(Theme.TEXT_MUTED);
        xpBox.add(xpBar, BorderLayout.CENTER);
        xpBox.add(xpLbl, BorderLayout.SOUTH);

        card.add(avatarBox, BorderLayout.WEST);
        card.add(info, BorderLayout.CENTER);
        card.add(xpBox, BorderLayout.SOUTH);
        return card;
    }

    private JPanel buildNavMenu() {
        JPanel menu = new JPanel();
        menu.setOpaque(false);
        menu.setLayout(new BoxLayout(menu, BoxLayout.Y_AXIS));

        addSection(menu, "ADVENTURE");
        addNav(menu, "dashboard", "Dashboard", "home", null);
        addNav(menu, "worldmap", "World Map", "map", "5");
        addNav(menu, "quests", "Daily Quests", "quest", "3");
        addNav(menu, "badges", "Badges", "badge", null);

        menu.add(Box.createVerticalStrut(12));
        addSection(menu, "SANDBOX & PRACTICE");
        addNav(menu, "algo-lab", "Algorithm Lab", "gear", null);
        addNav(menu, "examples", "Code Examples", "code", "8");
        addNav(menu, "quiz", "Practice Quiz", "quiz", "IDE");
        return menu;
    }

    private void addSection(JPanel parent, String title) {
        JLabel lbl = new JLabel(title);
        lbl.setFont(Theme.FONT_BADGE);
        lbl.setForeground(Theme.TEXT_DIM);
        lbl.setBorder(new EmptyBorder(6, 10, 5, 0));
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        parent.add(lbl);
    }

    private void addNav(JPanel parent, String route, String label, String iconType, String pill) {
        NavButton btn = new NavButton(label, iconType, pill);
        btn.addActionListener(e -> {
            setActive(route);
            onNavigate.accept(route);
        });
        navButtons.put(route, btn);
        parent.add(btn);
        parent.add(Box.createVerticalStrut(4));
    }

    public void setActive(String route) {
        this.activeRoute = route;
        navButtons.forEach((k, b) -> b.setSelectedRoute(k.equals(activeRoute)));
    }

    public final void refreshProfile() {
        PlayerProfile p = gameController.getProfile();
        levelLbl.setText("Level " + p.getLevel());
        rankLbl.setText(p.getRankTitle());
        streakLbl.setText("Streak: " + p.getStreakDays() + " hari");
        int inLevel = p.getXpIntoCurrentLevel();
        int maxLevel = p.getXpForNextLevel();
        xpLbl.setText(inLevel + " / " + maxLevel + " XP (Total: " + p.getXp() + ")");
        xpBar.setPercentage((int) Math.round((inLevel * 100.0) / maxLevel));

        int total = gameController.getWorldRepository().getTotalMissions();
        int done = p.getCompletedMissionIds().size();
        int pct = gameController.getOverallCompletionPercent();
        if (worldMiniLbl != null && worldMiniBar != null) {
            worldMiniLbl.setText("Adventure: " + done + " / " + total + " missions (" + pct + "%)");
            worldMiniBar.setPercentage(pct);
        }
        NavButton badgeBtn = navButtons.get("badges");
        if (badgeBtn != null) {
            badgeBtn.setPillText(p.getUnlockedBadgeIds().size() + "/"
                    + gameController.getQuestService().getBadges().size());
        }
    }

    private JPanel buildFooter() {
        JPanel wrap = new JPanel();
        wrap.setOpaque(false);
        wrap.setLayout(new BoxLayout(wrap, BoxLayout.Y_AXIS));

        // Cozy mini progress card to balance sidebar bottom space
        JPanel mini = new JPanel(new BorderLayout(0, 6)) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Theme.SURFACE);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                g2.setColor(Theme.BORDER);
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 12, 12);
                g2.dispose();
            }
        };
        mini.setOpaque(false);
        mini.setBorder(new EmptyBorder(10, 12, 10, 12));
        mini.setAlignmentX(Component.LEFT_ALIGNMENT);

        worldMiniLbl = new JLabel("Adventure: 0 / 20 missions (0%)");
        worldMiniLbl.setFont(Theme.FONT_BADGE);
        worldMiniLbl.setForeground(Theme.TEXT);
        worldMiniBar = new ProgressBarPanel();
        worldMiniBar.setFillColor(Theme.SUCCESS);
        mini.add(worldMiniLbl, BorderLayout.NORTH);
        mini.add(worldMiniBar, BorderLayout.SOUTH);

        JLabel ver = new JLabel("v" + AppConfig.APP_VERSION + " • Java 21 Sandbox");
        ver.setFont(Theme.FONT_BADGE);
        ver.setForeground(Theme.TEXT_DIM);
        ver.setBorder(new EmptyBorder(10, 4, 0, 0));
        ver.setAlignmentX(Component.LEFT_ALIGNMENT);

        wrap.add(mini);
        wrap.add(ver);
        return wrap;
    }

    /**
     * Tombol navigasi dengan ikon vektor Java2D tajam & pill counter opsional.
     */
    private static class NavButton extends JButton {
        private final String iconType;
        private String pillText;
        private boolean selected;
        private boolean hovered;

        NavButton(String text, String iconType, String pillText) {
            super(text);
            this.iconType = iconType;
            this.pillText = pillText;
            setFont(Theme.FONT_BODY_BOLD);
            setHorizontalAlignment(LEFT);
            setFocusPainted(false);
            setBorderPainted(false);
            setContentAreaFilled(false);
            setOpaque(false);
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            setBorder(new EmptyBorder(10, 42, 10, 12));
            setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
            setAlignmentX(Component.LEFT_ALIGNMENT);
            setForeground(Theme.TEXT_MUTED);

            addMouseListener(new java.awt.event.MouseAdapter() {
                @Override public void mouseEntered(java.awt.event.MouseEvent e) { hovered = true; repaint(); }
                @Override public void mouseExited(java.awt.event.MouseEvent e) { hovered = false; repaint(); }
            });
        }

        void setPillText(String pillText) {
            this.pillText = pillText;
            repaint();
        }

        void setSelectedRoute(boolean selected) {
            this.selected = selected;
            setForeground(selected ? Color.WHITE : Theme.TEXT_MUTED);
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int w = getWidth();
            int h = getHeight();

            if (selected) {
                g2.setPaint(new GradientPaint(0, 0, Theme.SURFACE_ALT, w, 0, Theme.SURFACE));
                g2.fillRoundRect(0, 0, w, h, 10, 10);
                g2.setColor(Theme.BORDER_LIGHT);
                g2.drawRoundRect(0, 0, w - 1, h - 1, 10, 10);
                g2.setColor(Theme.GOLD);
                g2.fillRoundRect(0, 6, 4, h - 12, 4, 4);
            } else if (hovered) {
                g2.setColor(Theme.SURFACE);
                g2.fillRoundRect(0, 0, w, h, 10, 10);
            }

            // Custom crisp vector icon on the left
            Color iconColor = selected ? Theme.GOLD : hovered ? Theme.ACCENT : Theme.TEXT_MUTED;
            drawIcon(g2, iconType, 14, (h - 16) / 2, iconColor);

            // Optional right pill badge
            if (pillText != null && !pillText.isBlank()) {
                g2.setFont(Theme.FONT_BADGE);
                FontMetrics fm = g2.getFontMetrics();
                int pw = fm.stringWidth(pillText) + 12;
                int ph = 19;
                int px = w - pw - 10;
                int py = (h - ph) / 2;
                g2.setColor(selected ? Theme.GOLD : new Color(33, 46, 80));
                g2.fillRoundRect(px, py, pw, ph, 10, 10);
                g2.setColor(selected ? new Color(18, 20, 28) : Theme.ACCENT);
                g2.drawString(pillText, px + 6, py + 14);
            }

            g2.dispose();
            super.paintComponent(g);
        }

        private void drawIcon(Graphics2D g2, String type, int x, int y, Color c) {
            g2.setColor(c);
            g2.setStroke(new BasicStroke(1.8f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            switch (type) {
                case "home" -> {
                    Path2D roof = new Path2D.Float();
                    roof.moveTo(x + 8, y + 1);
                    roof.lineTo(x + 1, y + 8);
                    roof.lineTo(x + 15, y + 8);
                    roof.closePath();
                    g2.draw(roof);
                    g2.drawRect(x + 3, y + 8, 10, 7);
                }
                case "map" -> {
                    g2.drawOval(x + 1, y + 1, 14, 14);
                    Path2D diamond = new Path2D.Float();
                    diamond.moveTo(x + 11, y + 4);
                    diamond.lineTo(x + 9, y + 9);
                    diamond.lineTo(x + 5, y + 12);
                    diamond.lineTo(x + 7, y + 7);
                    diamond.closePath();
                    g2.fill(diamond);
                }
                case "quest" -> {
                    g2.drawRoundRect(x + 2, y + 1, 12, 14, 3, 3);
                    g2.drawLine(x + 5, y + 5, x + 11, y + 5);
                    g2.drawLine(x + 5, y + 8, x + 11, y + 8);
                    g2.drawLine(x + 5, y + 11, x + 9, y + 11);
                }
                case "badge" -> {
                    g2.drawOval(x + 3, y + 1, 10, 10);
                    g2.drawLine(x + 5, y + 10, x + 4, y + 15);
                    g2.drawLine(x + 11, y + 10, x + 12, y + 15);
                    g2.fillOval(x + 6, y + 4, 4, 4);
                }
                case "gear" -> {
                    g2.drawOval(x + 4, y + 4, 8, 8);
                    g2.drawLine(x + 8, y + 1, x + 8, y + 3);
                    g2.drawLine(x + 8, y + 13, x + 8, y + 15);
                    g2.drawLine(x + 1, y + 8, x + 3, y + 8);
                    g2.drawLine(x + 13, y + 8, x + 15, y + 8);
                    g2.drawLine(x + 3, y + 3, x + 4, y + 4);
                    g2.drawLine(x + 12, y + 12, x + 13, y + 13);
                    g2.drawLine(x + 13, y + 3, x + 12, y + 4);
                    g2.drawLine(x + 4, y + 12, x + 3, y + 13);
                }
                case "code" -> {
                    g2.drawLine(x + 5, y + 4, x + 1, y + 8);
                    g2.drawLine(x + 1, y + 8, x + 5, y + 12);
                    g2.drawLine(x + 11, y + 4, x + 15, y + 8);
                    g2.drawLine(x + 15, y + 8, x + 11, y + 12);
                    g2.drawLine(x + 9, y + 3, x + 7, y + 13);
                }
                case "quiz" -> {
                    g2.drawRoundRect(x + 1, y + 1, 14, 14, 4, 4);
                    g2.drawLine(x + 4, y + 8, x + 7, y + 11);
                    g2.drawLine(x + 7, y + 11, x + 12, y + 5);
                }
                default -> g2.fillOval(x + 5, y + 5, 6, 6);
            }
        }
    }
}
