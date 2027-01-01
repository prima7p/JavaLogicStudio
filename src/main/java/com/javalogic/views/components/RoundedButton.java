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
 * Tombol bergaya pixel-adventure dengan lip 3D bawah dan efek hover responsif.
 */
public class RoundedButton extends JButton {
    private Color normalColor;
    private Color hoverColor;
    private Color currentColor;
    private boolean pressed;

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
        setBorder(new EmptyBorder(9, 16, 11, 16));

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
                pressed = false;
                repaint();
            }

            @Override
            public void mousePressed(MouseEvent e) {
                if (isEnabled()) {
                    pressed = true;
                    repaint();
                }
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                pressed = false;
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
        int w = getWidth();
        int h = getHeight();
        Color base = isEnabled() ? currentColor : Theme.SURFACE_ALT;
        Color lip = base.darker().darker();
        int offset = pressed ? 2 : 0;

        // 3D bottom lip
        g2.setColor(lip);
        g2.fillRoundRect(0, 3, w, h - 3, 10, 10);

        // Face
        g2.setColor(base);
        g2.fillRoundRect(0, offset, w, h - 3, 10, 10);

        // Subtle top bevel shine
        g2.setColor(new Color(255, 255, 255, isEnabled() ? 38 : 10));
        g2.drawRoundRect(1, offset + 1, w - 2, h - 5, 9, 9);

        g2.dispose();
        super.paintComponent(g);
    }
}
