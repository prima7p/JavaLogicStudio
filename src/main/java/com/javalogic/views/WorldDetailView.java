package com.javalogic.views;

import com.javalogic.config.Theme;
import com.javalogic.controllers.GameController;
import com.javalogic.models.MissionLesson;
import com.javalogic.models.World;
import com.javalogic.utils.AssetLoader;
import com.javalogic.views.components.RoundedButton;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.Timer;
import javax.swing.border.EmptyBorder;
import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.FontMetrics;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.util.List;
import java.util.function.Consumer;

/**
 * Layar dunia interaktif (Java Village, Logic Forest, OOP Academy, Algorithm City,
 * Java Master Kingdom) dengan latar pixel-art penuh dan level marker yang dapat diklik.
 */
public class WorldDetailView extends JPanel {
    private final GameController gameController;
    private final Runnable onBackToMap;
    private final Consumer<MissionLesson> onOpenMission;

    private World currentWorld;
    private int hoveredIndex = -1;
    private float animTick;
    private final JLabel worldTitle = new JLabel();
    private final JLabel worldSub = new JLabel();
    private final SceneCanvas scene = new SceneCanvas();

    public WorldDetailView(GameController gameController,
                           Runnable onBackToMap,
                           Consumer<MissionLesson> onOpenMission) {
        this.gameController = gameController;
        this.onBackToMap = onBackToMap;
        this.onOpenMission = onOpenMission;

        setBackground(Theme.BACKGROUND);
        setLayout(new BorderLayout(0, 12));
        setBorder(new EmptyBorder(18, 24, 22, 24));

        JPanel top = new JPanel(new BorderLayout(14, 0));
        top.setOpaque(false);
        RoundedButton backBtn = new RoundedButton("← World Map", Theme.SURFACE_ALT, Theme.SURFACE_HOVER, Theme.TEXT);
        backBtn.addActionListener(e -> onBackToMap.run());

        JPanel titleStack = new JPanel(new BorderLayout(0, 2));
        titleStack.setOpaque(false);
        worldTitle.setFont(Theme.FONT_TITLE);
        worldTitle.setForeground(Theme.TEXT);
        worldSub.setFont(Theme.FONT_BODY);
        worldSub.setForeground(Theme.TEXT_MUTED);
        titleStack.add(worldTitle, BorderLayout.NORTH);
        titleStack.add(worldSub, BorderLayout.CENTER);

        top.add(backBtn, BorderLayout.WEST);
        top.add(titleStack, BorderLayout.CENTER);
        add(top, BorderLayout.NORTH);
        add(scene, BorderLayout.CENTER);

        Timer t = new Timer(45, e -> {
            animTick += 0.08f;
            scene.repaint();
        });
        t.start();

        gameController.addStateListener(scene::repaint);
    }

    public void setWorld(World world) {
        this.currentWorld = world;
        this.hoveredIndex = -1;
        worldTitle.setText(world.getName() + " — " + world.getSubtitle());
        worldSub.setText(world.getDescription() + " Klik marker level di bawah untuk mulai belajar.");
        scene.repaint();
    }

    private class SceneCanvas extends JPanel {
        private static final int RADIUS = 30;

        SceneCanvas() {
            setOpaque(false);
            addMouseMotionListener(new MouseMotionAdapter() {
                @Override
                public void mouseMoved(MouseEvent e) {
                    int idx = hitTest(e.getX(), e.getY());
                    if (idx != hoveredIndex) {
                        hoveredIndex = idx;
                        setCursor(idx >= 0 ? Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
                                : Cursor.getDefaultCursor());
                        repaint();
                    }
                }
            });
            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    int idx = hitTest(e.getX(), e.getY());
                    if (idx >= 0 && currentWorld != null) {
                        onOpenMission.accept(currentWorld.getLessons().get(idx));
                    }
                }
            });
        }

        private int hitTest(int mx, int my) {
            if (currentWorld == null) return -1;
            List<MissionLesson> list = currentWorld.getLessons();
            for (int i = 0; i < list.size(); i++) {
                MissionLesson m = list.get(i);
                int cx = (int) (m.getMapX() * getWidth());
                int cy = (int) (m.getMapY() * getHeight());
                double dist = Math.hypot(mx - cx, my - cy);
                if (dist <= RADIUS + 18) return i;
            }
            return -1;
        }

        @Override
        protected void paintComponent(Graphics g) {
            if (currentWorld == null) return;
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int w = getWidth();
            int h = getHeight();

            BufferedImage img = AssetLoader.loadImage(currentWorld.getAssetPath());
            g2.setClip(new RoundRectangle2D.Float(0, 0, w - 1, h - 1, 18, 18));
            AssetLoader.drawCover(g2, img, 0, 0, w, h);

            // Subtle atmospheric vignette so markers pop cleanly
            g2.setPaint(new GradientPaint(0, 0, new Color(10, 14, 24, 55),
                    0, h, new Color(10, 14, 24, 130)));
            g2.fillRect(0, 0, w, h);

            // Ambient fireflies / sparkles
            for (int i = 0; i < 16; i++) {
                double px = ((i * 97) % Math.max(1, w)) + Math.sin(animTick + i) * 18;
                double py = ((i * 71) % Math.max(1, h)) + Math.cos(animTick * 0.9 + i) * 12;
                int a = 90 + (int) (Math.sin(animTick * 1.8 + i) * 80);
                g2.setColor(new Color(245, 224, 130, Math.max(25, Math.min(220, a))));
                g2.fillOval((int) px, (int) py, 5, 5);
            }

            List<MissionLesson> missions = currentWorld.getLessons();

            // Glowing path between level markers
            float[] dash = {10f, 8f};
            float dashPhase = (animTick * 10f) % 18f;
            g2.setStroke(new BasicStroke(4f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND, 10f, dash, dashPhase));
            for (int i = 0; i < missions.size() - 1; i++) {
                MissionLesson a = missions.get(i);
                MissionLesson b = missions.get(i + 1);
                boolean done = gameController.getProfile().isMissionCompleted(a.getId());
                g2.setColor(done ? Theme.GOLD : new Color(255, 255, 255, 180));
                g2.drawLine((int) (a.getMapX() * w), (int) (a.getMapY() * h),
                        (int) (b.getMapX() * w), (int) (b.getMapY() * h));
            }

            // Interactive level markers
            for (int i = 0; i < missions.size(); i++) {
                MissionLesson m = missions.get(i);
                boolean done = gameController.getProfile().isMissionCompleted(m.getId());
                boolean hovered = (i == hoveredIndex);
                int bob = hovered ? -4 : (int) (Math.sin(animTick * 1.2 + i) * 3);
                int cx = (int) (m.getMapX() * w);
                int cy = (int) (m.getMapY() * h) + bob;

                // Outer glow ring
                Color ring = done ? Theme.SUCCESS : currentWorld.getThemeColor();
                g2.setColor(new Color(ring.getRed(), ring.getGreen(), ring.getBlue(), hovered ? 140 : 85));
                g2.fillOval(cx - RADIUS - 9, cy - RADIUS - 9, (RADIUS + 9) * 2, (RADIUS + 9) * 2);

                // Marker circle
                g2.setColor(done ? Theme.SUCCESS_DARK : Theme.SURFACE);
                g2.fillOval(cx - RADIUS, cy - RADIUS, RADIUS * 2, RADIUS * 2);
                g2.setStroke(new BasicStroke(3f));
                g2.setColor(hovered ? Theme.GOLD : ring);
                g2.drawOval(cx - RADIUS, cy - RADIUS, RADIUS * 2, RADIUS * 2);

                // Number / checkmark
                g2.setFont(Theme.FONT_TITLE);
                g2.setColor(Color.WHITE);
                String num = done ? "✓" : String.valueOf(m.getOrder());
                FontMetrics fm = g2.getFontMetrics();
                g2.drawString(num, cx - fm.stringWidth(num) / 2, cy + 8);

                // Label pill below marker
                String label = m.getTitle() + " (+" + m.getXpReward() + " XP)";
                g2.setFont(Theme.FONT_BODY_BOLD);
                fm = g2.getFontMetrics();
                int lw = fm.stringWidth(label) + 22;
                int lx = cx - lw / 2;
                int ly = cy + RADIUS + 12;
                g2.setColor(new Color(12, 18, 34, 225));
                g2.fillRoundRect(lx, ly, lw, 28, 12, 12);
                g2.setStroke(new BasicStroke(1.5f));
                g2.setColor(hovered ? Theme.GOLD : ring);
                g2.drawRoundRect(lx, ly, lw, 28, 12, 12);
                g2.setColor(Color.WHITE);
                g2.drawString(label, lx + 11, ly + 19);
            }

            g2.setClip(null);
            g2.setStroke(new BasicStroke(2f));
            g2.setColor(currentWorld.getThemeColor());
            g2.drawRoundRect(0, 0, w - 1, h - 1, 18, 18);
            g2.dispose();
        }
    }
}
