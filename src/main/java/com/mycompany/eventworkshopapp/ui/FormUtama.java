/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.eventworkshopapp.ui;

/**
 *
 * @author lenovo
 */
import com.formdev.flatlaf.FlatClientProperties;
import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.RenderingHints;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.Icon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
public class FormUtama extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FormUtama.class.getName());

    /**
     * Creates new form FormUtama
     */
    public FormUtama() {
        initComponents();
        applyTheme();
    }
private void applyTheme() {
        // 1. SIDEBAR KIRI (Charcoal Gelap)
        JPanel sidebar = new JPanel(new BorderLayout(0, 18));
        sidebar.setBackground(UiTheme.SIDEBAR);
        sidebar.setPreferredSize(new Dimension(246, 0));
        sidebar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 0, 1, UiTheme.SIDEBAR_BORDER),
                new EmptyBorder(20, 16, 18, 16)
        ));

        // Blok Brand (logo kotak tajam Safety Orange)
        JPanel brandBox = new JPanel(new BorderLayout(10, 0));
        brandBox.setOpaque(false);
        brandBox.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, UiTheme.SIDEBAR_BORDER),
                new EmptyBorder(0, 4, 16, 4)
        ));

        JLabel lblLogo = new JLabel(makeIcon(34, 17, UiTheme.PRIMARY, UiTheme.SIDEBAR, "brand", 3));

        JPanel brandText = new JPanel();
        brandText.setOpaque(false);
        brandText.setLayout(new BoxLayout(brandText, BoxLayout.Y_AXIS));

        JLabel lblBrand = new JLabel("Event & Workshop");
        lblBrand.setFont(UiTheme.fontHeading(15f));
        lblBrand.setForeground(UiTheme.SIDEBAR_TEXT);

        JLabel lblBrandSub = new JLabel("MANAJEMEN OPERASIONAL");
        lblBrandSub.setFont(UiTheme.fontMono(9.5f));
        lblBrandSub.setForeground(UiTheme.SIDEBAR_MUTED);

        brandText.add(lblBrand);
        brandText.add(Box.createVerticalStrut(3));
        brandText.add(lblBrandSub);

        brandBox.add(lblLogo, BorderLayout.WEST);
        brandBox.add(brandText, BorderLayout.CENTER);

        // Daftar navigasi monokrom di sidebar (memicu 4 tombol asli lewat doClick)
        JPanel navWrap = new JPanel();
        navWrap.setOpaque(false);
        navWrap.setLayout(new BoxLayout(navWrap, BoxLayout.Y_AXIS));

        JPanel navHeaderRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        navHeaderRow.setOpaque(false);
        navHeaderRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        navHeaderRow.setBorder(new EmptyBorder(0, 4, 8, 0));
        navHeaderRow.add(makeSquareDot(6, UiTheme.PRIMARY));

        JLabel lblNavHeader = new JLabel("MODUL");
        lblNavHeader.setFont(UiTheme.fontMonoBold(10.5f));
        lblNavHeader.setForeground(UiTheme.SIDEBAR_MUTED);
        navHeaderRow.add(lblNavHeader);
        navWrap.add(navHeaderRow);

        navWrap.add(makeSidebarButton("Data Sesi Workshop", "01", "calendar", btnSesiWorkshop));
        navWrap.add(Box.createVerticalStrut(3));
        navWrap.add(makeSidebarButton("Data Peserta", "02", "users", btnPeserta));
        navWrap.add(Box.createVerticalStrut(3));
        navWrap.add(makeSidebarButton("Pendaftaran Sesi", "03", "clipboard", btnPendaftaran));
        navWrap.add(Box.createVerticalStrut(3));
        navWrap.add(makeSidebarButton("Pembayaran & Status", "04", "card", btnPembayaran));

        JPanel sidebarTop = new JPanel(new BorderLayout(0, 18));
        sidebarTop.setOpaque(false);
        sidebarTop.add(brandBox, BorderLayout.NORTH);
        sidebarTop.add(navWrap, BorderLayout.CENTER);

        // Catatan ringkas di bawah sidebar (gaya label teknis)
        JPanel railNote = new JPanel(new BorderLayout(0, 6));
        railNote.setBackground(UiTheme.SIDEBAR_CARD);
        railNote.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 2, 0, 0, UiTheme.PRIMARY),
                BorderFactory.createCompoundBorder(
                        BorderFactory.createMatteBorder(1, 0, 1, 1, UiTheme.SIDEBAR_BORDER),
                        new EmptyBorder(11, 12, 11, 12)
                )
        ));

        JLabel lblNoteTitle = new JLabel("AKSES CEPAT");
        lblNoteTitle.setFont(UiTheme.fontMonoBold(10f));
        lblNoteTitle.setForeground(UiTheme.SIDEBAR_TEXT);

        JLabel lblNoteBody = new JLabel("<html>Pilih modul di samping atau klik kartu di beranda untuk membuka form kerja.</html>");
        lblNoteBody.setFont(UiTheme.fontBody(11.5f));
        lblNoteBody.setForeground(UiTheme.SIDEBAR_MUTED);

        railNote.add(lblNoteTitle, BorderLayout.NORTH);
        railNote.add(lblNoteBody, BorderLayout.CENTER);

        sidebar.add(sidebarTop, BorderLayout.NORTH);
        sidebar.add(railNote, BorderLayout.SOUTH);

        // 2. HEADER WORKSPACE (memakai ulang jPanel1 & jLabel1 dari NetBeans)
        jPanel1.setPreferredSize(null);
        jPanel1.removeAll();
        jPanel1.setLayout(new BorderLayout(16, 0));
        jPanel1.setBackground(UiTheme.SURFACE);
        jPanel1.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, UiTheme.BORDER),
                new EmptyBorder(18, 24, 18, 24)
        ));

        JPanel headerText = new JPanel();
        headerText.setOpaque(false);
        headerText.setLayout(new BoxLayout(headerText, BoxLayout.Y_AXIS));

        jLabel1.setText("Direktori Modul Operasional");
        jLabel1.setFont(UiTheme.fontHeading(21f));
        jLabel1.setForeground(UiTheme.TEXT);
        jLabel1.setHorizontalAlignment(SwingConstants.LEFT);
        jLabel1.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblHeaderSub = new JLabel("Akses empat modul inti pengelolaan workshop dengan alur kerja yang terstruktur.");
        lblHeaderSub.setFont(UiTheme.fontBody(12.5f));
        lblHeaderSub.setForeground(UiTheme.MUTED);
        lblHeaderSub.setAlignmentX(Component.LEFT_ALIGNMENT);

        headerText.add(jLabel1);
        headerText.add(Box.createVerticalStrut(4));
        headerText.add(lblHeaderSub);

        JPanel pillContent = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        pillContent.setOpaque(true);
        pillContent.setBackground(UiTheme.BACKGROUND);
        pillContent.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UiTheme.BORDER),
                new EmptyBorder(5, 10, 5, 10)
        ));
        pillContent.add(makeSquareDot(6, UiTheme.PRIMARY));

        JLabel lblActivePill = new JLabel("4 MODUL AKTIF");
        lblActivePill.setFont(UiTheme.fontMonoBold(10.5f));
        lblActivePill.setForeground(UiTheme.TEXT);
        pillContent.add(lblActivePill);

        JPanel pillWrap = new JPanel(new GridBagLayout());
        pillWrap.setOpaque(false);
        pillWrap.add(pillContent);

        jPanel1.add(headerText, BorderLayout.CENTER);
        jPanel1.add(pillWrap, BorderLayout.EAST);

        // 3. GRID 2x2 MODUL (monokrom setara + aksen Safety Orange tajam)
        setupModuleCard(btnSesiWorkshop, "01", "Data Sesi Workshop",
                "Atur jadwal, kuota, dan biaya sesi", "JADWAL", "calendar");
        setupModuleCard(btnPeserta, "02", "Data Peserta",
                "Kelola biodata dan daftar peserta", "MASTER", "users");
        setupModuleCard(btnPendaftaran, "03", "Pendaftaran Sesi",
                "Daftarkan peserta dan cek tagihan", "TRANSAKSI", "clipboard");
        setupModuleCard(btnPembayaran, "04", "Pembayaran & Status",
                "Catat metode bayar dan status lunas", "KEUANGAN", "card");

        JPanel gridPanel = new JPanel(new GridLayout(2, 2, 14, 14));
        gridPanel.setOpaque(false);
        gridPanel.add(btnSesiWorkshop);
        gridPanel.add(btnPeserta);
        gridPanel.add(btnPendaftaran);
        gridPanel.add(btnPembayaran);

        // 4. STRIP URUTAN KERJA
        JPanel flowStrip = new JPanel(new BorderLayout(10, 0));
        flowStrip.setBackground(UiTheme.SURFACE);
        flowStrip.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 3, 0, 0, UiTheme.PRIMARY),
                BorderFactory.createCompoundBorder(
                        BorderFactory.createMatteBorder(1, 0, 1, 1, UiTheme.BORDER),
                        new EmptyBorder(10, 14, 10, 14)
                )
        ));

        JLabel lblFlowTitle = new JLabel("URUTAN KERJA");
        lblFlowTitle.setFont(UiTheme.fontMonoBold(10.5f));
        lblFlowTitle.setForeground(UiTheme.MUTED);

        JPanel stepsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 4, 0));
        stepsPanel.setOpaque(false);
        stepsPanel.add(makeStepItem("01", "Siapkan Sesi"));
        stepsPanel.add(makeStepArrow());
        stepsPanel.add(makeStepItem("02", "Catat Peserta"));
        stepsPanel.add(makeStepArrow());
        stepsPanel.add(makeStepItem("03", "Proses Daftar"));
        stepsPanel.add(makeStepArrow());
        stepsPanel.add(makeStepItem("04", "Verifikasi Bayar"));

        flowStrip.add(lblFlowTitle, BorderLayout.WEST);
        flowStrip.add(stepsPanel, BorderLayout.CENTER);

        JPanel workspaceBody = new JPanel(new BorderLayout(0, 14));
        workspaceBody.setBackground(UiTheme.BACKGROUND);
        workspaceBody.setBorder(new EmptyBorder(20, 24, 16, 24));
        workspaceBody.add(gridPanel, BorderLayout.CENTER);
        workspaceBody.add(flowStrip, BorderLayout.SOUTH);

        JPanel mainArea = new JPanel(new BorderLayout());
        mainArea.setBackground(UiTheme.BACKGROUND);
        mainArea.add(jPanel1, BorderLayout.NORTH);
        mainArea.add(workspaceBody, BorderLayout.CENTER);

        // 5. STATUS BAR BAWAH
        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(UiTheme.SURFACE);
        footer.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, UiTheme.BORDER),
                new EmptyBorder(7, 20, 7, 20)
        ));

        JLabel lblFooterLeft = new JLabel("EVENTWORKSHOPAPP");
        lblFooterLeft.setFont(UiTheme.fontMonoBold(10.5f));
        lblFooterLeft.setForeground(UiTheme.TEXT);

        JLabel lblFooterRight = new JLabel("Pastikan MySQL aktif sebelum membuka modul data");
        lblFooterRight.setFont(UiTheme.fontMono(10.5f));
        lblFooterRight.setForeground(UiTheme.MUTED);

        footer.add(lblFooterLeft, BorderLayout.WEST);
        footer.add(lblFooterRight, BorderLayout.EAST);

        // 6. RAKIT ROOT JENDELA
        Container content = getContentPane();
        content.removeAll();
        content.setLayout(new BorderLayout());
        content.setBackground(UiTheme.BACKGROUND);
        content.add(sidebar, BorderLayout.WEST);
        content.add(mainArea, BorderLayout.CENTER);
        content.add(footer, BorderLayout.SOUTH);

        setTitle("EventWorkshopApp — Manajemen Operasional");
        setMinimumSize(new Dimension(940, 580));
        setSize(1020, 630);
        content.revalidate();
        content.repaint();
    }

    private JButton makeSidebarButton(String title, String number, String iconType, JButton target) {
        JButton navBtn = new JButton();
        navBtn.setLayout(new BorderLayout());
        navBtn.setMargin(new Insets(0, 0, 0, 0));
        navBtn.setFocusPainted(false);
        navBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        navBtn.setAlignmentX(Component.LEFT_ALIGNMENT);
        navBtn.setPreferredSize(new Dimension(214, 40));
        navBtn.setMinimumSize(new Dimension(180, 40));
        navBtn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        navBtn.putClientProperty(FlatClientProperties.STYLE,
                "arc: 4; borderWidth: 0; focusWidth: 0"
                + "; background: #1C1C1A"
                + "; hoverBackground: #2B2B27"
                + "; pressedBackground: #353530");

        JPanel inner = new JPanel(new BorderLayout(10, 0));
        inner.setOpaque(false);
        inner.setBorder(new EmptyBorder(8, 10, 8, 10));

        JLabel iconLabel = new JLabel(makeIcon(16, 15, new Color(0, 0, 0, 0),
                Color.decode("#DDDAD2"), iconType, 0));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(UiTheme.fontBody(12.5f));
        titleLabel.setForeground(UiTheme.SIDEBAR_TEXT);

        JLabel numLabel = new JLabel(number);
        numLabel.setFont(UiTheme.fontMono(10.5f));
        numLabel.setForeground(UiTheme.SIDEBAR_MUTED);

        inner.add(iconLabel, BorderLayout.WEST);
        inner.add(titleLabel, BorderLayout.CENTER);
        inner.add(numLabel, BorderLayout.EAST);
        navBtn.add(inner, BorderLayout.CENTER);

        navBtn.addActionListener(e -> target.doClick(0));
        return navBtn;
    }

    private void setupModuleCard(JButton button, String number, String title,
            String subtitle, String tag, String iconType) {
        button.setText("");
        button.setIcon(null);
        button.removeAll();
        button.setLayout(new BorderLayout());
        button.setMargin(new Insets(0, 0, 0, 0));
        button.setPreferredSize(new Dimension(320, 168));
        button.setMinimumSize(new Dimension(260, 148));
        button.setFocusPainted(false);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.putClientProperty(FlatClientProperties.STYLE,
                "arc: 4; borderWidth: 1; focusWidth: 0"
                + "; background: #FFFFFF"
                + "; borderColor: #D5D1C8"
                + "; focusedBorderColor: #D5D1C8"
                + "; hoverBorderColor: #FF4F00"
                + "; hoverBackground: #FCFBF7"
                + "; pressedBackground: #FFF0E8");

        JPanel inner = new JPanel(new BorderLayout(0, 14));
        inner.setOpaque(false);
        inner.setBorder(new EmptyBorder(18, 20, 14, 20));

        // Baris atas: kotak ikon monokrom + index monospace tajam
        JPanel topRow = new JPanel(new BorderLayout());
        topRow.setOpaque(false);

        JLabel iconBox = new JLabel(makeIcon(38, 18, UiTheme.BACKGROUND, UiTheme.TEXT, iconType, 3));
        iconBox.setBorder(BorderFactory.createLineBorder(UiTheme.BORDER));

        JLabel numBadge = new JLabel(number);
        numBadge.setFont(UiTheme.fontMonoBold(11f));
        numBadge.setForeground(UiTheme.TEXT);
        numBadge.setOpaque(true);
        numBadge.setBackground(UiTheme.SURFACE_SUBTLE);
        numBadge.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UiTheme.BORDER),
                new EmptyBorder(3, 7, 3, 7)
        ));
        JPanel numWrap = new JPanel(new GridBagLayout());
        numWrap.setOpaque(false);
        numWrap.add(numBadge);

        topRow.add(iconBox, BorderLayout.WEST);
        topRow.add(numWrap, BorderLayout.EAST);

        // Blok bawah: garis aksen Safety Orange tipis + judul Neo-Grotesque + footer Monospace
        JPanel bottomBlock = new JPanel();
        bottomBlock.setOpaque(false);
        bottomBlock.setLayout(new BoxLayout(bottomBlock, BoxLayout.Y_AXIS));

        JPanel accentBar = new JPanel();
        accentBar.setOpaque(true);
        accentBar.setBackground(UiTheme.PRIMARY);
        accentBar.setPreferredSize(new Dimension(22, 2));
        accentBar.setMaximumSize(new Dimension(22, 2));
        accentBar.setMinimumSize(new Dimension(22, 2));
        accentBar.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblTitle = new JLabel(title);
        lblTitle.setFont(UiTheme.fontHeading(16.5f));
        lblTitle.setForeground(UiTheme.TEXT);
        lblTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblSub = new JLabel(subtitle);
        lblSub.setFont(UiTheme.fontBody(12.5f));
        lblSub.setForeground(UiTheme.MUTED);
        lblSub.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel cardFooter = new JPanel(new BorderLayout());
        cardFooter.setOpaque(false);
        cardFooter.setAlignmentX(Component.LEFT_ALIGNMENT);
        cardFooter.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, Color.decode("#E6E2D9")),
                new EmptyBorder(9, 0, 0, 0)
        ));

        JLabel lblTag = new JLabel("MODUL / " + tag);
        lblTag.setFont(UiTheme.fontMono(10.5f));
        lblTag.setForeground(UiTheme.MUTED);

        JLabel lblOpen = new JLabel("BUKA \u2192");
        lblOpen.setFont(UiTheme.fontMonoBold(11f));
        lblOpen.setForeground(UiTheme.PRIMARY_TEXT);

        cardFooter.add(lblTag, BorderLayout.WEST);
        cardFooter.add(lblOpen, BorderLayout.EAST);

        bottomBlock.add(accentBar);
        bottomBlock.add(Box.createVerticalStrut(9));
        bottomBlock.add(lblTitle);
        bottomBlock.add(Box.createVerticalStrut(3));
        bottomBlock.add(lblSub);
        bottomBlock.add(Box.createVerticalStrut(13));
        bottomBlock.add(cardFooter);

        inner.add(topRow, BorderLayout.NORTH);
        inner.add(bottomBlock, BorderLayout.SOUTH);
        button.add(inner, BorderLayout.CENTER);
    }

    private JPanel makeSquareDot(int size, Color color) {
        JPanel dot = new JPanel();
        dot.setOpaque(true);
        dot.setBackground(color);
        dot.setPreferredSize(new Dimension(size, size));
        dot.setMinimumSize(new Dimension(size, size));
        dot.setMaximumSize(new Dimension(size, size));
        return dot;
    }

    private JPanel makeStepItem(String number, String label) {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
        p.setOpaque(false);

        JLabel num = new JLabel(number);
        num.setFont(UiTheme.fontMonoBold(10f));
        num.setForeground(UiTheme.PRIMARY_TEXT);
        num.setOpaque(true);
        num.setBackground(UiTheme.SURFACE_SUBTLE);
        num.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UiTheme.BORDER),
                new EmptyBorder(1, 5, 1, 5)
        ));

        JLabel text = new JLabel(label);
        text.setFont(UiTheme.fontBody(11.5f));
        text.setForeground(UiTheme.TEXT);

        p.add(num);
        p.add(text);
        return p;
    }

    private JLabel makeStepArrow() {
        JLabel arrow = new JLabel("\u2192");
        arrow.setFont(UiTheme.fontMono(11f));
        arrow.setForeground(UiTheme.BORDER_STRONG);
        return arrow;
    }

    private Icon makeIcon(int boxSize, int glyphSize, Color bg, Color fg, String type, int arc) {
        return new Icon() {
            @Override
            public void paintIcon(Component c, Graphics g, int x, int y) {
                Graphics2D g2 = (Graphics2D) g.create();
                try {
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
                    g2.translate(x, y);

                    if (bg.getAlpha() > 0) {
                        g2.setColor(bg);
                        g2.fillRoundRect(0, 0, boxSize, boxSize, arc, arc);
                    }

                    double scale = glyphSize / 24.0;
                    double offset = (boxSize - glyphSize) / 2.0;
                    g2.translate(offset, offset);
                    g2.scale(scale, scale);

                    g2.setColor(fg);
                    float strokeWidth = (float) (1.8 / scale);
                    g2.setStroke(new BasicStroke(strokeWidth, BasicStroke.CAP_SQUARE, BasicStroke.JOIN_MITER));

                    switch (type) {
                        case "brand" -> {
                            g2.drawRect(3, 4, 18, 16);
                            g2.drawLine(3, 9, 21, 9);
                            g2.drawLine(9, 9, 9, 20);
                        }
                        case "calendar" -> {
                            g2.drawRect(3, 4, 18, 17);
                            g2.drawLine(8, 2, 8, 6);
                            g2.drawLine(16, 2, 16, 6);
                            g2.drawLine(3, 10, 21, 10);
                        }
                        case "users" -> {
                            g2.drawOval(5, 4, 8, 8);
                            g2.drawArc(2, 15, 14, 12, 0, 180);
                            g2.drawOval(15, 6, 5, 5);
                            g2.drawArc(14, 15, 8, 9, 0, 115);
                        }
                        case "clipboard" -> {
                            g2.drawLine(5, 5, 9, 5);
                            g2.drawLine(15, 5, 19, 5);
                            g2.drawLine(5, 5, 5, 21);
                            g2.drawLine(19, 5, 19, 21);
                            g2.drawLine(5, 21, 19, 21);
                            g2.drawRect(9, 3, 6, 4);
                            g2.drawLine(9, 12, 15, 12);
                            g2.drawLine(9, 16, 13, 16);
                        }
                        case "card" -> {
                            g2.drawRect(2, 5, 20, 14);
                            g2.drawLine(2, 10, 22, 10);
                            g2.drawLine(6, 15, 10, 15);
                        }
                        default -> {
                        }
                    }
                } finally {
                    g2.dispose();
                }
            }

            @Override
            public int getIconWidth() {
                return boxSize;
            }

            @Override
            public int getIconHeight() {
                return boxSize;
            }
        };
    }
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnSesiWorkshop = new javax.swing.JButton();
        btnPeserta = new javax.swing.JButton();
        btnPendaftaran = new javax.swing.JButton();
        btnPembayaran = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(248, 250, 252));
        setPreferredSize(new java.awt.Dimension(520, 380));

        btnSesiWorkshop.setBackground(new java.awt.Color(37, 99, 235));
        btnSesiWorkshop.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnSesiWorkshop.setForeground(new java.awt.Color(255, 255, 255));
        btnSesiWorkshop.setText("Data Sesi Workshop");
        btnSesiWorkshop.setPreferredSize(new java.awt.Dimension(215, 55));
        btnSesiWorkshop.addActionListener(this::btnSesiWorkshopActionPerformed);
        getContentPane().add(btnSesiWorkshop, java.awt.BorderLayout.CENTER);

        btnPeserta.setBackground(new java.awt.Color(51, 65, 85));
        btnPeserta.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnPeserta.setForeground(new java.awt.Color(255, 255, 255));
        btnPeserta.setText("Data Peserta");
        btnPeserta.setPreferredSize(new java.awt.Dimension(215, 55));
        btnPeserta.addActionListener(this::btnPesertaActionPerformed);
        getContentPane().add(btnPeserta, java.awt.BorderLayout.PAGE_START);

        btnPendaftaran.setBackground(new java.awt.Color(37, 99, 235));
        btnPendaftaran.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnPendaftaran.setForeground(new java.awt.Color(255, 255, 255));
        btnPendaftaran.setText("Pendaftaran Sesi");
        btnPendaftaran.setPreferredSize(new java.awt.Dimension(215, 55));
        btnPendaftaran.addActionListener(this::btnPendaftaranActionPerformed);
        getContentPane().add(btnPendaftaran, java.awt.BorderLayout.PAGE_END);

        btnPembayaran.setBackground(new java.awt.Color(51, 65, 85));
        btnPembayaran.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnPembayaran.setForeground(new java.awt.Color(255, 255, 255));
        btnPembayaran.setText("Pembayaran & Status");
        btnPembayaran.setPreferredSize(new java.awt.Dimension(215, 55));
        btnPembayaran.addActionListener(this::btnPembayaranActionPerformed);
        getContentPane().add(btnPembayaran, java.awt.BorderLayout.LINE_END);

        jPanel1.setBackground(new java.awt.Color(30, 41, 59));
        jPanel1.setPreferredSize(new java.awt.Dimension(520, 75));
        jPanel1.setLayout(new java.awt.BorderLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("SISTEM MANAJEMEN EVENT & WORKSHOP");
        jPanel1.add(jLabel1, java.awt.BorderLayout.CENTER);

        getContentPane().add(jPanel1, java.awt.BorderLayout.PAGE_START);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnSesiWorkshopActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSesiWorkshopActionPerformed
        FormSesiWorkshop form = new FormSesiWorkshop();
        form.setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        form.setLocationRelativeTo(this);
        form.setVisible(true);
    }//GEN-LAST:event_btnSesiWorkshopActionPerformed

    private void btnPesertaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPesertaActionPerformed
        FormPeserta form = new FormPeserta();
        form.setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        form.setLocationRelativeTo(this);
        form.setVisible(true);
    }//GEN-LAST:event_btnPesertaActionPerformed

    private void btnPendaftaranActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPendaftaranActionPerformed
        FormPendaftaran form = new FormPendaftaran();
        form.setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        form.setLocationRelativeTo(this);
        form.setVisible(true);   // TODO add your handling code here:
    }//GEN-LAST:event_btnPendaftaranActionPerformed

    private void btnPembayaranActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPembayaranActionPerformed
        FormPembayaran form = new FormPembayaran();
        form.setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        form.setLocationRelativeTo(this);
        form.setVisible(true);
    }//GEN-LAST:event_btnPembayaranActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        com.formdev.flatlaf.FlatLightLaf.setup();
        UiTheme.install();

        java.awt.EventQueue.invokeLater(() -> {
            FormUtama utama = new FormUtama();
            utama.setLocationRelativeTo(null);
            utama.setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnPembayaran;
    private javax.swing.JButton btnPendaftaran;
    private javax.swing.JButton btnPeserta;
    private javax.swing.JButton btnSesiWorkshop;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
