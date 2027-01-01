package com.javalogic.views;

import com.javalogic.config.Theme;
import com.javalogic.controllers.GameController;
import com.javalogic.models.DailyQuest;
import com.javalogic.models.PlayerProfile;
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

/**
 * Halaman Daily Coding Quests lengkap dengan progress bar dan tombol Claim XP.
 */
public class QuestsView extends JPanel {
    private final GameController gameController;
    private final JPanel listPanel = new JPanel();

    public QuestsView(GameController gameController) {
        this.gameController = gameController;
        setBackground(Theme.BACKGROUND);
        setLayout(new BorderLayout(0, 14));
        setBorder(new EmptyBorder(22, 26, 26, 26));

        JPanel head = new JPanel(new BorderLayout(0, 4));
        head.setOpaque(false);
        JLabel title = new JLabel("Daily Coding Quests");
        title.setFont(Theme.FONT_TITLE);
        title.setForeground(Theme.TEXT);
        JLabel sub = new JLabel("Selesaikan misi harian untuk mendapatkan bonus XP tambahan setiap hari.");
        sub.setFont(Theme.FONT_BODY);
        sub.setForeground(Theme.TEXT_MUTED);
        head.add(title, BorderLayout.NORTH);
        head.add(sub, BorderLayout.CENTER);
        add(head, BorderLayout.NORTH);

        listPanel.setOpaque(false);
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));

        JScrollPane scroll = new JScrollPane(listPanel);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(Theme.BACKGROUND);
        add(scroll, BorderLayout.CENTER);

        gameController.addStateListener(this::refresh);
        refresh();
    }

    public final void refresh() {
        listPanel.removeAll();
        PlayerProfile p = gameController.getProfile();

        for (DailyQuest q : gameController.getQuestService().getDailyQuests()) {
            int cur = gameController.getQuestService().getQuestProgress(p, q);
            boolean ready = gameController.getQuestService().isQuestReadyToClaim(p, q);
            boolean claimed = p.isQuestClaimed(q.getId());

            CardPanel card = new CardPanel(new BorderLayout(16, 10));
            card.setMaximumSize(new java.awt.Dimension(Integer.MAX_VALUE, 106));
            if (ready) card.setBorderColor(Theme.GOLD);
            else if (claimed) card.setBorderColor(Theme.SUCCESS);

            JPanel info = new JPanel(new BorderLayout(0, 6));
            info.setOpaque(false);
            JLabel qt = new JLabel(q.getTitle() + "  (+" + q.getXpReward() + " XP)");
            qt.setFont(Theme.FONT_SUBTITLE);
            qt.setForeground(claimed ? Theme.SUCCESS : Theme.TEXT);
            JLabel qd = new JLabel(q.getDescription() + "   [" + cur + " / " + q.getTargetCount() + "]");
            qd.setFont(Theme.FONT_BODY);
            qd.setForeground(Theme.TEXT_MUTED);

            ProgressBarPanel bar = new ProgressBarPanel();
            bar.setFillColor(claimed ? Theme.SUCCESS : ready ? Theme.GOLD : Theme.ACCENT);
            bar.setPercentage((int) Math.round((cur * 100.0) / q.getTargetCount()));

            info.add(qt, BorderLayout.NORTH);
            info.add(qd, BorderLayout.CENTER);
            info.add(bar, BorderLayout.SOUTH);

            RoundedButton actionBtn = new RoundedButton(
                    claimed ? "✓ Claimed" : ready ? "Claim +" + q.getXpReward() + " XP" : "In Progress",
                    claimed ? Theme.SUCCESS_DARK : ready ? Theme.GOLD : Theme.SURFACE_ALT,
                    ready ? Theme.WARNING : Theme.SURFACE_HOVER,
                    ready ? new Color(18, 20, 28) : Theme.TEXT
            );
            actionBtn.setEnabled(ready);
            actionBtn.addActionListener(e -> gameController.claimQuest(q));

            card.add(info, BorderLayout.CENTER);
            card.add(actionBtn, BorderLayout.EAST);
            listPanel.add(card);
            listPanel.add(Box.createVerticalStrut(12));
        }

        listPanel.revalidate();
        listPanel.repaint();
    }
}
