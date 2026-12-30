package com.javalogic.views;

import com.javalogic.config.AppConfig;
import com.javalogic.config.Theme;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Consumer;

/**
 * Panel navigasi sidebar gelap (#1E293B) dengan indikator aktif warna aksen (#38BDF8).
 */
public class SidebarPanel extends JPanel {
    private final Map<String, NavButton> navButtons = new LinkedHashMap<>();
    private final Consumer<String> onNavigate;
    private String activeRoute = "dashboard";

    public SidebarPanel(Consumer<String> onNavigate) {
        this.onNavigate = onNavigate;
        setBackground(Theme.SECONDARY);
        setPreferredSize(new Dimension(245, 0));
        setLayout(new BorderLayout());
        setBorder(new EmptyBorder(20, 14, 16, 14));

        add(buildBrandHeader(), BorderLayout.NORTH);
        add(buildNavMenu(), BorderLayout.CENTER);
        add(buildFooter(), BorderLayout.SOUTH);

        setActive("dashboard");
    }

    private JPanel buildBrandHeader() {
        JPanel brand = new JPanel(new BorderLayout(10, 0));
        brand.setOpaque(false);
        brand.setBorder(new EmptyBorder(0, 6, 24, 6));

        JPanel badge = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Theme.PRIMARY);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g2.setColor(Theme.ACCENT);
                g2.setFont(Theme.FONT_BODY_BOLD);
                g2.drawString("JL", 11, 23);
                g2.dispose();
            }
        };
        badge.setPreferredSize(new Dimension(38, 36));
        badge.setOpaque(false);

        JPanel text = new JPanel();
        text.setOpaque(false);
        text.setLayout(new BoxLayout(text, BoxLayout.Y_AXIS));

        JLabel title = new JLabel(AppConfig.APP_NAME);
        title.setFont(Theme.FONT_SUBTITLE);
        title.setForeground(Color.WHITE);

        JLabel sub = new JLabel("Java 21 • Swing");
        sub.setFont(Theme.FONT_SMALL);
        sub.setForeground(new Color(148, 163, 184));

        text.add(title);
        text.add(sub);

        brand.add(badge, BorderLayout.WEST);
        brand.add(text, BorderLayout.CENTER);
        return brand;
    }

    private JPanel buildNavMenu() {
        JPanel menu = new JPanel();
        menu.setOpaque(false);
        menu.setLayout(new BoxLayout(menu, BoxLayout.Y_AXIS));

        addSectionLabel(menu, "MENU UTAMA");
        addNavItem(menu, "dashboard", "Dashboard");

        menu.add(Box.createVerticalStrut(10));
        addSectionLabel(menu, "PEMBELAJARAN");
        addNavItem(menu, "basic", "Basic Java");
        addNavItem(menu, "logic", "Logic Programming");
        addNavItem(menu, "oop", "OOP");
        addNavItem(menu, "algo-lessons", "Algorithm & DS");

        menu.add(Box.createVerticalStrut(10));
        addSectionLabel(menu, "PRAKTIKUM");
        addNavItem(menu, "algo-lab", "Algorithm Lab");
        addNavItem(menu, "examples", "Code Examples (8)");
        addNavItem(menu, "quiz", "Practice & Quiz");

        return menu;
    }

    private void addSectionLabel(JPanel parent, String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(Theme.FONT_BADGE);
        lbl.setForeground(new Color(100, 116, 139));
        lbl.setBorder(new EmptyBorder(6, 10, 4, 0));
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        parent.add(lbl);
    }

    private void addNavItem(JPanel parent, String route, String label) {
        NavButton btn = new NavButton(label);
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
        navButtons.forEach((key, btn) -> btn.setSelectedRoute(key.equals(activeRoute)));
    }

    private JPanel buildFooter() {
        JPanel footer = new JPanel(new BorderLayout());
        footer.setOpaque(false);
        footer.setBorder(new EmptyBorder(12, 8, 0, 8));

        JLabel ver = new JLabel("v" + AppConfig.APP_VERSION + " • Windows 64-bit");
        ver.setFont(Theme.FONT_SMALL);
        ver.setForeground(new Color(100, 116, 139));
        footer.add(ver, BorderLayout.WEST);
        return footer;
    }

    private static class NavButton extends JButton {
        private boolean selected;
        private boolean hovered;

        NavButton(String text) {
            super(text);
            setFont(Theme.FONT_BODY_BOLD);
            setHorizontalAlignment(LEFT);
            setFocusPainted(false);
            setBorderPainted(false);
            setContentAreaFilled(false);
            setOpaque(false);
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            setBorder(new EmptyBorder(10, 14, 10, 12));
            setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
            setAlignmentX(Component.LEFT_ALIGNMENT);
            setForeground(new Color(203, 213, 225));

            addMouseListener(new java.awt.event.MouseAdapter() {
                @Override
                public void mouseEntered(java.awt.event.MouseEvent e) {
                    hovered = true;
                    repaint();
                }

                @Override
                public void mouseExited(java.awt.event.MouseEvent e) {
                    hovered = false;
                    repaint();
                }
            });
        }

        void setSelectedRoute(boolean selected) {
            this.selected = selected;
            setForeground(selected ? Color.WHITE : new Color(203, 213, 225));
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            if (selected) {
                g2.setColor(Theme.SECONDARY_LIGHT);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g2.setColor(Theme.ACCENT);
                g2.fillRoundRect(0, 6, 4, getHeight() - 12, 4, 4);
            } else if (hovered) {
                g2.setColor(new Color(45, 58, 79));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
            }
            g2.dispose();
            super.paintComponent(g);
        }
    }
}
