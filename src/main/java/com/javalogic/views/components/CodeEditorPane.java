package com.javalogic.views.components;

import com.javalogic.config.Theme;
import com.javalogic.utils.JavaSyntaxHighlighter;

import javax.swing.BorderFactory;
import javax.swing.JScrollPane;
import javax.swing.JTextPane;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

/**
 * Editor kode Java interaktif dengan live syntax highlighting untuk misi koding.
 */
public class CodeEditorPane extends JScrollPane {
    private final JTextPane textPane;
    private boolean updating;

    public CodeEditorPane() {
        textPane = new JTextPane();
        textPane.setBackground(Theme.CODE_BG);
        textPane.setForeground(Theme.CODE_FG);
        textPane.setCaretColor(Theme.GOLD);
        textPane.setFont(Theme.FONT_CODE);
        textPane.setSelectionColor(new Color(59, 130, 246, 110));
        textPane.setSelectedTextColor(Color.WHITE);
        textPane.setBorder(new EmptyBorder(14, 16, 14, 16));

        setViewportView(textPane);
        setBorder(BorderFactory.createLineBorder(Theme.BORDER, 1, true));
        getVerticalScrollBar().setUnitIncrement(16);

        textPane.getDocument().addDocumentListener(new DocumentListener() {
            @Override public void insertUpdate(DocumentEvent e) { scheduleHighlight(); }
            @Override public void removeUpdate(DocumentEvent e) { scheduleHighlight(); }
            @Override public void changedUpdate(DocumentEvent e) { }
        });
    }

    private void scheduleHighlight() {
        if (updating) return;
        SwingUtilities.invokeLater(() -> {
            if (updating) return;
            updating = true;
            try {
                int caret = textPane.getCaretPosition();
                String text = textPane.getText();
                JavaSyntaxHighlighter.apply(textPane.getStyledDocument(), text);
                textPane.setCaretPosition(Math.min(caret, textPane.getDocument().getLength()));
            } catch (Exception ignored) {
            } finally {
                updating = false;
            }
        });
    }

    public void setCode(String code) {
        updating = true;
        try {
            JavaSyntaxHighlighter.apply(textPane.getStyledDocument(), code == null ? "" : code);
            textPane.setCaretPosition(0);
        } finally {
            updating = false;
        }
    }

    public String getCode() {
        return textPane.getText();
    }

    private static class Color extends java.awt.Color {
        Color(int r, int g, int b, int a) { super(r, g, b, a); }
    }
}
