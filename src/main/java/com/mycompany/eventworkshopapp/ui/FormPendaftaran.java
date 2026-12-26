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
import java.awt.GridBagLayout;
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
public class FormPendaftaran extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FormPendaftaran.class.getName());

    /**
     * Creates new form FormPendaftaran
     */
    public FormPendaftaran() {
        initComponents();
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        cmbStatusDaftar.setEnabled(false);
        applyTheme();
        btnHitungDaftar.addActionListener(e -> daftar());
        btnBatalDaftar.addActionListener(e -> batal());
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

        jLabel1.setText("Pendaftaran Sesi");
        jLabel1.setFont(UiTheme.fontHeading(14.5f));
        jLabel1.setForeground(UiTheme.SIDEBAR_TEXT);

        breadcrumb.add(lblApp);
        breadcrumb.add(lblSlash);
        breadcrumb.add(jLabel1);

        JLabel lblIndex = new JLabel("03 / TRANSAKSI");
        lblIndex.setFont(UiTheme.fontMonoBold(11.5f));
        lblIndex.setForeground(UiTheme.PRIMARY);

        header.add(breadcrumb, BorderLayout.WEST);
        header.add(lblIndex, BorderLayout.EAST);

        // 2. KARTU FORM KIRI (330px)
        JPanel cardHeader = new JPanel(new BorderLayout());
        cardHeader.setOpaque(false);
        cardHeader.setAlignmentX(Component.LEFT_ALIGNMENT);
        cardHeader.setMaximumSize(new Dimension(Integer.MAX_VALUE, 28));
        cardHeader.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, UiTheme.BORDER),
                new EmptyBorder(0, 0, 9, 0)
        ));

        JLabel lblCardTitle = new JLabel("Input Pendaftaran");
        lblCardTitle.setFont(UiTheme.fontHeading(14f));
        lblCardTitle.setForeground(UiTheme.TEXT);

        JLabel lblFormCode = new JLabel("FORM-03");
        lblFormCode.setFont(UiTheme.fontMono(11f));
        lblFormCode.setForeground(UiTheme.MUTED);

        cardHeader.add(lblCardTitle, BorderLayout.WEST);
        cardHeader.add(lblFormCode, BorderLayout.EAST);

        String editableStyle = "arc: 4; borderWidth: 1; focusWidth: 1"
                + "; borderColor: #D5D1C8; focusedBorderColor: #FF4F00"
                + "; background: #FFFFFF; foreground: #181816";
        String readonlyStyle = "arc: 4; borderWidth: 1; focusWidth: 0"
                + "; borderColor: #D5D1C8; focusedBorderColor: #D5D1C8"
                + "; background: #FFFFFF; foreground: #181816";

        styleFieldLabel(jLabel2, "Nama Peserta");
        styleEditableInput(txtNamaPeserta, editableStyle, false, "Masukkan nama peserta");

        styleFieldLabel(jLabel3, "Kode / Pilihan Sesi");
        styleEditableInput(txtKodeSesi, editableStyle, true, "Contoh: WS-001");

        styleFieldLabel(jLabel7, "Jumlah Tiket");
        styleEditableInput(txtJumlahTiket, editableStyle, true, "1");

        // Kotak ringkasan abu hangat (#EBE8E0) berisi field read-only asli
        JPanel summaryBox = new JPanel();
        summaryBox.setBackground(UiTheme.SURFACE_SUBTLE);
        summaryBox.setAlignmentX(Component.LEFT_ALIGNMENT);
        summaryBox.setLayout(new BoxLayout(summaryBox, BoxLayout.Y_AXIS));
        summaryBox.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UiTheme.BORDER),
                new EmptyBorder(10, 12, 10, 12)
        ));

        jLabel4.setText("Sisa Kuota");
        jLabel4.setFont(UiTheme.fontBody(12f));
        jLabel4.setForeground(UiTheme.MUTED);
        styleSummaryReadOnly(txtSisaKuota, readonlyStyle, "-");

        JPanel sisaRow = new JPanel(new BorderLayout(8, 0));
        sisaRow.setOpaque(false);
        sisaRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 28));
        sisaRow.add(jLabel4, BorderLayout.WEST);
        sisaRow.add(txtSisaKuota, BorderLayout.EAST);

        jLabel5.setText("Total Tagihan");
        jLabel5.setFont(UiTheme.fontBody(12f));
        jLabel5.setForeground(UiTheme.MUTED);
        styleSummaryReadOnly(txtTotalTagihan, readonlyStyle, "Rp 0");

        JPanel tagihanRow = new JPanel(new BorderLayout(8, 0));
        tagihanRow.setOpaque(false);
        tagihanRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 28));
        tagihanRow.add(jLabel5, BorderLayout.WEST);
        tagihanRow.add(txtTotalTagihan, BorderLayout.EAST);

        jLabel6.setText("Status");
        jLabel6.setFont(UiTheme.fontBody(12f));
        jLabel6.setForeground(UiTheme.MUTED);

        cmbStatusDaftar.setFont(UiTheme.fontMonoBold(10.5f));
        cmbStatusDaftar.setPreferredSize(new Dimension(145, 26));
        cmbStatusDaftar.putClientProperty(FlatClientProperties.STYLE,
                "arc: 4; borderWidth: 1; borderColor: #D5D1C8"
                + "; background: #FFFFFF; disabledBackground: #FFFFFF"
                + "; foreground: #181816; buttonBackground: #FFFFFF");

        JPanel statusRow = new JPanel(new BorderLayout(8, 0));
        statusRow.setOpaque(false);
        statusRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        statusRow.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, UiTheme.BORDER),
                new EmptyBorder(6, 0, 0, 0)
        ));
        statusRow.add(jLabel6, BorderLayout.WEST);
        statusRow.add(cmbStatusDaftar, BorderLayout.EAST);

        summaryBox.add(sisaRow);
        summaryBox.add(Box.createVerticalStrut(6));
        summaryBox.add(tagihanRow);
        summaryBox.add(Box.createVerticalStrut(8));
        summaryBox.add(statusRow);

        JPanel formFields = new JPanel();
        formFields.setOpaque(false);
        formFields.setLayout(new BoxLayout(formFields, BoxLayout.Y_AXIS));
        formFields.add(cardHeader);
        formFields.add(Box.createVerticalStrut(14));
        formFields.add(jLabel2);
        formFields.add(Box.createVerticalStrut(4));
        formFields.add(txtNamaPeserta);
        formFields.add(Box.createVerticalStrut(12));
        formFields.add(jLabel3);
        formFields.add(Box.createVerticalStrut(4));
        formFields.add(txtKodeSesi);
        formFields.add(Box.createVerticalStrut(12));
        formFields.add(jLabel7);
        formFields.add(Box.createVerticalStrut(4));
        formFields.add(txtJumlahTiket);
        formFields.add(Box.createVerticalStrut(16));
        formFields.add(summaryBox);

        // Baris tombol bawah kartu form
        btnHitungDaftar.setText("Daftar");
        UiTheme.primaryButton(btnHitungDaftar);

        btnreset.setText("Bersihkan");
        UiTheme.secondaryButton(btnreset);

        JPanel formBtnRow = new JPanel(new BorderLayout(8, 0));
        formBtnRow.setOpaque(false);
        formBtnRow.setPreferredSize(new Dimension(290, 36));
        formBtnRow.add(btnHitungDaftar, BorderLayout.CENTER);
        formBtnRow.add(btnreset, BorderLayout.EAST);

        JPanel formCard = new JPanel(new BorderLayout(0, 14));
        formCard.setBackground(UiTheme.SURFACE);
        formCard.setPreferredSize(new Dimension(330, 0));
        formCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UiTheme.BORDER),
                new EmptyBorder(16, 20, 16, 20)
        ));
        formCard.add(formFields, BorderLayout.NORTH);
        formCard.add(formBtnRow, BorderLayout.SOUTH);

        // 3. KARTU TABEL KANAN (6 kolom asli)
        UiTheme.styleTable(tblPendaftaran);
        tblPendaftaran.setRowHeight(42);
        tblPendaftaran.setBackground(UiTheme.SURFACE);

        TableColumnModel cols = tblPendaftaran.getColumnModel();
        configureCol(cols.getColumn(0), 72, 60, 90);    // ID Daftar
        configureCol(cols.getColumn(1), 175, 130, 260); // Peserta
        configureCol(cols.getColumn(2), 185, 130, 320); // Sesi
        configureCol(cols.getColumn(3), 76, 66, 96);    // Jumlah Tiket
        configureCol(cols.getColumn(4), 118, 100, 145); // Total Tagihan
        configureCol(cols.getColumn(5), 146, 130, 175); // Status

        cols.getColumn(0).setCellRenderer(makeCellRenderer(SwingConstants.CENTER, true, UiTheme.MUTED, false));
        cols.getColumn(1).setCellRenderer(makeCellRenderer(SwingConstants.LEFT, false, UiTheme.TEXT, false));
        cols.getColumn(2).setCellRenderer(makeCellRenderer(SwingConstants.LEFT, false, UiTheme.MUTED, false));
        cols.getColumn(3).setCellRenderer(makeCellRenderer(SwingConstants.CENTER, true, UiTheme.TEXT, false));
        cols.getColumn(4).setCellRenderer(makeCellRenderer(SwingConstants.RIGHT, true, UiTheme.TEXT, true));
        cols.getColumn(5).setCellRenderer(makeStatusBadgeRenderer());

        String[] headerTitles = {"ID", "PESERTA", "SESI", "TIKET", "TOTAL TAGIHAN", "STATUS"};
        JTableHeader th = tblPendaftaran.getTableHeader();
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
                case 0, 3, 5 -> SwingConstants.CENTER;
                case 4 -> SwingConstants.RIGHT;
                default -> SwingConstants.LEFT;
            };
            lbl.setHorizontalAlignment(align);
            lbl.setBorder(new EmptyBorder(0, 12, 0, 12));
            return lbl;
        });

        jScrollPane1.setBorder(BorderFactory.createEmptyBorder());
        jScrollPane1.setBackground(UiTheme.SURFACE);
        jScrollPane1.getViewport().setBackground(UiTheme.SURFACE);
        JPanel corner = new JPanel();
        corner.setBackground(UiTheme.HEADER);
        jScrollPane1.setCorner(ScrollPaneConstants.UPPER_RIGHT_CORNER, corner);

        // Strip bawah tabel (penghitung baris + tombol Batalkan & Kembali)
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

        styleActionButton(btnBatalDaftar, "Batalkan", "#FFFFFF", "#991B1B", "#991B1B", "#FEF2F2", "#FEE2E2");
        styleActionButton(btnKembali, "Kembali", "#FFFFFF", "#181816", "#D5D1C8", "#EBE8E0", "#DFDCD2");

        tableActions.add(btnBatalDaftar);
        tableActions.add(btnKembali);

        tableFooter.add(lblRowCount, BorderLayout.WEST);
        tableFooter.add(tableActions, BorderLayout.EAST);

        JPanel tableCard = new JPanel(new BorderLayout());
        tableCard.setBackground(UiTheme.SURFACE);
        tableCard.setBorder(BorderFactory.createLineBorder(UiTheme.BORDER));
        tableCard.add(jScrollPane1, BorderLayout.CENTER);
        tableCard.add(tableFooter, BorderLayout.SOUTH);

        // Sinkronkan jumlah baris & ringkasan kanan-bawah saat baris dipilih
        tblPendaftaran.getModel().addTableModelListener(e ->
                lblRowCount.setText(tblPendaftaran.getRowCount() + " BARIS DITAMPILKAN"));
        tblPendaftaran.getSelectionModel().addListSelectionListener(e -> {
            if (e.getValueIsAdjusting()) {
                return;
            }
            int row = tblPendaftaran.getSelectedRow();
            if (row >= 0) {
                Object totalVal = tblPendaftaran.getValueAt(row, 4);
                Object statusVal = tblPendaftaran.getValueAt(row, 5);
                txtTotalTagihan.setText(totalVal == null ? "" : formatRupiah(totalVal));
                if (statusVal != null) {
                    cmbStatusDaftar.setSelectedItem(statusVal.toString());
                }
            }
        });

        // 4. RAKIT LAYOUT UTAMA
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

        setTitle("Pendaftaran Sesi — EventWorkshopApp");
        setMinimumSize(new Dimension(980, 560));
        setSize(1120, 620);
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
        field.setMargin(new Insets(5, 10, 5, 10));
        field.setPreferredSize(new Dimension(260, 35));
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
        field.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    private void styleSummaryReadOnly(JTextField field, String style, String placeholder) {
        field.setEditable(false);
        field.setHorizontalAlignment(SwingConstants.RIGHT);
        field.putClientProperty(FlatClientProperties.STYLE, style);
        field.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, placeholder);
        field.setFont(UiTheme.fontMonoBold(11.5f));
        field.setMargin(new Insets(2, 8, 2, 8));
        field.setPreferredSize(new Dimension(130, 26));
    }

    private void styleActionButton(JButton button, String text, String bg, String fg,
            String border, String hoverBg, String pressedBg) {
        button.setText(text);
        button.setFont(UiTheme.fontBody(12.5f));
        button.setMargin(new Insets(6, 14, 6, 14));
        button.setFocusPainted(false);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.putClientProperty(FlatClientProperties.STYLE,
                "arc: 4; borderWidth: 1; focusWidth: 1"
                + "; background: " + bg
                + "; foreground: " + fg
                + "; borderColor: " + border
                + "; hoverBorderColor: " + fg
                + "; focusedBorderColor: " + fg
                + "; hoverBackground: " + hoverBg
                + "; pressedBackground: " + pressedBg);
    }

    private void configureCol(TableColumn col, int pref, int min, int max) {
        col.setPreferredWidth(pref);
        col.setMinWidth(min);
        col.setMaxWidth(max);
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

    private DefaultTableCellRenderer makeCellRenderer(int align, boolean mono, Color normalFg, boolean rupiah) {
        return new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Object display = rupiah ? formatRupiah(value) : (value == null ? "" : value);
                JLabel lbl = (JLabel) super.getTableCellRendererComponent(
                        table, display, isSelected, false, row, column);
                lbl.setHorizontalAlignment(align);
                if (mono) {
                    lbl.setFont((isSelected && (column == 0 || column == 4))
                            ? UiTheme.fontMonoBold(11.5f) : UiTheme.fontMono(11.5f));
                } else {
                    lbl.setFont(column == 1
                            ? UiTheme.fontHeading(12.5f) : UiTheme.fontBody(12f));
                }
                lbl.setForeground(isSelected ? UiTheme.TEXT : normalFg);
                lbl.setBackground(isSelected ? UiTheme.PRIMARY_TINT : UiTheme.SURFACE);
                if (column == 0 && isSelected) {
                    lbl.setBorder(BorderFactory.createCompoundBorder(
                            BorderFactory.createMatteBorder(0, 3, 0, 0, UiTheme.PRIMARY),
                            new EmptyBorder(0, 9, 0, 12)));
                } else {
                    lbl.setBorder(new EmptyBorder(0, 12, 0, 12));
                }
                return lbl;
            }
        };
    }

    private DefaultTableCellRenderer makeStatusBadgeRenderer() {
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

                String upper = text.toUpperCase(Locale.ROOT);
                Color bg;
                Color fg;
                Color bd;
                if ("LUNAS".equals(upper)) {
                    bg = UiTheme.SURFACE;
                    fg = Color.decode("#1B5E3A");
                    bd = Color.decode("#1B5E3A");
                } else if ("BATAL".equals(upper)) {
                    bg = UiTheme.SURFACE;
                    fg = UiTheme.DANGER;
                    bd = UiTheme.DANGER;
                } else {
                    bg = UiTheme.SURFACE_SUBTLE;
                    fg = UiTheme.TEXT;
                    bd = UiTheme.BORDER;
                }

                JLabel badge = new JLabel(upper);
                badge.setOpaque(true);
                badge.setBackground(bg);
                badge.setForeground(fg);
                badge.setFont(UiTheme.fontMonoBold(10.5f));
                badge.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(bd),
                        new EmptyBorder(2, 8, 2, 8)
                ));
                cell.add(badge);
                return cell;
            }
        };
    }
    
    private void daftar() {
        try {
            int jumlah = Integer.parseInt(txtJumlahTiket.getText().trim());
            if (jumlah < 1) throw new NumberFormatException();
            new com.mycompany.eventworkshopapp.dao.PendaftaranDAO().daftar(
                    txtNamaPeserta.getText().trim(), txtKodeSesi.getText().trim(), jumlah);
            btnreset.doClick();
            tampilData();
            javax.swing.JOptionPane.showMessageDialog(this, "Pendaftaran berhasil.");
        } catch (NumberFormatException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, "Jumlah tiket harus angka minimal 1.");
        } catch (Exception ex) {
            javax.swing.JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void batal() {
        int b = tblPendaftaran.getSelectedRow();
        if (b < 0) {
            javax.swing.JOptionPane.showMessageDialog(this, "Pilih data dulu.");
            return;
        }
        try {
            new com.mycompany.eventworkshopapp.dao.PendaftaranDAO()
                    .batal((Integer) tblPendaftaran.getValueAt(b, 0));
            tampilData();
        } catch (java.sql.SQLException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void tampilData() {
        var model = (javax.swing.table.DefaultTableModel) tblPendaftaran.getModel();
        model.setRowCount(0);
        try {
            for (Object[] baris : new com.mycompany.eventworkshopapp.dao.PendaftaranDAO().ambilSemua()) {
                model.addRow(baris);
            }
        } catch (java.sql.SQLException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, "Gagal memuat: " + ex.getMessage());
        }
    }
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLayeredPane1 = new javax.swing.JLayeredPane();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtNamaPeserta = new javax.swing.JTextField();
        txtKodeSesi = new javax.swing.JTextField();
        btnHitungDaftar = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        txtSisaKuota = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtTotalTagihan = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        cmbStatusDaftar = new javax.swing.JComboBox<>();
        btnKembali = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblPendaftaran = new javax.swing.JTable();
        jLabel7 = new javax.swing.JLabel();
        txtJumlahTiket = new javax.swing.JTextField();
        btnreset = new javax.swing.JButton();
        btnBatalDaftar = new javax.swing.JButton();

        javax.swing.GroupLayout jLayeredPane1Layout = new javax.swing.GroupLayout(jLayeredPane1);
        jLayeredPane1.setLayout(jLayeredPane1Layout);
        jLayeredPane1Layout.setHorizontalGroup(
            jLayeredPane1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jLayeredPane1Layout.setVerticalGroup(
            jLayeredPane1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("FORM PENDAFTARAN SESI");

        jLabel2.setBackground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Nama Peserta");

        jLabel3.setText("Kode / Pilihan Sesi");

        txtNamaPeserta.addActionListener(this::txtNamaPesertaActionPerformed);

        btnHitungDaftar.setText("Hitung Biaya & Daftar");

        jLabel4.setText("Sisa Kuota");

        txtSisaKuota.setEditable(false);
        txtSisaKuota.addActionListener(this::txtSisaKuotaActionPerformed);

        jLabel5.setText("Total Tagihan");

        txtTotalTagihan.setEditable(false);
        txtTotalTagihan.addActionListener(this::txtTotalTagihanActionPerformed);

        jLabel6.setText("Status");

        cmbStatusDaftar.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "MENUNGGU_BAYAR", "LUNAS", "BATAL" }));

        btnKembali.setText("Kembali");
        btnKembali.addActionListener(this::btnKembaliActionPerformed);

        tblPendaftaran.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "ID Daftar", "Peserta", "Sesi", "Jumlah Tiket", "Total Tagihan", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblPendaftaran);

        jLabel7.setText("Jumlah Tiket");

        txtJumlahTiket.addActionListener(this::txtJumlahTiketActionPerformed);

        btnreset.setText("Reset");
        btnreset.addActionListener(this::btnresetActionPerformed);

        btnBatalDaftar.setText("Batalkan");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnKembali)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnreset)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnBatalDaftar))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel4)
                            .addComponent(txtSisaKuota, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                .addComponent(txtKodeSesi, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(jLabel3))
                                            .addGap(155, 155, 155))
                                        .addGroup(layout.createSequentialGroup()
                                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                .addComponent(jLabel2)
                                                .addComponent(txtNamaPeserta, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(btnHitungDaftar)
                                        .addGap(107, 107, 107)))
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel5)
                                    .addComponent(jLabel6)
                                    .addComponent(txtTotalTagihan, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cmbStatusDaftar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(txtJumlahTiket, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel7))))
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 443, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(87, 87, 87)
                        .addComponent(jLabel1)))
                .addContainerGap(71, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(28, 28, 28)
                        .addComponent(jLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtTotalTagihan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(11, 11, 11)
                        .addComponent(jLabel6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cmbStatusDaftar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel2)
                        .addGap(5, 5, 5)
                        .addComponent(txtNamaPeserta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtKodeSesi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnHitungDaftar)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel4))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel7)
                        .addGap(3, 3, 3)
                        .addComponent(txtJumlahTiket, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtSisaKuota, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 53, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 295, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnKembali)
                    .addComponent(btnreset)
                    .addComponent(btnBatalDaftar))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtNamaPesertaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNamaPesertaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNamaPesertaActionPerformed

    private void txtTotalTagihanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTotalTagihanActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTotalTagihanActionPerformed

    private void btnKembaliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKembaliActionPerformed
        this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_btnKembaliActionPerformed

    private void txtJumlahTiketActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtJumlahTiketActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtJumlahTiketActionPerformed

    private void txtSisaKuotaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSisaKuotaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtSisaKuotaActionPerformed

    private void btnresetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnresetActionPerformed
                                         
        txtNamaPeserta.setText("");
        txtKodeSesi.setText("");
        txtJumlahTiket.setText("");
        txtTotalTagihan.setText("");
        txtSisaKuota.setText("");
        if (cmbStatusDaftar.getItemCount() > 0) {
            cmbStatusDaftar.setSelectedIndex(0);
        }
        tblPendaftaran.clearSelection();        // TODO add your handling code here:
    }//GEN-LAST:event_btnresetActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        com.formdev.flatlaf.FlatLightLaf.setup();
        UiTheme.install();

        java.awt.EventQueue.invokeLater(() -> {
            FormPendaftaran form = new FormPendaftaran();
            form.setLocationRelativeTo(null);
            form.setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBatalDaftar;
    private javax.swing.JButton btnHitungDaftar;
    private javax.swing.JButton btnKembali;
    private javax.swing.JButton btnreset;
    private javax.swing.JComboBox<String> cmbStatusDaftar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLayeredPane jLayeredPane1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblPendaftaran;
    private javax.swing.JTextField txtJumlahTiket;
    private javax.swing.JTextField txtKodeSesi;
    private javax.swing.JTextField txtNamaPeserta;
    private javax.swing.JTextField txtSisaKuota;
    private javax.swing.JTextField txtTotalTagihan;
    // End of variables declaration//GEN-END:variables
}
