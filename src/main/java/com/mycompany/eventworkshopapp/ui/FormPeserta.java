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
import java.util.Locale;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.ScrollPaneConstants;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableColumnModel;
/**
 *
 * @author lenovo
 */
public class FormPeserta extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FormPeserta.class.getName());

    /**
     * Creates new form FormPeserta
     */
    public FormPeserta() {
        initComponents();
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        applyTheme();
        Btnsimpanpeserta.addActionListener(e -> simpan());
        btnResetPeserta.addActionListener(e -> {
            reset();
            tblPeserta.clearSelection();
        });
        tampilData();
        btnUbahPeserta.addActionListener(e -> ubah());
        btnHapusPeserta.addActionListener(e -> hapus());
        tblPeserta.getSelectionModel().addListSelectionListener(e -> isiForm());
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

        jLabel1.setText("Data Peserta");
        jLabel1.setFont(UiTheme.fontHeading(14.5f));
        jLabel1.setForeground(UiTheme.SIDEBAR_TEXT);

        breadcrumb.add(lblApp);
        breadcrumb.add(lblSlash);
        breadcrumb.add(jLabel1);

        JLabel lblIndex = new JLabel("02 / MASTER");
        lblIndex.setFont(UiTheme.fontMonoBold(11.5f));
        lblIndex.setForeground(UiTheme.PRIMARY);

        header.add(breadcrumb, BorderLayout.WEST);
        header.add(lblIndex, BorderLayout.EAST);

        // 2. KARTU FORM KIRI (330px)
        JPanel formCard = new JPanel();
        formCard.setBackground(UiTheme.SURFACE);
        formCard.setLayout(new BoxLayout(formCard, BoxLayout.Y_AXIS));
        formCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UiTheme.BORDER),
                new EmptyBorder(18, 20, 20, 20)
        ));

        // Subheader kartu
        JPanel cardHeader = new JPanel(new BorderLayout());
        cardHeader.setOpaque(false);
        cardHeader.setAlignmentX(Component.LEFT_ALIGNMENT);
        cardHeader.setMaximumSize(new Dimension(Integer.MAX_VALUE, 32));
        cardHeader.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, UiTheme.BORDER),
                new EmptyBorder(0, 0, 10, 0)
        ));

        JLabel lblCardTitle = new JLabel("Input Peserta");
        lblCardTitle.setFont(UiTheme.fontHeading(14f));
        lblCardTitle.setForeground(UiTheme.TEXT);

        JLabel lblFormCode = new JLabel("FORM-02");
        lblFormCode.setFont(UiTheme.fontMono(11f));
        lblFormCode.setForeground(UiTheme.MUTED);

        cardHeader.add(lblCardTitle, BorderLayout.WEST);
        cardHeader.add(lblFormCode, BorderLayout.EAST);

        // Style label & input
        styleFieldLabel(Lblnamapeserta, "Nama Lengkap");
        styleFieldLabel(LblKontakPeserta, "Email / No. HP");
        styleFieldLabel(cmbKategoriPeserta, "Kategori / Tipe Peserta");

        String fieldStyle = "arc: 4; borderWidth: 1; focusWidth: 1"
                + "; borderColor: #D5D1C8; focusedBorderColor: #FF4F00"
                + "; background: #FFFFFF; foreground: #181816";

        txtNamaPeserta.putClientProperty(FlatClientProperties.STYLE, fieldStyle);
        txtNamaPeserta.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Masukkan nama lengkap");
        txtNamaPeserta.setFont(UiTheme.fontBody(13f));
        txtNamaPeserta.setMargin(new Insets(6, 10, 6, 10));
        txtNamaPeserta.setPreferredSize(new Dimension(280, 36));
        txtNamaPeserta.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        txtNamaPeserta.setAlignmentX(Component.LEFT_ALIGNMENT);

        txtKontakPeserta.putClientProperty(FlatClientProperties.STYLE, fieldStyle);
        txtKontakPeserta.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "email@domain.com / 0812xxx");
        txtKontakPeserta.setFont(UiTheme.fontBody(13f));
        txtKontakPeserta.setMargin(new Insets(6, 10, 6, 10));
        txtKontakPeserta.setPreferredSize(new Dimension(280, 36));
        txtKontakPeserta.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        txtKontakPeserta.setAlignmentX(Component.LEFT_ALIGNMENT);

        cmbTipePeserta.putClientProperty(FlatClientProperties.STYLE, fieldStyle
                + "; buttonBackground: #FFFFFF; buttonArrowColor: #5E5C55; padding: 4,8,4,8");
        cmbTipePeserta.setFont(UiTheme.fontBody(13f));
        cmbTipePeserta.setPreferredSize(new Dimension(280, 36));
        cmbTipePeserta.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        cmbTipePeserta.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Kotak ringkasan mode aktif (#EBE8E0, ala kotak read-only Stitch)
        JPanel statusBox = new JPanel();
        statusBox.setBackground(UiTheme.SURFACE_SUBTLE);
        statusBox.setAlignmentX(Component.LEFT_ALIGNMENT);
        statusBox.setLayout(new BoxLayout(statusBox, BoxLayout.Y_AXIS));
        statusBox.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UiTheme.BORDER),
                new EmptyBorder(10, 12, 10, 12)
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
        modeRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 24));
        modeRow.add(lblModeKey, BorderLayout.WEST);
        modeRow.add(lblModeVal, BorderLayout.EAST);

        JLabel lblIdKey = new JLabel("Baris Terpilih");
        lblIdKey.setFont(UiTheme.fontBody(12f));
        lblIdKey.setForeground(UiTheme.MUTED);

        JLabel lblIdVal = new JLabel("-");
        lblIdVal.setFont(UiTheme.fontMonoBold(11.5f));
        lblIdVal.setForeground(UiTheme.TEXT);

        JPanel idRow = new JPanel(new BorderLayout());
        idRow.setOpaque(false);
        idRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 22));
        idRow.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, UiTheme.BORDER),
                new EmptyBorder(7, 0, 0, 0)
        ));
        idRow.add(lblIdKey, BorderLayout.WEST);
        idRow.add(lblIdVal, BorderLayout.EAST);

        statusBox.add(modeRow);
        statusBox.add(Box.createVerticalStrut(7));
        statusBox.add(idRow);

        // Baris tombol form (Btnsimpanpeserta = tombol asli yang terhubung ke simpan())
        Btnsimpanpeserta.setText("Simpan");
        UiTheme.primaryButton(Btnsimpanpeserta);

        btnResetPeserta.setText("Reset");
        UiTheme.secondaryButton(btnResetPeserta);

        JPanel formBtnRow = new JPanel(new BorderLayout(8, 0));
        formBtnRow.setOpaque(false);
        formBtnRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        formBtnRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        formBtnRow.add(Btnsimpanpeserta, BorderLayout.CENTER);
        formBtnRow.add(btnResetPeserta, BorderLayout.EAST);

        formCard.add(cardHeader);
        formCard.add(Box.createVerticalStrut(16));
        formCard.add(Lblnamapeserta);
        formCard.add(Box.createVerticalStrut(5));
        formCard.add(txtNamaPeserta);
        formCard.add(Box.createVerticalStrut(14));
        formCard.add(LblKontakPeserta);
        formCard.add(Box.createVerticalStrut(5));
        formCard.add(txtKontakPeserta);
        formCard.add(Box.createVerticalStrut(14));
        formCard.add(cmbKategoriPeserta);
        formCard.add(Box.createVerticalStrut(5));
        formCard.add(cmbTipePeserta);
        formCard.add(Box.createVerticalStrut(18));
        formCard.add(statusBox);
        formCard.add(Box.createVerticalStrut(16));
        formCard.add(formBtnRow);

        JPanel leftWrap = new JPanel(new BorderLayout());
        leftWrap.setOpaque(false);
        leftWrap.setPreferredSize(new Dimension(330, 0));
        leftWrap.add(formCard, BorderLayout.NORTH);

        // 3. KARTU TABEL KANAN (flex)
        UiTheme.styleTable(tblPeserta);
        tblPeserta.setRowHeight(40);
        tblPeserta.setBackground(UiTheme.SURFACE);

        // Lebar kolom & renderer sel
        TableColumnModel cols = tblPeserta.getColumnModel();
        cols.getColumn(0).setPreferredWidth(64);
        cols.getColumn(0).setMaxWidth(85);
        cols.getColumn(1).setPreferredWidth(190);
        cols.getColumn(2).setPreferredWidth(210);
        cols.getColumn(3).setPreferredWidth(130);
        cols.getColumn(3).setMaxWidth(155);

        cols.getColumn(0).setCellRenderer(makeTextCellRenderer(SwingConstants.CENTER, true, UiTheme.MUTED));
        cols.getColumn(1).setCellRenderer(makeTextCellRenderer(SwingConstants.LEFT, false, UiTheme.TEXT));
        cols.getColumn(2).setCellRenderer(makeTextCellRenderer(SwingConstants.LEFT, false, UiTheme.MUTED));
        cols.getColumn(3).setCellRenderer(makeTipeBadgeRenderer());

        JTableHeader th = tblPeserta.getTableHeader();
        th.setDefaultRenderer((table, value, isSelected, hasFocus, row, column) -> {
            JLabel lbl = new JLabel(value == null ? "" : value.toString().toUpperCase(Locale.ROOT));
            lbl.setOpaque(true);
            lbl.setBackground(UiTheme.HEADER);
            lbl.setForeground(UiTheme.SIDEBAR_TEXT);
            lbl.setFont(UiTheme.fontMonoBold(11f));
            lbl.setHorizontalAlignment((column == 0 || column == 3)
                    ? SwingConstants.CENTER : SwingConstants.LEFT);
            lbl.setBorder(new EmptyBorder(0, 14, 0, 14));
            return lbl;
        });

        jScrollPane1.setBorder(BorderFactory.createEmptyBorder());
        jScrollPane1.setBackground(UiTheme.SURFACE);
        jScrollPane1.getViewport().setBackground(UiTheme.SURFACE);
        JPanel corner = new JPanel();
        corner.setBackground(UiTheme.HEADER);
        jScrollPane1.setCorner(ScrollPaneConstants.UPPER_RIGHT_CORNER, corner);

        // Strip bawah tabel (penghitung baris + aksi Ubah / Hapus / Kembali)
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

        styleActionButton(btnUbahPeserta, "Ubah", "#FFFFFF", "#181816", "#D5D1C8", "#EBE8E0", "#DFDCD2");
        styleActionButton(btnHapusPeserta, "Hapus", "#FFFFFF", "#991B1B", "#991B1B", "#FEF2F2", "#FEE2E2");
        styleActionButton(btnKembali, "Kembali", "#FFFFFF", "#181816", "#D5D1C8", "#EBE8E0", "#DFDCD2");

        tableActions.add(btnUbahPeserta);
        tableActions.add(btnHapusPeserta);
        tableActions.add(btnKembali);

        tableFooter.add(lblRowCount, BorderLayout.WEST);
        tableFooter.add(tableActions, BorderLayout.EAST);

        JPanel tableCard = new JPanel(new BorderLayout());
        tableCard.setBackground(UiTheme.SURFACE);
        tableCard.setBorder(BorderFactory.createLineBorder(UiTheme.BORDER));
        tableCard.add(jScrollPane1, BorderLayout.CENTER);
        tableCard.add(tableFooter, BorderLayout.SOUTH);

        // Sinkronkan jumlah baris & indikator baris terpilih tanpa mengubah logika DAO
        tblPeserta.getModel().addTableModelListener(e ->
                lblRowCount.setText(tblPeserta.getRowCount() + " BARIS DITAMPILKAN"));
        tblPeserta.getSelectionModel().addListSelectionListener(e -> {
            if (e.getValueIsAdjusting()) {
                return;
            }
            int row = tblPeserta.getSelectedRow();
            if (row >= 0 && tblPeserta.getValueAt(row, 0) != null) {
                lblModeVal.setText("MODE EDIT");
                lblModeVal.setForeground(UiTheme.PRIMARY_TEXT);
                lblModeVal.setBackground(UiTheme.PRIMARY_TINT);
                lblModeVal.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(UiTheme.PRIMARY),
                        new EmptyBorder(2, 7, 2, 7)
                ));
                lblIdVal.setText("PST-" + tblPeserta.getValueAt(row, 0));
            } else {
                lblModeVal.setText("MODE TAMBAH");
                lblModeVal.setForeground(UiTheme.TEXT);
                lblModeVal.setBackground(UiTheme.SURFACE);
                lblModeVal.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(UiTheme.BORDER),
                        new EmptyBorder(2, 7, 2, 7)
                ));
                lblIdVal.setText("-");
            }
        });

        // 4. RAKIT LAYOUT UTAMA
        JPanel workspace = new JPanel(new BorderLayout(20, 0));
        workspace.setBackground(UiTheme.BACKGROUND);
        workspace.setBorder(new EmptyBorder(20, 24, 20, 24));
        workspace.add(leftWrap, BorderLayout.WEST);
        workspace.add(tableCard, BorderLayout.CENTER);

        Container content = getContentPane();
        content.removeAll();
        content.setLayout(new BorderLayout());
        content.setBackground(UiTheme.BACKGROUND);
        content.add(header, BorderLayout.NORTH);
        content.add(workspace, BorderLayout.CENTER);

        setTitle("Data Peserta — EventWorkshopApp");
        setMinimumSize(new Dimension(920, 540));
        setSize(1020, 620);
        content.revalidate();
        content.repaint();
    }

    private void styleFieldLabel(JLabel label, String text) {
        label.setText(text);
        label.setFont(UiTheme.fontHeading(12f));
        label.setForeground(UiTheme.TEXT);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    private void styleActionButton(JButton button, String text, String bg, String fg,
            String border, String hoverBg, String pressedBg) {
        button.setText(text);
        button.setFont(UiTheme.fontBody(12.5f));
        button.setMargin(new Insets(6, 13, 6, 13));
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

    private DefaultTableCellRenderer makeTextCellRenderer(int align, boolean mono, Color normalFg) {
        return new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel lbl = (JLabel) super.getTableCellRendererComponent(
                        table, value == null ? "" : value, isSelected, false, row, column);
                lbl.setHorizontalAlignment(align);
                lbl.setFont(mono ? UiTheme.fontMono(11.5f) : (column == 1
                        ? UiTheme.fontHeading(12.5f) : UiTheme.fontBody(12.5f)));
                lbl.setForeground(isSelected ? UiTheme.TEXT : normalFg);
                lbl.setBackground(isSelected ? UiTheme.PRIMARY_TINT : UiTheme.SURFACE);
                lbl.setBorder(new EmptyBorder(0, 14, 0, 14));
                return lbl;
            }
        };
    }

    private DefaultTableCellRenderer makeTipeBadgeRenderer() {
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
                if ("VIP".equals(upper)) {
                    bg = UiTheme.PRIMARY_TINT;
                    fg = UiTheme.PRIMARY_TEXT;
                    bd = UiTheme.PRIMARY;
                } else if ("MAHASISWA".equals(upper)) {
                    bg = UiTheme.SURFACE;
                    fg = Color.decode("#1B5E3A");
                    bd = Color.decode("#1B5E3A");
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
    private void simpan() {
        String nama = txtNamaPeserta.getText().trim();
        String kontak = txtKontakPeserta.getText().trim();
        if (nama.isEmpty() || kontak.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Nama dan kontak wajib diisi.");
            return;
        }
        com.mycompany.eventworkshopapp.model.Peserta p =
                new com.mycompany.eventworkshopapp.model.Peserta(0, nama, kontak);
        p.setTipePeserta(cmbTipePeserta.getSelectedItem().toString());
        try {
            new com.mycompany.eventworkshopapp.dao.PesertaDAO().tambah(p);
            reset();
            tampilData();
        } catch (java.sql.SQLException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, "Gagal menyimpan: " + ex.getMessage());
        }
    }

    private void tampilData() {
        javax.swing.table.DefaultTableModel model =
                (javax.swing.table.DefaultTableModel) tblPeserta.getModel();
        model.setRowCount(0);
        try {
            for (var p : new com.mycompany.eventworkshopapp.dao.PesertaDAO().ambilSemua()) {
                model.addRow(new Object[]{p.getIdPeserta(), p.getNamaPeserta(),
                    p.getKontak(), p.getTipePeserta()});
            }
        } catch (java.sql.SQLException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, "Gagal memuat data: " + ex.getMessage());
        }
    }

    private void reset() {
        txtNamaPeserta.setText("");
        txtKontakPeserta.setText("");
        cmbTipePeserta.setSelectedIndex(0);
    }
    
    private void isiForm() {
        int baris = tblPeserta.getSelectedRow();
        if (baris < 0) return;
        txtNamaPeserta.setText(tblPeserta.getValueAt(baris, 1).toString());
        txtKontakPeserta.setText(tblPeserta.getValueAt(baris, 2).toString());
        cmbTipePeserta.setSelectedItem(tblPeserta.getValueAt(baris, 3).toString());
    }

    private void ubah() {
        int baris = tblPeserta.getSelectedRow();
        String nama = txtNamaPeserta.getText().trim();
        String kontak = txtKontakPeserta.getText().trim();
        if (baris < 0 || nama.isEmpty() || kontak.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Pilih data dan lengkapi isiannya.");
            return;
        }
        int id = (Integer) tblPeserta.getValueAt(baris, 0);
        var p = new com.mycompany.eventworkshopapp.model.Peserta(id, nama, kontak);
        p.setTipePeserta(cmbTipePeserta.getSelectedItem().toString());
        try {
            new com.mycompany.eventworkshopapp.dao.PesertaDAO().ubah(p);
            reset();
            tampilData();
        } catch (java.sql.SQLException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, "Gagal mengubah: " + ex.getMessage());
        }
    }

    private void hapus() {
        int baris = tblPeserta.getSelectedRow();
        if (baris < 0) {
            javax.swing.JOptionPane.showMessageDialog(this, "Pilih data dulu.");
            return;
        }
        if (javax.swing.JOptionPane.showConfirmDialog(this, "Hapus peserta ini?", "Konfirmasi",
                javax.swing.JOptionPane.YES_NO_OPTION) != javax.swing.JOptionPane.YES_OPTION) {
            return;
        }
        int id = (Integer) tblPeserta.getValueAt(baris, 0);
        try {
            new com.mycompany.eventworkshopapp.dao.PesertaDAO().hapus(id);
            reset();
            tampilData();
        } catch (java.sql.SQLException ex) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Gagal menghapus. Peserta yang sudah pernah mendaftar tidak bisa dihapus.\n" + ex.getMessage());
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

        btnSimpanPeserta = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        Lblnamapeserta = new javax.swing.JLabel();
        txtNamaPeserta = new javax.swing.JTextField();
        LblKontakPeserta = new javax.swing.JLabel();
        txtKontakPeserta = new javax.swing.JTextField();
        cmbKategoriPeserta = new javax.swing.JLabel();
        cmbTipePeserta = new javax.swing.JComboBox<>();
        btnResetPeserta = new javax.swing.JButton();
        btnKembali = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblPeserta = new javax.swing.JTable();
        Btnsimpanpeserta = new javax.swing.JButton();
        btnUbahPeserta = new javax.swing.JButton();
        btnHapusPeserta = new javax.swing.JButton();

        btnSimpanPeserta.setText("Simpan Data Peserta");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("DATA PESERTA");

        Lblnamapeserta.setText("Nama Lengkap");

        txtNamaPeserta.addActionListener(this::txtNamaPesertaActionPerformed);

        LblKontakPeserta.setText("Email / No. HP");

        txtKontakPeserta.addActionListener(this::txtKontakPesertaActionPerformed);

        cmbKategoriPeserta.setText("Kategori / Tipe Peserta");

        cmbTipePeserta.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Umum", "Mahasiswa", "VIP" }));
        cmbTipePeserta.addActionListener(this::cmbTipePesertaActionPerformed);

        btnResetPeserta.setText("Reset");

        btnKembali.setText("Kembali");
        btnKembali.addActionListener(this::btnKembaliActionPerformed);

        tblPeserta.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "ID", "Nama", "Kontak", "Tipe Peserta"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblPeserta);
        tblPeserta.getAccessibleContext().setAccessibleName("");

        Btnsimpanpeserta.setText("Simpan Data Peserta");

        btnUbahPeserta.setText("Ubah");
        btnUbahPeserta.addActionListener(this::btnUbahPesertaActionPerformed);

        btnHapusPeserta.setText("Hapus");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(70, 70, 70)
                        .addComponent(Btnsimpanpeserta)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnResetPeserta)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnUbahPeserta)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnHapusPeserta)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnKembali)
                        .addContainerGap())
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(Lblnamapeserta)
                            .addComponent(txtNamaPeserta, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(LblKontakPeserta)
                            .addComponent(txtKontakPeserta, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmbKategoriPeserta)
                            .addComponent(cmbTipePeserta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 375, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(77, 77, 77))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(18, 18, 18)
                        .addComponent(Lblnamapeserta)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtNamaPeserta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(LblKontakPeserta)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtKontakPeserta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(cmbKategoriPeserta)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cmbTipePeserta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 275, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 35, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnResetPeserta)
                    .addComponent(btnKembali)
                    .addComponent(Btnsimpanpeserta)
                    .addComponent(btnUbahPeserta)
                    .addComponent(btnHapusPeserta))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtKontakPesertaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtKontakPesertaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtKontakPesertaActionPerformed

    private void cmbTipePesertaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbTipePesertaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbTipePesertaActionPerformed

    private void btnKembaliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKembaliActionPerformed
        this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_btnKembaliActionPerformed

    private void txtNamaPesertaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNamaPesertaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNamaPesertaActionPerformed

    private void btnUbahPesertaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUbahPesertaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnUbahPesertaActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        com.formdev.flatlaf.FlatLightLaf.setup();
        UiTheme.install();

        java.awt.EventQueue.invokeLater(() -> {
            FormPeserta form = new FormPeserta();
            form.setLocationRelativeTo(null);
            form.setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Btnsimpanpeserta;
    private javax.swing.JLabel LblKontakPeserta;
    private javax.swing.JLabel Lblnamapeserta;
    private javax.swing.JButton btnHapusPeserta;
    private javax.swing.JButton btnKembali;
    private javax.swing.JButton btnResetPeserta;
    private javax.swing.JButton btnSimpanPeserta;
    private javax.swing.JButton btnUbahPeserta;
    private javax.swing.JLabel cmbKategoriPeserta;
    private javax.swing.JComboBox<String> cmbTipePeserta;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblPeserta;
    private javax.swing.JTextField txtKontakPeserta;
    private javax.swing.JTextField txtNamaPeserta;
    // End of variables declaration//GEN-END:variables
}
