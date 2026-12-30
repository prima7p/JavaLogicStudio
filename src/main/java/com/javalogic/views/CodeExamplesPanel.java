package com.javalogic.views;

import com.javalogic.config.Theme;
import com.javalogic.controllers.ProgressController;
import com.javalogic.models.Book;
import com.javalogic.models.CodeExample;
import com.javalogic.models.Student;
import com.javalogic.services.ValidationService;
import com.javalogic.utils.SampleProgramsRunner;
import com.javalogic.utils.UIHelper;
import com.javalogic.views.components.CardPanel;
import com.javalogic.views.components.CodeViewerPane;
import com.javalogic.views.components.RoundedButton;

import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.List;

/**
 * Panel interaktif untuk 8 contoh program Java klasik:
 * menampilkan source code dengan syntax highlighting sekaligus runner langsung.
 */
public class CodeExamplesPanel extends JPanel {
    private final ProgressController progressController;
    private final SampleProgramsRunner.StudentManager studentManager = new SampleProgramsRunner.StudentManager();
    private final SampleProgramsRunner.LibraryManager libraryManager = new SampleProgramsRunner.LibraryManager();

    private final CodeViewerPane codeViewer = new CodeViewerPane();
    private final JLabel titleLbl = new JLabel();
    private final JLabel descLbl = new JLabel();
    private final CardLayout runnerCards = new CardLayout();
    private final JPanel runnerContainer = new JPanel(runnerCards);
    private final JTextArea outputArea = new JTextArea();

    public CodeExamplesPanel(List<CodeExample> examples, ProgressController progressController) {
        this.progressController = progressController;
        setBackground(Theme.BACKGROUND);
        setLayout(new BorderLayout(0, 12));
        setBorder(new EmptyBorder(24, 28, 24, 28));

        add(UIHelper.createPageHeader(
                "Java Code Examples (8 Program Interaktif)",
                "Pelajari kode sumber Java dan langsung uji dengan input Anda sendiri."
        ), BorderLayout.NORTH);

        DefaultListModel<CodeExample> model = new DefaultListModel<>();
        examples.forEach(model::addElement);
        JList<CodeExample> list = new JList<>(model);
        list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        list.setFont(Theme.FONT_BODY);
        list.setFixedCellHeight(38);

        CardPanel leftCard = new CardPanel(new BorderLayout(0, 8), Theme.SURFACE, Theme.BORDER, 14, 12);
        leftCard.setPreferredSize(new Dimension(250, 0));
        JLabel listTitle = new JLabel("Daftar Program");
        listTitle.setFont(Theme.FONT_SECTION);
        listTitle.setForeground(Theme.TEXT);
        leftCard.add(listTitle, BorderLayout.NORTH);
        leftCard.add(new JScrollPane(list), BorderLayout.CENTER);

        // Register all 8 interactive runner panels
        runnerContainer.setOpaque(false);
        runnerContainer.add(buildCalculatorRunner(), "calculator");
        runnerContainer.add(buildOddEvenRunner(), "odd-even");
        runnerContainer.add(buildStudentGradeRunner(), "student-grade");
        runnerContainer.add(buildShapeAreaRunner(), "shape-area");
        runnerContainer.add(buildLoginRunner(), "simple-login");
        runnerContainer.add(buildStudentCrudRunner(), "student-crud");
        runnerContainer.add(buildCashierRunner(), "cashier");
        runnerContainer.add(buildLibraryRunner(), "library");

        outputArea.setEditable(false);
        outputArea.setFont(Theme.FONT_CODE_SMALL);
        outputArea.setBackground(Theme.CODE_BG);
        outputArea.setForeground(new Color(74, 222, 128));
        outputArea.setBorder(new EmptyBorder(10, 12, 10, 12));
        JScrollPane outScroll = new JScrollPane(outputArea);
        outScroll.setBorder(BorderFactory.createLineBorder(Theme.SECONDARY, 1, true));
        outScroll.setPreferredSize(new Dimension(0, 130));

        titleLbl.setFont(Theme.FONT_SUBTITLE);
        titleLbl.setForeground(Theme.TEXT);
        descLbl.setFont(Theme.FONT_BODY);
        descLbl.setForeground(Theme.TEXT_MUTED);

        JPanel head = new JPanel(new BorderLayout(0, 2));
        head.setOpaque(false);
        head.add(titleLbl, BorderLayout.NORTH);
        head.add(descLbl, BorderLayout.CENTER);

        JPanel runnerAndOutput = new JPanel(new BorderLayout(0, 10));
        runnerAndOutput.setOpaque(false);
        runnerAndOutput.add(runnerContainer, BorderLayout.NORTH);
        runnerAndOutput.add(outScroll, BorderLayout.CENTER);

        JSplitPane rightSplit = new JSplitPane(JSplitPane.VERTICAL_SPLIT, codeViewer, runnerAndOutput);
        rightSplit.setResizeWeight(0.45);
        rightSplit.setBorder(null);
        rightSplit.setOpaque(false);

        CardPanel rightCard = new CardPanel(new BorderLayout(0, 10));
        rightCard.add(head, BorderLayout.NORTH);
        rightCard.add(rightSplit, BorderLayout.CENTER);

        JSplitPane mainSplit = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, leftCard, rightCard);
        mainSplit.setDividerLocation(260);
        mainSplit.setBorder(null);
        mainSplit.setOpaque(false);
        add(mainSplit, BorderLayout.CENTER);

        list.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                CodeExample ex = list.getSelectedValue();
                if (ex != null) {
                    titleLbl.setText(ex.getTitle());
                    descLbl.setText(ex.getDescription());
                    codeViewer.setCode(ex.getSourceCode());
                    runnerCards.show(runnerContainer, ex.getId());
                    if ("student-crud".equals(ex.getId())) {
                        refreshStudentsOutput();
                    } else if ("library".equals(ex.getId())) {
                        refreshLibraryOutput();
                    } else {
                        outputArea.setText("Silakan masukkan input di atas lalu tekan tombol Jalankan.");
                    }
                }
            }
        });

        if (!examples.isEmpty()) {
            list.setSelectedIndex(0);
        }
    }

    private void recordRun(String text) {
        outputArea.setText(text);
        progressController.recordExampleRun();
    }

    private JPanel buildCalculatorRunner() {
        JPanel p = flowPanel();
        JTextField a = UIHelper.createStyledTextField("15");
        a.setColumns(7);
        JComboBox<String> op = new JComboBox<>(new String[]{"+", "-", "*", "/", "%"});
        JTextField b = UIHelper.createStyledTextField("4");
        b.setColumns(7);
        RoundedButton run = new RoundedButton("Hitung");
        run.addActionListener(e -> {
            try {
                double valA = ValidationService.parseDouble(a.getText(), "Angka A");
                double valB = ValidationService.parseDouble(b.getText(), "Angka B");
                String operator = (String) op.getSelectedItem();
                double result = SampleProgramsRunner.calculate(valA, valB, operator);
                recordRun(String.format("Hasil: %.4g %s %.4g = %.4f", valA, operator, valB, result));
            } catch (RuntimeException ex) {
                UIHelper.showError(this, ex.getMessage());
            }
        });
        p.add(new JLabel("A:")); p.add(a);
        p.add(op);
        p.add(new JLabel("B:")); p.add(b);
        p.add(run);
        return p;
    }

    private JPanel buildOddEvenRunner() {
        JPanel p = flowPanel();
        JTextField num = UIHelper.createStyledTextField("27");
        num.setColumns(10);
        RoundedButton run = new RoundedButton("Cek Bilangan");
        run.addActionListener(e -> {
            try {
                int n = ValidationService.parseInt(num.getText(), "Bilangan");
                recordRun(SampleProgramsRunner.checkOddEven(n));
            } catch (IllegalArgumentException ex) {
                UIHelper.showError(this, ex.getMessage());
            }
        });
        p.add(new JLabel("Masukkan angka bulat:")); p.add(num); p.add(run);
        return p;
    }

    private JPanel buildStudentGradeRunner() {
        JPanel p = flowPanel();
        JTextField nama = UIHelper.createStyledTextField("Rina");
        nama.setColumns(10);
        JTextField tugas = UIHelper.createStyledTextField("85");
        tugas.setColumns(5);
        JTextField uts = UIHelper.createStyledTextField("78");
        uts.setColumns(5);
        JTextField uas = UIHelper.createStyledTextField("90");
        uas.setColumns(5);
        RoundedButton run = new RoundedButton("Evaluasi");
        run.addActionListener(e -> {
            try {
                String n = ValidationService.requireNonBlank(nama.getText(), "Nama");
                double t = ValidationService.parseDoubleInRange(tugas.getText(), "Tugas", 0, 100);
                double u1 = ValidationService.parseDoubleInRange(uts.getText(), "UTS", 0, 100);
                double u2 = ValidationService.parseDoubleInRange(uas.getText(), "UAS", 0, 100);
                recordRun(SampleProgramsRunner.evaluateStudentGrade(n, t, u1, u2));
            } catch (IllegalArgumentException ex) {
                UIHelper.showError(this, ex.getMessage());
            }
        });
        p.add(new JLabel("Nama:")); p.add(nama);
        p.add(new JLabel("Tugas:")); p.add(tugas);
        p.add(new JLabel("UTS:")); p.add(uts);
        p.add(new JLabel("UAS:")); p.add(uas);
        p.add(run);
        return p;
    }

    private JPanel buildShapeAreaRunner() {
        JPanel p = flowPanel();
        JComboBox<String> shape = new JComboBox<>(new String[]{"Persegi", "Persegi Panjang", "Segitiga", "Lingkaran"});
        JTextField v1 = UIHelper.createStyledTextField("10");
        v1.setColumns(6);
        JTextField v2 = UIHelper.createStyledTextField("6");
        v2.setColumns(6);
        JLabel l1 = new JLabel("Sisi:");
        JLabel l2 = new JLabel("Lebar/Tinggi:");
        RoundedButton run = new RoundedButton("Hitung Luas");

        Runnable updateLabels = () -> {
            String s = (String) shape.getSelectedItem();
            if ("Persegi".equals(s)) { l1.setText("Sisi:"); v2.setEnabled(false); }
            else if ("Lingkaran".equals(s)) { l1.setText("Jari-jari:"); v2.setEnabled(false); }
            else if ("Segitiga".equals(s)) { l1.setText("Alas:"); l2.setText("Tinggi:"); v2.setEnabled(true); }
            else { l1.setText("Panjang:"); l2.setText("Lebar:"); v2.setEnabled(true); }
        };
        shape.addActionListener(e -> updateLabels.run());
        updateLabels.run();

        run.addActionListener(e -> {
            try {
                String s = (String) shape.getSelectedItem();
                double d1 = ValidationService.parsePositiveDouble(v1.getText(), l1.getText());
                double d2 = v2.isEnabled() ? ValidationService.parsePositiveDouble(v2.getText(), l2.getText()) : 1;
                recordRun(SampleProgramsRunner.calculateShapeArea(s, d1, d2));
            } catch (IllegalArgumentException ex) {
                UIHelper.showError(this, ex.getMessage());
            }
        });
        p.add(shape); p.add(l1); p.add(v1); p.add(l2); p.add(v2); p.add(run);
        return p;
    }

    private JPanel buildLoginRunner() {
        JPanel p = flowPanel();
        JTextField user = UIHelper.createStyledTextField("admin");
        user.setColumns(12);
        JPasswordField pass = new JPasswordField("java21", 12);
        pass.setFont(Theme.FONT_BODY);
        RoundedButton run = new RoundedButton("Login");
        run.addActionListener(e -> {
            String u = user.getText();
            String pw = new String(pass.getPassword());
            boolean ok = SampleProgramsRunner.authenticate(u, pw);
            recordRun(ok
                    ? "LOGIN BERHASIL! Selamat datang, " + u.trim() + "."
                    : "LOGIN GAGAL! Username atau password salah. (Demo: admin/java21 atau user/logic123)");
        });
        p.add(new JLabel("Username:")); p.add(user);
        p.add(new JLabel("Password:")); p.add(pass);
        p.add(run);
        return p;
    }

    private JPanel buildStudentCrudRunner() {
        JPanel p = new JPanel(new GridBagLayout());
        p.setOpaque(false);
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(4, 4, 4, 4);
        g.anchor = GridBagConstraints.WEST;

        JTextField nim = UIHelper.createStyledTextField("2401003"); nim.setColumns(9);
        JTextField nama = UIHelper.createStyledTextField("Budi"); nama.setColumns(12);
        JTextField jurusan = UIHelper.createStyledTextField("Informatika"); jurusan.setColumns(12);
        JTextField nilai = UIHelper.createStyledTextField("82"); nilai.setColumns(5);

        RoundedButton addBtn = new RoundedButton("Tambah");
        RoundedButton updBtn = new RoundedButton("Update", Theme.WARNING, Theme.WARNING.darker(), Color.WHITE);
        RoundedButton delBtn = new RoundedButton("Hapus", Theme.DANGER, Theme.DANGER.darker(), Color.WHITE);

        addBtn.addActionListener(e -> {
            try {
                Student s = new Student(
                        ValidationService.requireNonBlank(nim.getText(), "NIM"),
                        ValidationService.requireNonBlank(nama.getText(), "Nama"),
                        ValidationService.requireNonBlank(jurusan.getText(), "Jurusan"),
                        ValidationService.parseDoubleInRange(nilai.getText(), "Nilai", 0, 100));
                studentManager.add(s);
                refreshStudentsOutput();
                progressController.recordExampleRun();
            } catch (IllegalArgumentException ex) {
                UIHelper.showError(this, ex.getMessage());
            }
        });
        updBtn.addActionListener(e -> {
            try {
                boolean ok = studentManager.update(
                        ValidationService.requireNonBlank(nim.getText(), "NIM"),
                        ValidationService.requireNonBlank(nama.getText(), "Nama"),
                        ValidationService.requireNonBlank(jurusan.getText(), "Jurusan"),
                        ValidationService.parseDoubleInRange(nilai.getText(), "Nilai", 0, 100));
                refreshStudentsOutput();
                if (!ok) outputArea.append("\n[Info] NIM tidak ditemukan untuk di-update.");
            } catch (IllegalArgumentException ex) {
                UIHelper.showError(this, ex.getMessage());
            }
        });
        delBtn.addActionListener(e -> {
            try {
                boolean ok = studentManager.delete(ValidationService.requireNonBlank(nim.getText(), "NIM"));
                refreshStudentsOutput();
                if (!ok) outputArea.append("\n[Info] NIM tidak ditemukan.");
            } catch (IllegalArgumentException ex) {
                UIHelper.showError(this, ex.getMessage());
            }
        });

        g.gridx = 0; g.gridy = 0; p.add(new JLabel("NIM:"), g);
        g.gridx = 1; p.add(nim, g);
        g.gridx = 2; p.add(new JLabel("Nama:"), g);
        g.gridx = 3; p.add(nama, g);
        g.gridx = 4; p.add(new JLabel("Jurusan:"), g);
        g.gridx = 5; p.add(jurusan, g);

        g.gridx = 0; g.gridy = 1; p.add(new JLabel("Nilai:"), g);
        g.gridx = 1; p.add(nilai, g);
        g.gridx = 2; g.gridwidth = 4;
        JPanel btns = flowPanel();
        btns.add(addBtn); btns.add(updBtn); btns.add(delBtn);
        p.add(btns, g);
        return p;
    }

    private void refreshStudentsOutput() {
        StringBuilder sb = new StringBuilder("=== DAFTAR MAHASISWA ===\n");
        for (Student s : studentManager.getAll()) {
            sb.append("• ").append(s).append("\n");
        }
        outputArea.setText(sb.toString());
    }

    private JPanel buildCashierRunner() {
        JPanel p = flowPanel();
        JTextField item = UIHelper.createStyledTextField("Buku Java 21"); item.setColumns(12);
        JTextField harga = UIHelper.createStyledTextField("75000"); harga.setColumns(8);
        JTextField qty = UIHelper.createStyledTextField("2"); qty.setColumns(4);
        JTextField bayar = UIHelper.createStyledTextField("200000"); bayar.setColumns(8);
        RoundedButton run = new RoundedButton("Cetak Struk");
        run.addActionListener(e -> {
            try {
                String receipt = SampleProgramsRunner.calculateCashierReceipt(
                        ValidationService.requireNonBlank(item.getText(), "Barang"),
                        ValidationService.parsePositiveDouble(harga.getText(), "Harga"),
                        ValidationService.parsePositiveInt(qty.getText(), "Qty"),
                        ValidationService.parsePositiveDouble(bayar.getText(), "Uang Bayar"));
                recordRun(receipt);
            } catch (IllegalArgumentException ex) {
                UIHelper.showError(this, ex.getMessage());
            }
        });
        p.add(new JLabel("Barang:")); p.add(item);
        p.add(new JLabel("Harga:")); p.add(harga);
        p.add(new JLabel("Qty:")); p.add(qty);
        p.add(new JLabel("Bayar:")); p.add(bayar);
        p.add(run);
        return p;
    }

    private JPanel buildLibraryRunner() {
        JPanel p = flowPanel();
        JTextField code = UIHelper.createStyledTextField("BK-003"); code.setColumns(8);
        JTextField title = UIHelper.createStyledTextField("Design Patterns"); title.setColumns(13);
        JTextField author = UIHelper.createStyledTextField("GoF"); author.setColumns(10);
        RoundedButton addBtn = new RoundedButton("Tambah");
        RoundedButton toggleBtn = new RoundedButton("Pinjam/Kembali", Theme.WARNING, Theme.WARNING.darker(), Color.WHITE);
        RoundedButton delBtn = new RoundedButton("Hapus", Theme.DANGER, Theme.DANGER.darker(), Color.WHITE);

        addBtn.addActionListener(e -> {
            try {
                libraryManager.add(new Book(
                        ValidationService.requireNonBlank(code.getText(), "Kode"),
                        ValidationService.requireNonBlank(title.getText(), "Judul"),
                        ValidationService.requireNonBlank(author.getText(), "Penulis"), false));
                refreshLibraryOutput();
                progressController.recordExampleRun();
            } catch (IllegalArgumentException ex) {
                UIHelper.showError(this, ex.getMessage());
            }
        });
        toggleBtn.addActionListener(e -> {
            try {
                boolean ok = libraryManager.toggleBorrow(ValidationService.requireNonBlank(code.getText(), "Kode"));
                refreshLibraryOutput();
                if (!ok) outputArea.append("\n[Info] Kode buku tidak ditemukan.");
            } catch (IllegalArgumentException ex) {
                UIHelper.showError(this, ex.getMessage());
            }
        });
        delBtn.addActionListener(e -> {
            try {
                boolean ok = libraryManager.delete(ValidationService.requireNonBlank(code.getText(), "Kode"));
                refreshLibraryOutput();
                if (!ok) outputArea.append("\n[Info] Kode buku tidak ditemukan.");
            } catch (IllegalArgumentException ex) {
                UIHelper.showError(this, ex.getMessage());
            }
        });

        p.add(new JLabel("Kode:")); p.add(code);
        p.add(new JLabel("Judul:")); p.add(title);
        p.add(new JLabel("Penulis:")); p.add(author);
        p.add(addBtn); p.add(toggleBtn); p.add(delBtn);
        return p;
    }

    private void refreshLibraryOutput() {
        StringBuilder sb = new StringBuilder("=== KATALOG PERPUSTAKAAN ===\n");
        for (Book b : libraryManager.getAll()) {
            sb.append("• ").append(b).append("\n");
        }
        outputArea.setText(sb.toString());
    }

    private JPanel flowPanel() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 6));
        p.setOpaque(false);
        return p;
    }
}
