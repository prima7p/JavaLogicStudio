package com.javalogic.views;

import com.javalogic.algorithms.CustomLinkedList;
import com.javalogic.algorithms.CustomQueue;
import com.javalogic.algorithms.CustomStack;
import com.javalogic.algorithms.SearchingAlgorithms;
import com.javalogic.algorithms.SortingAlgorithms;
import com.javalogic.config.Theme;
import com.javalogic.controllers.ProgressController;
import com.javalogic.services.ValidationService;
import com.javalogic.utils.UIHelper;
import com.javalogic.views.components.CardPanel;
import com.javalogic.views.components.RoundedButton;

import javax.swing.BorderFactory;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * Laboratorium interaktif untuk menjalankan dan mengamati langkah kerja
 * algoritma Searching, Sorting, serta struktur data Stack, Queue, dan Linked List.
 */
public class AlgorithmLabPanel extends JPanel {
    private final ProgressController progressController;
    private final CustomStack<String> stack = new CustomStack<>();
    private final CustomQueue<String> queue = new CustomQueue<>();
    private final CustomLinkedList<String> linkedList = new CustomLinkedList<>();

    public AlgorithmLabPanel(ProgressController progressController) {
        this.progressController = progressController;
        setBackground(Theme.BACKGROUND);
        setLayout(new BorderLayout(0, 12));
        setBorder(new EmptyBorder(24, 28, 24, 28));

        add(UIHelper.createPageHeader(
                "Algorithm & Data Structure Lab",
                "Uji algoritma pencarian, pengurutan, serta struktur data secara interaktif lengkap dengan jejak langkah."
        ), BorderLayout.NORTH);

        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(Theme.FONT_BODY_BOLD);
        tabs.addTab("Searching & Sorting", buildSearchSortTab());
        tabs.addTab("Stack (LIFO)", buildStackTab());
        tabs.addTab("Queue (FIFO)", buildQueueTab());
        tabs.addTab("Linked List", buildLinkedListTab());

        add(tabs, BorderLayout.CENTER);
    }

    private JPanel buildSearchSortTab() {
        CardPanel card = new CardPanel(new BorderLayout(0, 12));

        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 6));
        controls.setOpaque(false);

        JComboBox<String> algoBox = new JComboBox<>(new String[]{
                "Linear Search", "Binary Search", "Bubble Sort", "Selection Sort"
        });
        algoBox.setFont(Theme.FONT_BODY);

        JTextField dataField = UIHelper.createStyledTextField("42, 17, 8, 99, 23, 5, 64");
        dataField.setColumns(20);

        JTextField targetField = UIHelper.createStyledTextField("23");
        targetField.setColumns(6);

        RoundedButton runBtn = new RoundedButton("Jalankan");

        JTextArea traceArea = createTraceArea();

        algoBox.addActionListener(e -> {
            String selected = (String) algoBox.getSelectedItem();
            boolean isSearch = selected != null && selected.contains("Search");
            targetField.setEnabled(isSearch);
        });

        runBtn.addActionListener(e -> {
            try {
                int[] numbers = ValidationService.parseIntArray(dataField.getText());
                String selected = (String) algoBox.getSelectedItem();
                List<String> steps;

                if ("Linear Search".equals(selected)) {
                    int target = ValidationService.parseInt(targetField.getText(), "Target");
                    steps = SearchingAlgorithms.linearSearchWithTrace(numbers, target).steps();
                } else if ("Binary Search".equals(selected)) {
                    int target = ValidationService.parseInt(targetField.getText(), "Target");
                    steps = SearchingAlgorithms.binarySearchWithTrace(numbers, target).steps();
                } else if ("Bubble Sort".equals(selected)) {
                    steps = SortingAlgorithms.bubbleSortWithTrace(numbers).steps();
                } else {
                    steps = SortingAlgorithms.selectionSortWithTrace(numbers).steps();
                }

                traceArea.setText(String.join("\n", steps));
                progressController.recordExampleRun();
            } catch (IllegalArgumentException ex) {
                UIHelper.showError(this, ex.getMessage());
            }
        });

        controls.add(new JLabel("Algoritma:"));
        controls.add(algoBox);
        controls.add(new JLabel("Array:"));
        controls.add(dataField);
        controls.add(new JLabel("Target:"));
        controls.add(targetField);
        controls.add(runBtn);

        card.add(controls, BorderLayout.NORTH);
        card.add(wrapScroll(traceArea), BorderLayout.CENTER);
        return card;
    }

    private JPanel buildStackTab() {
        CardPanel card = new CardPanel(new BorderLayout(0, 12));
        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 6));
        controls.setOpaque(false);

        JTextField valueField = UIHelper.createStyledTextField("Item-A");
        valueField.setColumns(14);
        RoundedButton pushBtn = new RoundedButton("Push");
        RoundedButton popBtn = new RoundedButton("Pop", Theme.WARNING, Theme.WARNING.darker(), Color.WHITE);
        RoundedButton peekBtn = new RoundedButton("Peek", Theme.SECONDARY, Theme.SECONDARY_LIGHT, Color.WHITE);
        RoundedButton clearBtn = new RoundedButton("Clear", Theme.DANGER, Theme.DANGER.darker(), Color.WHITE);

        JTextArea viewArea = createTraceArea();
        Runnable refresh = () -> {
            StringBuilder sb = new StringBuilder();
            sb.append("Stack (LIFO - Last In, First Out) | Size: ").append(stack.size()).append("\n\n");
            List<String> list = stack.toListBottomToTop();
            if (list.isEmpty()) {
                sb.append("  (Stack kosong)\n");
            } else {
                for (int i = list.size() - 1; i >= 0; i--) {
                    sb.append(i == list.size() - 1 ? "  TOP -> " : "         ")
                            .append("[ ").append(list.get(i)).append(" ]\n");
                }
            }
            viewArea.setText(sb.toString());
        };
        refresh.run();

        pushBtn.addActionListener(e -> {
            try {
                String val = ValidationService.requireNonBlank(valueField.getText(), "Nilai Push");
                stack.push(val);
                valueField.setText("");
                refresh.run();
                progressController.recordExampleRun();
            } catch (IllegalArgumentException ex) {
                UIHelper.showError(this, ex.getMessage());
            }
        });
        popBtn.addActionListener(e -> {
            try {
                String removed = stack.pop();
                refresh.run();
                viewArea.append("\nHasil Pop: " + removed);
            } catch (NoSuchElementException ex) {
                UIHelper.showError(this, ex.getMessage());
            }
        });
        peekBtn.addActionListener(e -> {
            try {
                String top = stack.peek();
                refresh.run();
                viewArea.append("\nElemen TOP (Peek): " + top);
            } catch (NoSuchElementException ex) {
                UIHelper.showError(this, ex.getMessage());
            }
        });
        clearBtn.addActionListener(e -> {
            stack.clear();
            refresh.run();
        });

        controls.add(new JLabel("Nilai:"));
        controls.add(valueField);
        controls.add(pushBtn);
        controls.add(popBtn);
        controls.add(peekBtn);
        controls.add(clearBtn);

        card.add(controls, BorderLayout.NORTH);
        card.add(wrapScroll(viewArea), BorderLayout.CENTER);
        return card;
    }

    private JPanel buildQueueTab() {
        CardPanel card = new CardPanel(new BorderLayout(0, 12));
        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 6));
        controls.setOpaque(false);

        JTextField valueField = UIHelper.createStyledTextField("Antrean-1");
        valueField.setColumns(14);
        RoundedButton enqBtn = new RoundedButton("Enqueue");
        RoundedButton deqBtn = new RoundedButton("Dequeue", Theme.WARNING, Theme.WARNING.darker(), Color.WHITE);
        RoundedButton peekBtn = new RoundedButton("Peek", Theme.SECONDARY, Theme.SECONDARY_LIGHT, Color.WHITE);
        RoundedButton clearBtn = new RoundedButton("Clear", Theme.DANGER, Theme.DANGER.darker(), Color.WHITE);

        JTextArea viewArea = createTraceArea();
        Runnable refresh = () -> {
            StringBuilder sb = new StringBuilder();
            sb.append("Queue (FIFO - First In, First Out) | Size: ").append(queue.size()).append("\n\n");
            if (queue.isEmpty()) {
                sb.append("  (Queue kosong)\n");
            } else {
                sb.append("  FRONT -> ").append(String.join(" -> ", queue.toList())).append(" <- REAR\n");
            }
            viewArea.setText(sb.toString());
        };
        refresh.run();

        enqBtn.addActionListener(e -> {
            try {
                String val = ValidationService.requireNonBlank(valueField.getText(), "Nilai Enqueue");
                queue.enqueue(val);
                valueField.setText("");
                refresh.run();
                progressController.recordExampleRun();
            } catch (IllegalArgumentException ex) {
                UIHelper.showError(this, ex.getMessage());
            }
        });
        deqBtn.addActionListener(e -> {
            try {
                String removed = queue.dequeue();
                refresh.run();
                viewArea.append("\nHasil Dequeue: " + removed);
            } catch (NoSuchElementException ex) {
                UIHelper.showError(this, ex.getMessage());
            }
        });
        peekBtn.addActionListener(e -> {
            try {
                String front = queue.peek();
                refresh.run();
                viewArea.append("\nElemen FRONT (Peek): " + front);
            } catch (NoSuchElementException ex) {
                UIHelper.showError(this, ex.getMessage());
            }
        });
        clearBtn.addActionListener(e -> {
            queue.clear();
            refresh.run();
        });

        controls.add(new JLabel("Nilai:"));
        controls.add(valueField);
        controls.add(enqBtn);
        controls.add(deqBtn);
        controls.add(peekBtn);
        controls.add(clearBtn);

        card.add(controls, BorderLayout.NORTH);
        card.add(wrapScroll(viewArea), BorderLayout.CENTER);
        return card;
    }

    private JPanel buildLinkedListTab() {
        CardPanel card = new CardPanel(new BorderLayout(0, 12));
        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 6));
        controls.setOpaque(false);

        JTextField valueField = UIHelper.createStyledTextField("Node-10");
        valueField.setColumns(14);
        RoundedButton addFirstBtn = new RoundedButton("Add First");
        RoundedButton addLastBtn = new RoundedButton("Add Last", Theme.SUCCESS, Theme.SUCCESS.darker(), Color.WHITE);
        RoundedButton removeBtn = new RoundedButton("Remove", Theme.WARNING, Theme.WARNING.darker(), Color.WHITE);
        RoundedButton findBtn = new RoundedButton("Search", Theme.SECONDARY, Theme.SECONDARY_LIGHT, Color.WHITE);
        RoundedButton clearBtn = new RoundedButton("Clear", Theme.DANGER, Theme.DANGER.darker(), Color.WHITE);

        JTextArea viewArea = createTraceArea();
        Runnable refresh = () -> viewArea.setText(
                "Singly Linked List | Size: " + linkedList.size() + "\n\n  " + linkedList.formatChain() + "\n");
        refresh.run();

        addFirstBtn.addActionListener(e -> {
            try {
                linkedList.addFirst(ValidationService.requireNonBlank(valueField.getText(), "Nilai Node"));
                valueField.setText("");
                refresh.run();
                progressController.recordExampleRun();
            } catch (IllegalArgumentException ex) {
                UIHelper.showError(this, ex.getMessage());
            }
        });
        addLastBtn.addActionListener(e -> {
            try {
                linkedList.addLast(ValidationService.requireNonBlank(valueField.getText(), "Nilai Node"));
                valueField.setText("");
                refresh.run();
                progressController.recordExampleRun();
            } catch (IllegalArgumentException ex) {
                UIHelper.showError(this, ex.getMessage());
            }
        });
        removeBtn.addActionListener(e -> {
            try {
                String target = ValidationService.requireNonBlank(valueField.getText(), "Nilai Node");
                boolean ok = linkedList.remove(target);
                refresh.run();
                viewArea.append(ok ? "\nNode '" + target + "' berhasil dihapus." : "\nNode '" + target + "' tidak ditemukan.");
            } catch (IllegalArgumentException ex) {
                UIHelper.showError(this, ex.getMessage());
            }
        });
        findBtn.addActionListener(e -> {
            try {
                String target = ValidationService.requireNonBlank(valueField.getText(), "Nilai Node");
                int idx = linkedList.indexOf(target);
                refresh.run();
                viewArea.append(idx >= 0
                        ? "\nNode '" + target + "' ditemukan di indeks " + idx + "."
                        : "\nNode '" + target + "' tidak ditemukan.");
            } catch (IllegalArgumentException ex) {
                UIHelper.showError(this, ex.getMessage());
            }
        });
        clearBtn.addActionListener(e -> {
            linkedList.clear();
            refresh.run();
        });

        controls.add(new JLabel("Node:"));
        controls.add(valueField);
        controls.add(addFirstBtn);
        controls.add(addLastBtn);
        controls.add(removeBtn);
        controls.add(findBtn);
        controls.add(clearBtn);

        card.add(controls, BorderLayout.NORTH);
        card.add(wrapScroll(viewArea), BorderLayout.CENTER);
        return card;
    }

    private JTextArea createTraceArea() {
        JTextArea area = new JTextArea();
        area.setEditable(false);
        area.setFont(Theme.FONT_CODE);
        area.setBackground(Theme.CODE_BG);
        area.setForeground(new Color(226, 232, 240));
        area.setBorder(new EmptyBorder(14, 16, 14, 16));
        return area;
    }

    private JScrollPane wrapScroll(JTextArea area) {
        JScrollPane scroll = new JScrollPane(area);
        scroll.setBorder(BorderFactory.createLineBorder(Theme.SECONDARY, 1, true));
        return scroll;
    }
}
