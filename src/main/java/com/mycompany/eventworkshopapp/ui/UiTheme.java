package com.mycompany.eventworkshopapp.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.LayoutManager;
import java.awt.Window;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.UIManager;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

public final class UiTheme {

    private UiTheme() {
    }

    public static final Color HEADER = Color.decode("#1E293B");
    public static final Color BACKGROUND = Color.decode("#F8FAFC");
    public static final Color SURFACE = Color.WHITE;
    public static final Color TEXT = Color.decode("#0F172A");
    public static final Color MUTED = Color.decode("#64748B");
    public static final Color BORDER = Color.decode("#E2E8F0");
    public static final Color PRIMARY = Color.decode("#2563EB");
    public static final Color DANGER = Color.decode("#DC2626");

    private static final Font BODY = new Font("SansSerif", Font.PLAIN, 14);

    public static void install() {
        UIManager.put("defaultFont", BODY);
        UIManager.put("Button.arc", 10);
        UIManager.put("Component.arc", 10);
        UIManager.put("TextComponent.arc", 8);
        UIManager.put("Component.focusWidth", 1);
    }

    public static void styleWindow(Window window) {
        if (window instanceof JFrame frame) {
            frame.getContentPane().setBackground(BACKGROUND);
        }
        window.setLocationRelativeTo(null);
    }

    public static JPanel card(LayoutManager layout) {
        JPanel panel = new JPanel(layout);
        panel.setOpaque(true);
        panel.setBackground(SURFACE);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER),
                new EmptyBorder(20, 20, 20, 20)
        ));
        return panel;
    }

    public static JPanel header(String title, String subtitle) {
        JPanel panel = new JPanel(new BorderLayout(0, 6));
        panel.setOpaque(true);
        panel.setBackground(HEADER);
        panel.setBorder(new EmptyBorder(20, 24, 20, 24));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(BODY.deriveFont(Font.BOLD, 22f));
        titleLabel.setForeground(Color.WHITE);

        JLabel subtitleLabel = new JLabel(subtitle);
        subtitleLabel.setFont(BODY.deriveFont(13f));
        subtitleLabel.setForeground(Color.decode("#CBD5E1"));

        panel.add(titleLabel, BorderLayout.NORTH);
        panel.add(subtitleLabel, BorderLayout.CENTER);
        return panel;
    }

    public static void primaryButton(JButton button) {
        styleButton(button, PRIMARY, Color.WHITE, false, new EmptyBorder(10, 16, 10, 16));
    }

    public static void secondaryButton(JButton button) {
        styleButton(
                button,
                SURFACE,
                TEXT,
                true,
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(BORDER),
                        new EmptyBorder(9, 15, 9, 15)
                )
        );
    }

    public static void dangerButton(JButton button) {
        styleButton(button, DANGER, Color.WHITE, false, new EmptyBorder(10, 16, 10, 16));
    }

    private static void styleButton(
            JButton button,
            Color background,
            Color foreground,
            boolean borderPainted,
            Border border
    ) {
        if (button == null) {
            return;
        }
        button.setFont(BODY.deriveFont(Font.BOLD, 13f));
        button.setBackground(background);
        button.setForeground(foreground);
        button.setOpaque(true);
        button.setContentAreaFilled(true);
        button.setFocusPainted(false);
        button.setBorderPainted(borderPainted);
        button.setBorder(border);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    public static JTextField readOnlyField() {
        JTextField field = new JTextField();
        styleReadOnlyField(field);
        return field;
    }

    public static void styleReadOnlyField(JTextField field) {
        if (field == null) {
            return;
        }
        field.setEditable(false);
        field.setBackground(Color.decode("#F1F5F9"));
        field.setForeground(TEXT);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER),
                new EmptyBorder(8, 10, 8, 10)
        ));
    }

    public static DefaultTableModel nonEditableModel(Object... columns) {
        return new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
    }

    public static void styleTable(JTable table) {
        if (table == null) {
            return;
        }
        table.setFont(BODY.deriveFont(13f));
        table.setForeground(TEXT);
        table.setRowHeight(36);
        table.setFillsViewportHeight(true);
        table.setShowVerticalLines(false);
        table.setGridColor(BORDER);
        table.setIntercellSpacing(new Dimension(0, 1));
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setSelectionBackground(Color.decode("#DBEAFE"));
        table.setSelectionForeground(TEXT);

        JTableHeader tableHeader = table.getTableHeader();
        if (tableHeader != null) {
            tableHeader.setReorderingAllowed(false);
            tableHeader.setPreferredSize(new Dimension(0, 40));
            tableHeader.setBackground(HEADER);
            tableHeader.setForeground(Color.WHITE);
            tableHeader.setFont(BODY.deriveFont(Font.BOLD, 13f));
        }
    }
}