package com.javalogic;

import com.javalogic.config.Theme;
import com.javalogic.controllers.AppController;
import com.javalogic.controllers.GameController;
import com.javalogic.views.GameFrame;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Entry point JavaLogic Studio 2.0 — 2D Pixel-Art Java Learning Adventure.
 */
public class Main {
    public static void main(String[] args) {
        System.setProperty("awt.useSystemAAFontSettings", "on");
        System.setProperty("swing.aatext", "true");

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            UIManager.put("Label.foreground", Theme.TEXT);
            UIManager.put("TabbedPane.background", Theme.SURFACE);
            UIManager.put("TabbedPane.foreground", Theme.TEXT);
        } catch (Exception ignored) {
        }

        SwingUtilities.invokeLater(() -> {
            GameController gameController = new GameController();
            AppController legacyController = new AppController();
            GameFrame frame = new GameFrame(gameController, legacyController);
            frame.setVisible(true);
        });
    }
}
