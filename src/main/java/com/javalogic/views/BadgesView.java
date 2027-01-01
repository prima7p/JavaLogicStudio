package com.javalogic.views;

import com.javalogic.config.Theme;
import com.javalogic.controllers.GameController;
import com.javalogic.models.Badge;
import com.javalogic.models.PlayerProfile;
import com.javalogic.views.components.CardPanel;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;

/**
 * Halaman koleksi Achievement Badges.
 */
public class BadgesView extends JPanel {
    private final GameController gameController;
    private final JPanel grid = new JPanel(new GridLayout(0, 4, 14, 14));

    public BadgesView(GameController gameController) {
        this.gameController = gameController;
        setBackground(Theme.BACKGROUND);
        setLayout(new BorderLayout(0, 14));
        setBorder(new EmptyBorder(22, 26, 26, 26));

        JPanel head = new JPanel(new BorderLayout(0, 4));
        head.setOpaque(false);
        JLabel title = new JLabel("Achievement Badges");
        title.setFont(Theme.FONT_TITLE);
        title.setForeground(Theme.TEXT);
        JLabel sub = new JLabel("Kumpulkan semua lencana dengan menyelesaikan misi dan menaklukkan setiap dunia.");
        sub.setFont(Theme.FONT_BODY);
        sub.setForeground(Theme.TEXT_MUTED);
        head.add(title, BorderLayout.NORTH);
        head.add(sub, BorderLayout.CENTER);
        add(head, BorderLayout.NORTH);

        grid.setOpaque(false);
        JScrollPane scroll = new JScrollPane(grid);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(Theme.BACKGROUND);
        add(scroll, BorderLayout.CENTER);

        gameController.addStateListener(this::refresh);
        refresh();
    }

    public final void refresh() {
        grid.removeAll();
        PlayerProfile p = gameController.getProfile();
        for (Badge b : gameController.getQuestService().getBadges()) {
            boolean unlocked = p.isBadgeUnlocked(b.getId());
            CardPanel card = new CardPanel(new BorderLayout(0, 8),
                    unlocked ? Theme.SURFACE : new Color(18, 24, 42),
                    unlocked ? b.getAccentColor() : Theme.BORDER, 16, 16);

            JLabel icon = new JLabel(unlocked ? b.getSymbol() : "-", JLabel.CENTER);
            icon.setFont(new java.awt.Font(Theme.FONT_HERO.getName(), java.awt.Font.BOLD, 34));
            icon.setForeground(unlocked ? b.getAccentColor() : Theme.TEXT_DIM);

            JLabel name = new JLabel(b.getTitle(), JLabel.CENTER);
            name.setFont(Theme.FONT_SUBTITLE);
            name.setForeground(unlocked ? Theme.TEXT : Theme.TEXT_MUTED);

            JLabel desc = new JLabel("<html><center>"
                    + (unlocked ? b.getDescription() : b.getUnlockHint())
                    + "</center></html>", JLabel.CENTER);
            desc.setFont(Theme.FONT_SMALL);
            desc.setForeground(unlocked ? Theme.TEXT_MUTED : Theme.TEXT_DIM);

            card.add(icon, BorderLayout.NORTH);
            card.add(name, BorderLayout.CENTER);
            card.add(desc, BorderLayout.SOUTH);
            grid.add(card);
        }
        grid.revalidate();
        grid.repaint();
    }
}
