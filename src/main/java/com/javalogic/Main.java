package com.javalogic;

import com.javalogic.controllers.AppController;
import com.javalogic.views.MainFrame;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Entry point aplikasi JavaLogic Studio.
 */
public class Main {
    public static void main(String[] args) {
        // Aktifkan anti-aliasing teks untuk tampilan tajam di Windows 64-bit
        System.setProperty("awt.useSystemAAFontSettings", "on");
        System.setProperty("swing.aatext", "true");

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
            // Gunakan default Swing Look & Feel bila system L&F gagal dimuat
        }

        SwingUtilities.invokeLater(() -> {
            AppController controller = new AppController();
            MainFrame frame = new MainFrame(controller);
            frame.setVisible(true);
        });
    }
}
