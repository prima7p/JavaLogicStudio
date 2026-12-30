package com.javalogic.views.components;

import com.javalogic.config.Theme;

import javax.swing.JButton;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * Tombol modern dengan sudut membulat dan efek hover.
 */
public class RoundedButton extends JButton {
    private Color normalColor;
    private Color hoverColor;
    private Color currentColor;
    private final int radius = 10;

    public RoundedButton(String text) {
        this(text, Theme.PRIMARY, Theme.PRIMARY_HOVER, Color.WHITE);
    }

    public RoundedButton(String text, Color bg, Color hover, Color fg) {
        super(text);
        this.normalColor = bg;
        this.hoverColor = hover;
        this.currentColor = bg;

        setFont(Theme.FONT_BODY_BOLD);
        setForeground(fg);
        setFocusPainted(false);
        setBorderPainted(false);
        setContentAreaFilled(false);
        setOpaque(false);
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        setBorder(new EmptyBorder(8, 16, 8, 16));

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (isEnabled()) {
                    currentColor = hoverColor;
                    repaint();
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {
                currentColor = normalColor;
                repaint();
            }
        });
    }

    public void setButtonColors(Color bg, Color hover) {
        this.normalColor = bg;
        this.hoverColor = hover;
        this.currentColor = bg;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(isEnabled() ? currentColor : Theme.BORDER);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius);
        g2.dispose();
        super.paintComponent(g);
    }
}
