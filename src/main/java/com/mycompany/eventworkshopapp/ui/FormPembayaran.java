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
import java.awt.GridLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
/**
 *
 * @author lenovo
 */
public class FormPembayaran extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FormPembayaran.class.getName());

    /**
     * Creates new form FormPembayaran
     */
    public FormPembayaran() {
     initComponents();
     setDefaultCloseOperation(DISPOSE_ON_CLOSE);
     applyTheme();
 }

    private void applyTheme() {
        txtIdDaftar.addActionListener(e -> tampilkanTagihan());
        btnKonfirmasiBayar.addActionListener(e -> konfirmasiBayar());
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

        jLabel1.setText("Pembayaran & Status");
        jLabel1.setFont(UiTheme.fontHeading(14.5f));
        jLabel1.setForeground(UiTheme.SIDEBAR_TEXT);

        breadcrumb.add(lblApp);
        breadcrumb.add(lblSlash);
        breadcrumb.add(jLabel1);

        JLabel lblIndex = new JLabel("04 / KEUANGAN");
        lblIndex.setFont(UiTheme.fontMonoBold(11.5f));
        lblIndex.setForeground(UiTheme.PRIMARY);

        header.add(breadcrumb, BorderLayout.WEST);
        header.add(lblIndex, BorderLayout.EAST);

        // 2. KARTU TENGAH (Focused Sheet, lebar 500px)
        JPanel cardHeader = new JPanel(new BorderLayout());
        cardHeader.setOpaque(false);
        cardHeader.setAlignmentX(Component.LEFT_ALIGNMENT);
        cardHeader.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        cardHeader.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, UiTheme.BORDER),
                new EmptyBorder(0, 0, 10, 0)
        ));

        JLabel lblCardTitle = new JLabel("Konfirmasi Pembayaran");
        lblCardTitle.setFont(UiTheme.fontHeading(15f));
        lblCardTitle.setForeground(UiTheme.TEXT);

        JLabel lblFormCode = new JLabel("FORM-04");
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

        styleFieldLabel(jLabel2, "ID / Kode Pendaftaran");
        styleEditableInput(txtIdDaftar, editableStyle, true, "Contoh: 1 atau REG-001");

        // Baris 2 kolom: Nominal Bayar & Metode Bayar
        styleFieldLabel(jLabel3, "Nominal Bayar (Rp)");
        styleEditableInput(txtNominalBayar, editableStyle, true, "350000");

        styleFieldLabel(jLabel4, "Metode Bayar");
        cmbMetodeBayar.putClientProperty(FlatClientProperties.STYLE, editableStyle
                + "; buttonBackground: #FFFFFF; buttonArrowColor: #5E5C55; padding: 4,8,4,8");
        cmbMetodeBayar.setFont(UiTheme.fontBody(13f));
        cmbMetodeBayar.setPreferredSize(new Dimension(180, 36));
        cmbMetodeBayar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));

        JPanel colNominal = new JPanel(new BorderLayout(0, 5));
        colNominal.setOpaque(false);
        colNominal.add(jLabel3, BorderLayout.NORTH);
        colNominal.add(txtNominalBayar, BorderLayout.CENTER);

        JPanel colMetode = new JPanel(new BorderLayout(0, 5));
        colMetode.setOpaque(false);
        colMetode.add(jLabel4, BorderLayout.NORTH);
        colMetode.add(cmbMetodeBayar, BorderLayout.CENTER);

        JPanel twoColRow = new JPanel(new GridLayout(1, 2, 14, 0));
        twoColRow.setOpaque(false);
        twoColRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        twoColRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 58));
        twoColRow.add(colNominal);
        twoColRow.add(colMetode);

        // Kotak ringkasan read-only (#EBE8E0)
        JPanel summaryBox = new JPanel();
        summaryBox.setBackground(UiTheme.SURFACE_SUBTLE);
        summaryBox.setAlignmentX(Component.LEFT_ALIGNMENT);
        summaryBox.setLayout(new BoxLayout(summaryBox, BoxLayout.Y_AXIS));
        summaryBox.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UiTheme.BORDER),
                new EmptyBorder(12, 14, 12, 14)
        ));

        jLabel5.setText("Total Tagihan");
        jLabel5.setFont(UiTheme.fontBody(12.5f));
        jLabel5.setForeground(UiTheme.MUTED);
        styleSummaryReadOnly(txtTotalTagihan, readonlyStyle, "Rp 0");

        JPanel totalRow = new JPanel(new BorderLayout(10, 0));
        totalRow.setOpaque(false);
        totalRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        totalRow.add(jLabel5, BorderLayout.WEST);
        totalRow.add(txtTotalTagihan, BorderLayout.EAST);

        jLabel6.setText("Status Saat Ini");
        jLabel6.setFont(UiTheme.fontBody(12.5f));
        jLabel6.setForeground(UiTheme.MUTED);
        txtStatusDaftar.setEditable(false);
        styleSummaryReadOnly(txtStatusDaftar, readonlyStyle, "MENUNGGU_BAYAR");

        JPanel statusRow = new JPanel(new BorderLayout(10, 0));
        statusRow.setOpaque(false);
        statusRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        statusRow.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, UiTheme.BORDER),
                new EmptyBorder(8, 0, 0, 0)
        ));
        statusRow.add(jLabel6, BorderLayout.WEST);
        statusRow.add(txtStatusDaftar, BorderLayout.EAST);

        summaryBox.add(totalRow);
        summaryBox.add(Box.createVerticalStrut(8));
        summaryBox.add(statusRow);

        // Baris tombol aksi bawah kartu
        btnKonfirmasiBayar.setText("Konfirmasi Pembayaran");
        UiTheme.primaryButton(btnKonfirmasiBayar);

        styleSecondaryButton(btnReset, "Reset");
        styleSecondaryButton(btnKembali, "Kembali");

        JPanel rightBtns = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        rightBtns.setOpaque(false);
        rightBtns.add(btnReset);
        rightBtns.add(btnKembali);

        JPanel actionRow = new JPanel(new BorderLayout(10, 0));
        actionRow.setOpaque(false);
        actionRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        actionRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        actionRow.add(btnKonfirmasiBayar, BorderLayout.WEST);
        actionRow.add(rightBtns, BorderLayout.EAST);

        JPanel sheetCard = new JPanel();
        sheetCard.setBackground(UiTheme.SURFACE);
        sheetCard.setPreferredSize(new Dimension(500, 392));
        sheetCard.setLayout(new BoxLayout(sheetCard, BoxLayout.Y_AXIS));
        sheetCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UiTheme.BORDER),
                new EmptyBorder(22, 26, 22, 26)
        ));

        sheetCard.add(cardHeader);
        sheetCard.add(Box.createVerticalStrut(18));
        sheetCard.add(jLabel2);
        sheetCard.add(Box.createVerticalStrut(5));
        sheetCard.add(txtIdDaftar);
        sheetCard.add(Box.createVerticalStrut(14));
        sheetCard.add(twoColRow);
        sheetCard.add(Box.createVerticalStrut(18));
        sheetCard.add(summaryBox);
        sheetCard.add(Box.createVerticalStrut(22));
        sheetCard.add(actionRow);

        // 3. KANVAS TENGAH
        JPanel centerWrap = new JPanel(new GridBagLayout());
        centerWrap.setBackground(UiTheme.BACKGROUND);
        centerWrap.setBorder(new EmptyBorder(24, 24, 24, 24));
        centerWrap.add(sheetCard);

        Container content = getContentPane();
        content.removeAll();
        content.setLayout(new BorderLayout());
        content.setBackground(UiTheme.BACKGROUND);
        content.add(header, BorderLayout.NORTH);
        content.add(centerWrap, BorderLayout.CENTER);

        setTitle("Pembayaran & Status — EventWorkshopApp");
        setMinimumSize(new Dimension(620, 500));
        setSize(760, 540);
        content.revalidate();
        content.repaint();
    }
    
    private String rupiah(java.math.BigDecimal n) {
    return "Rp " + java.text.NumberFormat
            .getIntegerInstance(java.util.Locale.forLanguageTag("id-ID")).format(n);
    }

    private void pesan(String teks) {
        javax.swing.JOptionPane.showMessageDialog(this, teks);
    }

    private void tampilkanTagihan() {
        txtTotalTagihan.setText("");
        txtStatusDaftar.setText("");
        try {
            int id = Integer.parseInt(txtIdDaftar.getText().trim());
            Object[] data = new com.mycompany.eventworkshopapp.dao.PembayaranDAO().cari(id);
            txtTotalTagihan.setText(rupiah((java.math.BigDecimal) data[0]));
            txtStatusDaftar.setText((String) data[1]);
        } catch (NumberFormatException e) {
            pesan("ID pendaftaran harus angka.");
        } catch (java.sql.SQLException e) {
            pesan(e.getMessage());
        }
    }

    private void konfirmasiBayar() {
        try {
            int id = Integer.parseInt(txtIdDaftar.getText().trim());
            String input = txtNominalBayar.getText().trim();
            if (!input.matches("\\d+|\\d{1,3}(\\.\\d{3})+")) {
                pesan("Nominal harus angka, contoh 350000.");
                return;
            }
            java.math.BigDecimal nominal = new java.math.BigDecimal(input.replace(".", ""));
            tampilkanTagihan();
            if (txtTotalTagihan.getText().isEmpty()) return;

            int jawab = javax.swing.JOptionPane.showConfirmDialog(this,
                    "Bayar pendaftaran " + id + " sebesar " + rupiah(nominal) + "?",
                    "Konfirmasi", javax.swing.JOptionPane.YES_NO_OPTION);
            if (jawab != javax.swing.JOptionPane.YES_OPTION) return;

            java.math.BigDecimal kembali = new com.mycompany.eventworkshopapp.dao.PembayaranDAO()
                    .bayar(id, cmbMetodeBayar.getSelectedItem().toString(), nominal);
            tampilkanTagihan();
            pesan("Pembayaran berhasil. Kembalian: " + rupiah(kembali));
        } catch (NumberFormatException e) {
            pesan("ID pendaftaran harus angka.");
        } catch (java.sql.SQLException e) {
            pesan(e.getMessage());
        }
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
        field.setFont(mono ? UiTheme.fontMono(12.5f) : UiTheme.fontBody(13f));
        field.setMargin(new Insets(6, 10, 6, 10));
        field.setPreferredSize(new Dimension(200, 36));
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        field.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    private void styleSummaryReadOnly(JTextField field, String style, String placeholder) {
        field.setEditable(false);
        field.setHorizontalAlignment(SwingConstants.RIGHT);
        field.putClientProperty(FlatClientProperties.STYLE, style);
        field.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, placeholder);
        field.setFont(UiTheme.fontMonoBold(12f));
        field.setMargin(new Insets(3, 10, 3, 10));
        field.setPreferredSize(new Dimension(175, 28));
    }

    private void styleSecondaryButton(JButton button, String text) {
        button.setText(text);
        button.setFont(UiTheme.fontBody(12.5f));
        button.setMargin(new Insets(7, 14, 7, 14));
        button.setFocusPainted(false);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.putClientProperty(FlatClientProperties.STYLE,
                "arc: 4; borderWidth: 1; focusWidth: 1"
                + "; background: #FFFFFF; foreground: #181816"
                + "; borderColor: #D5D1C8; hoverBorderColor: #181816"
                + "; focusedBorderColor: #181816"
                + "; hoverBackground: #EBE8E0; pressedBackground: #DFDCD2");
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
        txtIdDaftar = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtNominalBayar = new javax.swing.JTextField();
        btnKonfirmasiBayar = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        cmbMetodeBayar = new javax.swing.JComboBox<>();
        btnKembali = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        txtTotalTagihan = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        txtStatusDaftar = new javax.swing.JTextField();
        btnReset = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("FORM PEMBAYARAN & STATUS");

        jLabel2.setText("ID / Kode Pendaftaran");

        txtIdDaftar.addActionListener(this::txtIdDaftarActionPerformed);

        jLabel3.setText("Nominal Bayar");

        btnKonfirmasiBayar.setText("Konfirmasi Pembayaran");

        jLabel4.setText("Metode Bayar");

        cmbMetodeBayar.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tunai", "Transfer", "QRIS" }));

        btnKembali.setText("Kembali");
        btnKembali.addActionListener(this::btnKembaliActionPerformed);

        jLabel5.setText("Total Tagihan");

        txtTotalTagihan.setEditable(false);

        jLabel6.setText("Status Saat Ini");

        btnReset.setText("Reset");
        btnReset.addActionListener(this::btnResetActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(btnKonfirmasiBayar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnKembali))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jLabel2)
                            .addComponent(txtIdDaftar, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addGroup(layout.createSequentialGroup()
                                            .addComponent(jLabel3)
                                            .addGap(102, 102, 102))
                                        .addGroup(layout.createSequentialGroup()
                                            .addComponent(txtNominalBayar)
                                            .addGap(62, 62, 62)))
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jLabel5)
                                        .addGap(108, 108, 108))
                                    .addComponent(txtTotalTagihan, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtStatusDaftar, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel6)
                                    .addComponent(cmbMetodeBayar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel4)
                                    .addComponent(btnReset))))
                        .addGap(0, 133, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jLabel1)
                .addGap(41, 41, 41)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtIdDaftar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jLabel4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNominalBayar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbMetodeBayar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(jLabel6))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtTotalTagihan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtStatusDaftar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 46, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnKembali)
                    .addComponent(btnKonfirmasiBayar)
                    .addComponent(btnReset))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtIdDaftarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIdDaftarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtIdDaftarActionPerformed

    private void btnKembaliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKembaliActionPerformed
        this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_btnKembaliActionPerformed

    private void btnResetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResetActionPerformed
    txtIdDaftar.setText("");
    txtNominalBayar.setText("");
    if (txtTotalTagihan != null) txtTotalTagihan.setText("");
    if (txtStatusDaftar != null) txtStatusDaftar.setText("");
    if (cmbMetodeBayar.getItemCount() > 0) {
    cmbMetodeBayar.setSelectedIndex(0);
}        // TODO add your handling code here:
    }//GEN-LAST:event_btnResetActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new FormPembayaran().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnKembali;
    private javax.swing.JButton btnKonfirmasiBayar;
    private javax.swing.JButton btnReset;
    private javax.swing.JComboBox<String> cmbMetodeBayar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JTextField txtIdDaftar;
    private javax.swing.JTextField txtNominalBayar;
    private javax.swing.JTextField txtStatusDaftar;
    private javax.swing.JTextField txtTotalTagihan;
    // End of variables declaration//GEN-END:variables
}
