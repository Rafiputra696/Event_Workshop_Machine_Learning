/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.eventworkshopapp.ui;
    import com.formdev.flatlaf.FlatClientProperties;
    import java.awt.BorderLayout;
    import java.awt.Color;
    import java.awt.Component;
    import java.awt.Container;
    import java.awt.Cursor;
    import java.awt.Dimension;
    import java.awt.FlowLayout;
    import java.awt.Graphics;
    import java.awt.GridBagLayout;
    import java.awt.GridLayout;
    import java.awt.Insets;
    import java.math.BigDecimal;
    import java.text.DecimalFormat;
    import java.text.DecimalFormatSymbols;
    import java.util.Locale;
    import javax.swing.BorderFactory;
    import javax.swing.Box;
    import javax.swing.BoxLayout;
    import javax.swing.JButton;
    import javax.swing.JLabel;
    import javax.swing.JPanel;
    import javax.swing.JTable;
    import javax.swing.JTextField;
    import javax.swing.ScrollPaneConstants;
    import javax.swing.SwingConstants;
    import javax.swing.border.EmptyBorder;
    import javax.swing.table.DefaultTableCellRenderer;
    import javax.swing.table.JTableHeader;
    import javax.swing.table.TableColumn;
    import javax.swing.table.TableColumnModel;

/**
 *
 * @author lenovo
 */
public class FormSesiWorkshop extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FormSesiWorkshop.class.getName());

    /**
     * Creates new form FormSesiWorkshop
     */
    public FormSesiWorkshop() {
        initComponents();
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        cmbSumberSesi.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{
        "Instruktur Internal", "Instruktur Tamu", "Laboratorium Komputer", "Aula"}));
        applyTheme();
        btnSimpanSesi.addActionListener(e -> proses(false));
        btnUbahSesi.addActionListener(e -> proses(true));
        tblSesiWorkshop.getSelectionModel().addListSelectionListener(e -> isiForm());
        tampilData();
    }

    private void applyTheme() {
        // 1. HEADER ATAS (Charcoal + garis aksen Safety Orange 2px)
        JPanel header = new JPanel(new BorderLayout(16, 0));
        header.setBackground(UiTheme.HEADER);
        header.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 2, 0, UiTheme.PRIMARY),
                new EmptyBorder(13, 24, 13, 24)
        ));

        JPanel breadcrumb = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        breadcrumb.setOpaque(false);

        JLabel lblApp = new JLabel("EVENTWORKSHOPAPP");
        lblApp.setFont(UiTheme.fontMono(11.5f));
        lblApp.setForeground(UiTheme.SIDEBAR_MUTED);

        JLabel lblSlash = new JLabel("/");
        lblSlash.setFont(UiTheme.fontMono(11.5f));
        lblSlash.setForeground(Color.decode("#5E5C55"));

        jLabel1.setText("Data Sesi Workshop");
        jLabel1.setFont(UiTheme.fontHeading(14.5f));
        jLabel1.setForeground(UiTheme.SIDEBAR_TEXT);

        breadcrumb.add(lblApp);
        breadcrumb.add(lblSlash);
        breadcrumb.add(jLabel1);

        JLabel lblIndex = new JLabel("01 / JADWAL");
        lblIndex.setFont(UiTheme.fontMonoBold(11.5f));
        lblIndex.setForeground(UiTheme.PRIMARY);

        header.add(breadcrumb, BorderLayout.WEST);
        header.add(lblIndex, BorderLayout.EAST);

        // 2. KARTU FORM KIRI (340px, tombol terpasang rapi di bagian bawah kartu)
        JPanel cardHeader = new JPanel(new BorderLayout());
        cardHeader.setOpaque(false);
        cardHeader.setAlignmentX(Component.LEFT_ALIGNMENT);
        cardHeader.setMaximumSize(new Dimension(Integer.MAX_VALUE, 28));
        cardHeader.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, UiTheme.BORDER),
                new EmptyBorder(0, 0, 9, 0)
        ));

        JLabel lblCardTitle = new JLabel("Input Sesi Workshop");
        lblCardTitle.setFont(UiTheme.fontHeading(14f));
        lblCardTitle.setForeground(UiTheme.TEXT);

        JLabel lblFormCode = new JLabel("FORM-01");
        lblFormCode.setFont(UiTheme.fontMono(11f));
        lblFormCode.setForeground(UiTheme.MUTED);

        cardHeader.add(lblCardTitle, BorderLayout.WEST);
        cardHeader.add(lblFormCode, BorderLayout.EAST);

        // Label & style input
        String editableStyle = "arc: 4; borderWidth: 1; focusWidth: 1"
                + "; borderColor: #D5D1C8; focusedBorderColor: #FF4F00"
                + "; background: #FFFFFF; foreground: #181816";
        String readonlyStyle = "arc: 4; borderWidth: 1; focusWidth: 0"
                + "; borderColor: #D5D1C8; focusedBorderColor: #D5D1C8"
                + "; background: #EBE8E0; foreground: #181816";

        styleFieldLabel(jLabel2, "ID Sesi");
        styleReadOnlyInput(txtIdSesi, readonlyStyle, "Otomatis");

        styleFieldLabel(jLabel6, "Jadwal");
        JLabel lblDateHint = new JLabel("YYYY-MM-DD");
        lblDateHint.setFont(UiTheme.fontMono(10f));
        lblDateHint.setForeground(UiTheme.MUTED);
        styleEditableInput(txtTanggalSesi, editableStyle, true, "2026-01-24");

        JPanel row1 = new JPanel(new BorderLayout(10, 0));
        row1.setOpaque(false);
        row1.setAlignmentX(Component.LEFT_ALIGNMENT);
        row1.setMaximumSize(new Dimension(Integer.MAX_VALUE, 52));

        JPanel colId = new JPanel(new BorderLayout(0, 3));
        colId.setOpaque(false);
        colId.setPreferredSize(new Dimension(118, 52));
        colId.add(jLabel2, BorderLayout.NORTH);
        colId.add(txtIdSesi, BorderLayout.CENTER);

        JPanel dateLabelRow = new JPanel(new BorderLayout());
        dateLabelRow.setOpaque(false);
        dateLabelRow.add(jLabel6, BorderLayout.WEST);
        dateLabelRow.add(lblDateHint, BorderLayout.EAST);

        JPanel colDate = new JPanel(new BorderLayout(0, 3));
        colDate.setOpaque(false);
        colDate.add(dateLabelRow, BorderLayout.NORTH);
        colDate.add(txtTanggalSesi, BorderLayout.CENTER);

        row1.add(colId, BorderLayout.WEST);
        row1.add(colDate, BorderLayout.CENTER);

        styleFieldLabel(jLabel3, "Judul Sesi");
        styleEditableInput(txtJudulSesi, editableStyle, false, "Nama / judul workshop");

        styleFieldLabel(jLabel5, "Sumber Sesi");
        cmbSumberSesi.putClientProperty(FlatClientProperties.STYLE, editableStyle
                + "; buttonBackground: #FFFFFF; buttonArrowColor: #5E5C55; padding: 3,8,3,8");
        cmbSumberSesi.setFont(UiTheme.fontBody(12.5f));
        cmbSumberSesi.setPreferredSize(new Dimension(280, 33));
        cmbSumberSesi.setMaximumSize(new Dimension(Integer.MAX_VALUE, 33));
        cmbSumberSesi.setAlignmentX(Component.LEFT_ALIGNMENT);

        styleFieldLabel(jLabel7, "Harga Dasar (Rp)");
        styleEditableInput(txtHargaDasar, editableStyle, true, "350000");

        styleFieldLabel(jLabel4, "Kuota Total");
        styleEditableInput(txtKuotaTotal, editableStyle, true, "25");

        styleFieldLabel(jLabel8, "Sisa Kuota");
        styleReadOnlyInput(txtSisaKuota, readonlyStyle, "-");

        JPanel row5 = new JPanel(new GridLayout(1, 2, 10, 0));
        row5.setOpaque(false);
        row5.setAlignmentX(Component.LEFT_ALIGNMENT);
        row5.setMaximumSize(new Dimension(Integer.MAX_VALUE, 52));

        JPanel colTotal = new JPanel(new BorderLayout(0, 3));
        colTotal.setOpaque(false);
        colTotal.add(jLabel4, BorderLayout.NORTH);
        colTotal.add(txtKuotaTotal, BorderLayout.CENTER);

        JPanel colSisa = new JPanel(new BorderLayout(0, 3));
        colSisa.setOpaque(false);
        colSisa.add(jLabel8, BorderLayout.NORTH);
        colSisa.add(txtSisaKuota, BorderLayout.CENTER);

        row5.add(colTotal);
        row5.add(colSisa);

        // Kotak status mode aktif & bar keterisian kuota (#EBE8E0)
        JPanel statusBox = new JPanel();
        statusBox.setBackground(UiTheme.SURFACE_SUBTLE);
        statusBox.setAlignmentX(Component.LEFT_ALIGNMENT);
        statusBox.setLayout(new BoxLayout(statusBox, BoxLayout.Y_AXIS));
        statusBox.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UiTheme.BORDER),
                new EmptyBorder(9, 12, 10, 12)
        ));

        JLabel lblModeKey = new JLabel("Status Form");
        lblModeKey.setFont(UiTheme.fontBody(12f));
        lblModeKey.setForeground(UiTheme.MUTED);

        JLabel lblModeVal = new JLabel("MODE TAMBAH");
        lblModeVal.setFont(UiTheme.fontMonoBold(10.5f));
        lblModeVal.setForeground(UiTheme.TEXT);
        lblModeVal.setOpaque(true);
        lblModeVal.setBackground(UiTheme.SURFACE);
        lblModeVal.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UiTheme.BORDER),
                new EmptyBorder(2, 7, 2, 7)
        ));

        JPanel modeRow = new JPanel(new BorderLayout());
        modeRow.setOpaque(false);
        modeRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 22));
        modeRow.add(lblModeKey, BorderLayout.WEST);
        modeRow.add(lblModeVal, BorderLayout.EAST);

        JLabel lblSesiKey = new JLabel("Sesi Terpilih");
        lblSesiKey.setFont(UiTheme.fontBody(12f));
        lblSesiKey.setForeground(UiTheme.MUTED);

        JLabel lblSesiVal = new JLabel("-");
        lblSesiVal.setFont(UiTheme.fontMonoBold(11.5f));
        lblSesiVal.setForeground(UiTheme.TEXT);

        JPanel sesiRow = new JPanel(new BorderLayout());
        sesiRow.setOpaque(false);
        sesiRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 22));
        sesiRow.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, UiTheme.BORDER),
                new EmptyBorder(6, 0, 0, 0)
        ));
        sesiRow.add(lblSesiKey, BorderLayout.WEST);
        sesiRow.add(lblSesiVal, BorderLayout.EAST);

        JLabel lblTerisi = new JLabel("Terisi 0 / 0");
        lblTerisi.setFont(UiTheme.fontMono(10.5f));
        lblTerisi.setForeground(UiTheme.MUTED);
        lblTerisi.setAlignmentX(Component.LEFT_ALIGNMENT);

        final double[] fillRatio = {0.0};
        final boolean[] isFull = {false};
        JPanel quotaBar = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.setColor(UiTheme.BORDER);
                g.fillRect(0, 0, getWidth(), getHeight());
                if (fillRatio[0] > 0) {
                    int fillW = (int) Math.round(getWidth() * Math.min(1.0, fillRatio[0]));
                    g.setColor(isFull[0] ? UiTheme.DANGER : UiTheme.HEADER);
                    g.fillRect(0, 0, fillW, getHeight());
                }
            }
        };
        quotaBar.setOpaque(false);
        quotaBar.setPreferredSize(new Dimension(200, 4));
        quotaBar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 4));
        quotaBar.setMinimumSize(new Dimension(100, 4));
        quotaBar.setAlignmentX(Component.LEFT_ALIGNMENT);

        statusBox.add(modeRow);
        statusBox.add(Box.createVerticalStrut(6));
        statusBox.add(sesiRow);
        statusBox.add(Box.createVerticalStrut(6));
        statusBox.add(lblTerisi);
        statusBox.add(Box.createVerticalStrut(4));
        statusBox.add(quotaBar);

        JPanel formFields = new JPanel();
        formFields.setOpaque(false);
        formFields.setLayout(new BoxLayout(formFields, BoxLayout.Y_AXIS));
        formFields.add(cardHeader);
        formFields.add(Box.createVerticalStrut(11));
        formFields.add(row1);
        formFields.add(Box.createVerticalStrut(8));
        formFields.add(jLabel3);
        formFields.add(Box.createVerticalStrut(3));
        formFields.add(txtJudulSesi);
        formFields.add(Box.createVerticalStrut(8));
        formFields.add(jLabel5);
        formFields.add(Box.createVerticalStrut(3));
        formFields.add(cmbSumberSesi);
        formFields.add(Box.createVerticalStrut(8));
        formFields.add(jLabel7);
        formFields.add(Box.createVerticalStrut(3));
        formFields.add(txtHargaDasar);
        formFields.add(Box.createVerticalStrut(8));
        formFields.add(row5);
        formFields.add(Box.createVerticalStrut(12));
        formFields.add(statusBox);

        // Baris tombol bawah kartu form
        btnSimpanSesi.setText("Simpan");
        UiTheme.primaryButton(btnSimpanSesi);

        btnResetSesi.setText("Reset");
        UiTheme.secondaryButton(btnResetSesi);

        JPanel formBtnRow = new JPanel(new BorderLayout(8, 0));
        formBtnRow.setOpaque(false);
        formBtnRow.setPreferredSize(new Dimension(300, 36));
        formBtnRow.add(btnSimpanSesi, BorderLayout.CENTER);
        formBtnRow.add(btnResetSesi, BorderLayout.EAST);

        JPanel formCard = new JPanel(new BorderLayout(0, 12));
        formCard.setBackground(UiTheme.SURFACE);
        formCard.setPreferredSize(new Dimension(340, 0));
        formCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UiTheme.BORDER),
                new EmptyBorder(16, 20, 16, 20)
        ));
        formCard.add(formFields, BorderLayout.NORTH);
        formCard.add(formBtnRow, BorderLayout.SOUTH);

        // 3. KARTU TABEL KANAN (urutan kolom asli tetap dipertahankan!)
        UiTheme.styleTable(tblSesiWorkshop);
        tblSesiWorkshop.setRowHeight(42);
        tblSesiWorkshop.setBackground(UiTheme.SURFACE);

        TableColumnModel cols = tblSesiWorkshop.getColumnModel();
        configureCol(cols.getColumn(0), 72, 62, 92);    // ID
        configureCol(cols.getColumn(1), 156, 125, 220); // Sumber
        configureCol(cols.getColumn(2), 210, 150, 420); // Judul Sesi
        configureCol(cols.getColumn(3), 96, 90, 118);   // Tanggal
        configureCol(cols.getColumn(4), 104, 94, 130);  // Harga Dasar
        configureCol(cols.getColumn(5), 54, 50, 72);    // Kuota Total
        configureCol(cols.getColumn(6), 54, 50, 72);    // Sisa Kuota

        cols.getColumn(0).setCellRenderer(makeSessionCellRenderer(SwingConstants.LEFT, true, UiTheme.MUTED, false));
        cols.getColumn(1).setCellRenderer(makeSessionCellRenderer(SwingConstants.LEFT, false, UiTheme.MUTED, false));
        cols.getColumn(2).setCellRenderer(makeSessionCellRenderer(SwingConstants.LEFT, false, UiTheme.TEXT, false));
        cols.getColumn(3).setCellRenderer(makeSessionCellRenderer(SwingConstants.CENTER, true, UiTheme.MUTED, false));
        cols.getColumn(4).setCellRenderer(makeSessionCellRenderer(SwingConstants.RIGHT, true, UiTheme.TEXT, true));
        cols.getColumn(5).setCellRenderer(makeSessionCellRenderer(SwingConstants.CENTER, true, UiTheme.TEXT, false));
        cols.getColumn(6).setCellRenderer(makeSisaKuotaRenderer());

        String[] headerTitles = {"ID", "SUMBER", "JUDUL SESI", "JADWAL", "HARGA DASAR", "TOTAL", "SISA"};
        JTableHeader th = tblSesiWorkshop.getTableHeader();
        th.setDefaultRenderer((table, value, isSelected, hasFocus, row, column) -> {
            String title = (column >= 0 && column < headerTitles.length)
                    ? headerTitles[column]
                    : (value == null ? "" : value.toString().toUpperCase(Locale.ROOT));
            JLabel lbl = new JLabel(title);
            lbl.setOpaque(true);
            lbl.setBackground(UiTheme.HEADER);
            lbl.setForeground(UiTheme.SIDEBAR_TEXT);
            lbl.setFont(UiTheme.fontMonoBold(10.5f));
            int align = switch (column) {
                case 3, 5, 6 -> SwingConstants.CENTER;
                case 4 -> SwingConstants.RIGHT;
                default -> SwingConstants.LEFT;
            };
            lbl.setHorizontalAlignment(align);
            int pad = (column == 5 || column == 6) ? 6 : 12;
            lbl.setBorder(new EmptyBorder(0, pad, 0, pad));
            return lbl;
        });

        jScrollPane1.setBorder(BorderFactory.createEmptyBorder());
        jScrollPane1.setBackground(UiTheme.SURFACE);
        jScrollPane1.getViewport().setBackground(UiTheme.SURFACE);
        JPanel corner = new JPanel();
        corner.setBackground(UiTheme.HEADER);
        jScrollPane1.setCorner(ScrollPaneConstants.UPPER_RIGHT_CORNER, corner);

        // Strip bawah tabel (penghitung baris + tombol Ubah & Kembali)
        JPanel tableFooter = new JPanel(new BorderLayout(12, 0));
        tableFooter.setBackground(UiTheme.BACKGROUND);
        tableFooter.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, UiTheme.BORDER),
                new EmptyBorder(10, 16, 10, 16)
        ));

        JLabel lblRowCount = new JLabel("0 BARIS DITAMPILKAN");
        lblRowCount.setFont(UiTheme.fontMono(11f));
        lblRowCount.setForeground(UiTheme.MUTED);

        JPanel tableActions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        tableActions.setOpaque(false);

        styleActionButton(btnUbahSesi, "Ubah");
        styleActionButton(btnKembali, "Kembali");

        tableActions.add(btnUbahSesi);
        tableActions.add(btnKembali);

        tableFooter.add(lblRowCount, BorderLayout.WEST);
        tableFooter.add(tableActions, BorderLayout.EAST);

        JPanel tableCard = new JPanel(new BorderLayout());
        tableCard.setBackground(UiTheme.SURFACE);
        tableCard.setBorder(BorderFactory.createLineBorder(UiTheme.BORDER));
        tableCard.add(jScrollPane1, BorderLayout.CENTER);
        tableCard.add(tableFooter, BorderLayout.SOUTH);

        // Sinkronkan jumlah baris & kotak status secara dinamis
        tblSesiWorkshop.getModel().addTableModelListener(e ->
                lblRowCount.setText(tblSesiWorkshop.getRowCount() + " BARIS DITAMPILKAN"));
        tblSesiWorkshop.getSelectionModel().addListSelectionListener(e -> {
            if (e.getValueIsAdjusting()) {
                return;
            }
            int row = tblSesiWorkshop.getSelectedRow();
            if (row >= 0 && tblSesiWorkshop.getValueAt(row, 0) != null) {
                lblModeVal.setText("MODE EDIT");
                lblModeVal.setForeground(UiTheme.PRIMARY_TEXT);
                lblModeVal.setBackground(UiTheme.PRIMARY_TINT);
                lblModeVal.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(UiTheme.PRIMARY),
                        new EmptyBorder(2, 7, 2, 7)
                ));
                lblSesiVal.setText(tblSesiWorkshop.getValueAt(row, 0).toString());

                int total = parseIntSafe(tblSesiWorkshop.getValueAt(row, 5));
                int sisa = parseIntSafe(tblSesiWorkshop.getValueAt(row, 6));
                int terisi = Math.max(0, total - sisa);
                lblTerisi.setText("Terisi " + terisi + " / " + total);
                fillRatio[0] = (total > 0) ? ((double) terisi / total) : 0.0;
                isFull[0] = (total > 0 && sisa <= 0);
            } else {
                lblModeVal.setText("MODE TAMBAH");
                lblModeVal.setForeground(UiTheme.TEXT);
                lblModeVal.setBackground(UiTheme.SURFACE);
                lblModeVal.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(UiTheme.BORDER),
                        new EmptyBorder(2, 7, 2, 7)
                ));
                lblSesiVal.setText("-");
                lblTerisi.setText("Terisi 0 / 0");
                fillRatio[0] = 0.0;
                isFull[0] = false;
            }
            quotaBar.repaint();
        });

        // 4. RAKIT LAYOUT UTAMA (tinggi kedua kartu sejajar penuh)
        JPanel workspace = new JPanel(new BorderLayout(16, 0));
        workspace.setBackground(UiTheme.BACKGROUND);
        workspace.setBorder(new EmptyBorder(18, 20, 18, 20));
        workspace.add(formCard, BorderLayout.WEST);
        workspace.add(tableCard, BorderLayout.CENTER);

        Container content = getContentPane();
        content.removeAll();
        content.setLayout(new BorderLayout());
        content.setBackground(UiTheme.BACKGROUND);
        content.add(header, BorderLayout.NORTH);
        content.add(workspace, BorderLayout.CENTER);

        setTitle("Data Sesi Workshop — EventWorkshopApp");
        setMinimumSize(new Dimension(1020, 630));
        setSize(1160, 665);
        content.revalidate();
        content.repaint();
    }

    private void styleFieldLabel(JLabel label, String text) {
        label.setText(text);
        label.setFont(UiTheme.fontHeading(12f));
        label.setForeground(UiTheme.TEXT);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    private void styleEditableInput(JTextField field, String style, boolean mono, String placeholder) {
        field.putClientProperty(FlatClientProperties.STYLE, style);
        field.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, placeholder);
        field.setFont(mono ? UiTheme.fontMono(12f) : UiTheme.fontBody(12.5f));
        field.setMargin(new Insets(4, 10, 4, 10));
        field.setPreferredSize(new Dimension(100, 33));
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 33));
        field.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    private void styleReadOnlyInput(JTextField field, String style, String placeholder) {
        field.setEditable(false);
        field.putClientProperty(FlatClientProperties.STYLE, style);
        field.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, placeholder);
        field.setFont(UiTheme.fontMono(12f));
        field.setMargin(new Insets(4, 10, 4, 10));
        field.setPreferredSize(new Dimension(100, 33));
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 33));
        field.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    private void styleActionButton(JButton button, String text) {
        button.setText(text);
        button.setFont(UiTheme.fontBody(12.5f));
        button.setMargin(new Insets(6, 14, 6, 14));
        button.setFocusPainted(false);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.putClientProperty(FlatClientProperties.STYLE,
                "arc: 4; borderWidth: 1; focusWidth: 1"
                + "; background: #FFFFFF; foreground: #181816"
                + "; borderColor: #D5D1C8; hoverBorderColor: #181816"
                + "; focusedBorderColor: #181816"
                + "; hoverBackground: #EBE8E0; pressedBackground: #DFDCD2");
    }

    private void configureCol(TableColumn col, int pref, int min, int max) {
        col.setPreferredWidth(pref);
        col.setMinWidth(min);
        col.setMaxWidth(max);
    }

    private int parseIntSafe(Object value) {
        if (value == null) {
            return 0;
        }
        try {
            return Integer.parseInt(value.toString().trim());
        } catch (NumberFormatException ex) {
            return 0;
        }
    }

    private String formatRupiah(Object value) {
        if (value == null) {
            return "";
        }
        String raw = value.toString().trim();
        if (raw.isEmpty()) {
            return "";
        }
        try {
            BigDecimal bd = new BigDecimal(raw);
            DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.of("id", "ID"));
            symbols.setGroupingSeparator('.');
            symbols.setDecimalSeparator(',');
            DecimalFormat df = new DecimalFormat("#,##0", symbols);
            return "Rp " + df.format(bd);
        } catch (NumberFormatException ex) {
            return raw;
        }
    }

    private DefaultTableCellRenderer makeSessionCellRenderer(int align, boolean mono, Color normalFg, boolean rupiah) {
        return new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Object display = rupiah ? formatRupiah(value) : (value == null ? "" : value);
                JLabel lbl = (JLabel) super.getTableCellRendererComponent(
                        table, display, isSelected, false, row, column);
                lbl.setHorizontalAlignment(align);
                if (mono) {
                    lbl.setFont((isSelected && (column == 0 || column == 4 || column == 5))
                            ? UiTheme.fontMonoBold(11.5f) : UiTheme.fontMono(11.5f));
                } else {
                    lbl.setFont(column == 2
                            ? UiTheme.fontHeading(12.5f) : UiTheme.fontBody(12f));
                }
                lbl.setForeground(isSelected ? UiTheme.TEXT : normalFg);
                lbl.setBackground(isSelected ? UiTheme.PRIMARY_TINT : UiTheme.SURFACE);

                int pad = (column == 5) ? 6 : 12;
                if (column == 0 && isSelected) {
                    lbl.setBorder(BorderFactory.createCompoundBorder(
                            BorderFactory.createMatteBorder(0, 3, 0, 0, UiTheme.PRIMARY),
                            new EmptyBorder(0, 9, 0, pad)));
                } else {
                    lbl.setBorder(new EmptyBorder(0, pad, 0, pad));
                }
                return lbl;
            }
        };
    }

    private DefaultTableCellRenderer makeSisaKuotaRenderer() {
        return new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                JPanel cell = new JPanel(new GridBagLayout());
                cell.setOpaque(true);
                cell.setBackground(isSelected ? UiTheme.PRIMARY_TINT : UiTheme.SURFACE);

                String text = value == null ? "" : value.toString().trim();
                if (text.isEmpty()) {
                    return cell;
                }

                int sisa = parseIntSafe(value);
                if (sisa <= 0) {
                    JLabel zero = new JLabel(text);
                    zero.setFont(UiTheme.fontMonoBold(11.5f));
                    zero.setForeground(UiTheme.DANGER);
                    zero.setBorder(BorderFactory.createCompoundBorder(
                            BorderFactory.createLineBorder(UiTheme.DANGER),
                            new EmptyBorder(1, 6, 1, 6)
                    ));
                    cell.add(zero);
                } else {
                    JLabel num = new JLabel(text);
                    num.setFont(isSelected ? UiTheme.fontMonoBold(11.5f) : UiTheme.fontMono(11.5f));
                    num.setForeground(UiTheme.TEXT);
                    cell.add(num);
                }
                return cell;
            }
        };
    }
    
    private void proses(boolean ubah) {
        try {
            String id = txtIdSesi.getText();
            String judul = txtJudulSesi.getText().trim();
            double harga = Double.parseDouble(txtHargaDasar.getText().trim());
            int kuota = Integer.parseInt(txtKuotaTotal.getText().trim());
            var jadwal = java.sql.Date.valueOf(txtTanggalSesi.getText().trim());
            if (judul.isEmpty() || harga < 0 || kuota < 1 || (ubah && id.isEmpty())) {
                throw new IllegalArgumentException();
            }
            var s = new com.mycompany.eventworkshopapp.model.SesiWorkshop(id, judul,
                    cmbSumberSesi.getSelectedItem().toString(), jadwal, harga, kuota, 0);
            var dao = new com.mycompany.eventworkshopapp.dao.SesiWorkshopDAO();
            if (!ubah) {
                dao.tambah(s);
            } else if (!dao.ubah(s)) {
                javax.swing.JOptionPane.showMessageDialog(this, "Kuota lebih kecil dari jumlah yang sudah terdaftar.");
                return;
            }
            btnResetSesi.doClick();
            tampilData();
        } catch (IllegalArgumentException ex) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Cek isian: judul wajib, harga dan kuota angka, tanggal YYYY-MM-DD. Untuk Ubah, pilih baris dulu.");
        } catch (java.sql.SQLException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, "Gagal: " + ex.getMessage());
        }
    }

    private void tampilData() {
        var model = (javax.swing.table.DefaultTableModel) tblSesiWorkshop.getModel();
        model.setRowCount(0);
        try {
            for (var s : new com.mycompany.eventworkshopapp.dao.SesiWorkshopDAO().ambilSemua()) {
                model.addRow(new Object[]{s.idSesi(), s.sumber(), s.judul(), s.jadwal(),
                    java.math.BigDecimal.valueOf(s.hargaDasar()).toPlainString(), s.kuotaTotal(), s.sisaKuota()});
            }
        } catch (java.sql.SQLException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, "Gagal memuat: " + ex.getMessage());
        }
    }

    private void isiForm() {
        int b = tblSesiWorkshop.getSelectedRow();
        if (b < 0) return;
        javax.swing.JTextField[] kolom = {txtIdSesi, null, txtJudulSesi, txtTanggalSesi,
            txtHargaDasar, txtKuotaTotal, txtSisaKuota};
        for (int i = 0; i < kolom.length; i++) {
            if (kolom[i] != null) kolom[i].setText(tblSesiWorkshop.getValueAt(b, i).toString());
        }
        cmbSumberSesi.setSelectedItem(tblSesiWorkshop.getValueAt(b, 1));
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtIdSesi = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtJudulSesi = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtKuotaTotal = new javax.swing.JTextField();
        btnSimpanSesi = new javax.swing.JButton();
        cmbSumberSesi = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        txtTanggalSesi = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        txtHargaDasar = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        txtSisaKuota = new javax.swing.JTextField();
        btnUbahSesi = new javax.swing.JButton();
        btnResetSesi = new javax.swing.JButton();
        btnKembali = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblSesiWorkshop = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("DATA SESI WORKSHOP");

        jLabel2.setText("Kode Sesi");

        txtIdSesi.setEditable(false);
        txtIdSesi.addActionListener(this::txtIdSesiActionPerformed);

        jLabel3.setText("Nama / Judul Sesi");

        txtJudulSesi.addActionListener(this::txtJudulSesiActionPerformed);

        jLabel4.setText("Kuota Maksimal");

        btnSimpanSesi.setText("Simpan Data Sesi");
        btnSimpanSesi.addActionListener(this::btnSimpanSesiActionPerformed);

        cmbSumberSesi.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel5.setText("Instruktur / Fasilitas");

        jLabel6.setText("Tanggal Sesi (YYYY-MM-DD)");

        jLabel7.setText("Harga Dasar");

        jLabel8.setText("Sisa Kuota");

        txtSisaKuota.setEditable(false);

        btnUbahSesi.setText("Ubah");
        btnUbahSesi.addActionListener(this::btnUbahSesiActionPerformed);

        btnResetSesi.setText("Reset");
        btnResetSesi.addActionListener(this::btnResetSesiActionPerformed);

        btnKembali.setText("Kembali");
        btnKembali.addActionListener(this::btnKembaliActionPerformed);

        tblSesiWorkshop.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Sumber", "Judul Sesi", "Tanggal", "Harga Dasar", "Kuota Total", "Sisa Kuota"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblSesiWorkshop);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(97, 97, 97)
                        .addComponent(jLabel8))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(89, 89, 89)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 554, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtSisaKuota, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(txtIdSesi, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3)
                            .addComponent(txtJudulSesi, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4)
                            .addComponent(txtKuotaTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnSimpanSesi))
                        .addGap(4, 4, 4)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(38, 38, 38)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(cmbSumberSesi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jLabel5)
                                            .addComponent(jLabel6)
                                            .addComponent(txtTanggalSesi, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel7)
                                            .addComponent(txtHargaDasar, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(btnUbahSesi)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnResetSesi)
                                .addGap(467, 467, 467)
                                .addComponent(btnKembali)
                                .addContainerGap())))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jLabel5))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtIdSesi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbSumberSesi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jLabel6))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtJudulSesi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtTanggalSesi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(jLabel7))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtKuotaTotal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtHargaDasar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtSisaKuota, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSimpanSesi)
                    .addComponent(btnUbahSesi)
                    .addComponent(btnResetSesi)
                    .addComponent(btnKembali))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnSimpanSesiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanSesiActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnSimpanSesiActionPerformed

    private void txtIdSesiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIdSesiActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtIdSesiActionPerformed

    private void txtJudulSesiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtJudulSesiActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtJudulSesiActionPerformed

    private void btnUbahSesiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUbahSesiActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnUbahSesiActionPerformed

    private void btnKembaliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKembaliActionPerformed
        this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_btnKembaliActionPerformed

    private void btnResetSesiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResetSesiActionPerformed
      txtIdSesi.setText("");
      txtJudulSesi.setText("");
      txtTanggalSesi.setText("");
      txtKuotaTotal.setText("");
      txtHargaDasar.setText("");
      txtSisaKuota.setText("");
      cmbSumberSesi.setSelectedIndex(0);
      tblSesiWorkshop.clearSelection();  // TODO add your handling code here:
    }//GEN-LAST:event_btnResetSesiActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        com.formdev.flatlaf.FlatLightLaf.setup();
        UiTheme.install();

        java.awt.EventQueue.invokeLater(() -> {
            FormSesiWorkshop form = new FormSesiWorkshop();
            form.setLocationRelativeTo(null);
            form.setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnKembali;
    private javax.swing.JButton btnResetSesi;
    private javax.swing.JButton btnSimpanSesi;
    private javax.swing.JButton btnUbahSesi;
    private javax.swing.JComboBox<String> cmbSumberSesi;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblSesiWorkshop;
    private javax.swing.JTextField txtHargaDasar;
    private javax.swing.JTextField txtIdSesi;
    private javax.swing.JTextField txtJudulSesi;
    private javax.swing.JTextField txtKuotaTotal;
    private javax.swing.JTextField txtSisaKuota;
    private javax.swing.JTextField txtTanggalSesi;
    // End of variables declaration//GEN-END:variables
}
