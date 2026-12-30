package com.javalogic.views.components;

import com.javalogic.config.Theme;
import com.javalogic.utils.JavaSyntaxHighlighter;

import javax.swing.BorderFactory;
import javax.swing.JScrollPane;
import javax.swing.JTextPane;
import javax.swing.border.EmptyBorder;

/**
 * Komponen penampil kode Java bergaya editor gelap dengan syntax highlighting.
 */
public class CodeViewerPane extends JScrollPane {
    private final JTextPane textPane;

    public CodeViewerPane() {
        textPane = new JTextPane();
        textPane.setEditable(false);
        textPane.setBackground(Theme.CODE_BG);
        textPane.setForeground(Theme.CODE_FG);
        textPane.setFont(Theme.FONT_CODE);
        textPane.setBorder(new EmptyBorder(14, 16, 14, 16));
        textPane.setCaretColor(Theme.ACCENT);

        setViewportView(textPane);
        setBorder(BorderFactory.createLineBorder(Theme.SECONDARY, 1, true));
        getVerticalScrollBar().setUnitIncrement(16);
    }

    public void setCode(String code) {
        JavaSyntaxHighlighter.apply(textPane.getStyledDocument(), code == null ? "" : code);
        textPane.setCaretPosition(0);
    }
}
