package com.mycompany.eventworkshopapp.ui;

import com.formdev.flatlaf.FlatClientProperties;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GraphicsEnvironment;
import java.awt.Insets;
import java.awt.LayoutManager;
import java.awt.Window;
import java.awt.font.TextAttribute;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.RootPaneContainer;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

public final class UiTheme {

    private UiTheme() {
    }

    // Palet: Warm Off-White + Charcoal Gelap + Safety Orange
    public static final Color HEADER = Color.decode("#1C1C1A");
    public static final Color SIDEBAR = Color.decode("#1C1C1A");
    public static final Color SIDEBAR_CARD = Color.decode("#262623");
    public static final Color SIDEBAR_BORDER = Color.decode("#363631");
    public static final Color SIDEBAR_TEXT = Color.decode("#F5F3EE");
    public static final Color SIDEBAR_MUTED = Color.decode("#A19F96");

    public static final Color BACKGROUND = Color.decode("#F5F3EE");
    public static final Color SURFACE = Color.WHITE;
    public static final Color SURFACE_SUBTLE = Color.decode("#EBE8E0");
    public static final Color TEXT = Color.decode("#181816");
    public static final Color MUTED = Color.decode("#5E5C55");
    public static final Color BORDER = Color.decode("#D5D1C8");
    public static final Color BORDER_STRONG = Color.decode("#8A867C");

    public static final Color PRIMARY = Color.decode("#FF4F00");      // Safety Orange (garis, aksen, ikon)
    public static final Color PRIMARY_DARK = Color.decode("#E04400"); // Tombol utama (kontras teks putih lebih aman)
    public static final Color PRIMARY_TEXT = Color.decode("#C93D00"); // Teks/label oranye di atas permukaan terang
    public static final Color PRIMARY_TINT = Color.decode("#FFF0E8"); // Sorotan lembut
    public static final Color DANGER = Color.decode("#991B1B");

    // Kombinasi font: Neo-Grotesque + Monospace
    private static final Set<String> AVAILABLE_FONTS = loadAvailableFonts();
    private static final String NEO_FAMILY = pickFont(
            "Inter", "Helvetica Neue", "Helvetica", "Arial", "Segoe UI", Font.SANS_SERIF);
    private static final String MONO_FAMILY = pickFont(
            "JetBrains Mono", "IBM Plex Mono", "Cascadia Mono", "Cascadia Code", "Consolas", Font.MONOSPACED);

    public static Font fontHeading(float size) {
        return withTracking(new Font(NEO_FAMILY, Font.BOLD, 14).deriveFont(size), -0.025f);
    }

    public static Font fontBody(float size) {
        return withTracking(new Font(NEO_FAMILY, Font.PLAIN, 13).deriveFont(size), -0.005f);
    }

    public static Font fontMono(float size) {
        return withTracking(new Font(MONO_FAMILY, Font.PLAIN, 12).deriveFont(size), 0.03f);
    }

    public static Font fontMonoBold(float size) {
        return withTracking(new Font(MONO_FAMILY, Font.BOLD, 12).deriveFont(size), 0.04f);
    }

    private static Font withTracking(Font font, float tracking) {
        Map<TextAttribute, Object> attrs = new HashMap<>();
        attrs.put(TextAttribute.TRACKING, tracking);
        return font.deriveFont(attrs);
    }

    private static Set<String> loadAvailableFonts() {
        Set<String> set = new HashSet<>();
        try {
            String[] names = GraphicsEnvironment.getLocalGraphicsEnvironment().getAvailableFontFamilyNames();
            for (String n : Arrays.asList(names)) {
                if (n != null) {
                    set.add(n.toLowerCase(Locale.ROOT));
                }
            }
        } catch (Throwable ignored) {
        }
        return set;
    }

    private static String pickFont(String... candidates) {
        for (String name : candidates) {
            if (AVAILABLE_FONTS.contains(name.toLowerCase(Locale.ROOT))) {
                return name;
            }
        }
        return candidates[candidates.length - 1];
    }

    /** Panggil sesudah FlatLightLaf.setup() dan sebelum form pertama dibuat. */
    public static void install() {
        UIManager.put("defaultFont", fontBody(13f));
        UIManager.put("Button.arc", 4);
        UIManager.put("Component.arc", 4);
        UIManager.put("TextComponent.arc", 4);
        UIManager.put("Component.focusWidth", 1);
        UIManager.put("Component.focusColor", PRIMARY);
    }

    public static void styleWindow(Window window) {
        if (window instanceof RootPaneContainer container) {
            container.getContentPane().setBackground(BACKGROUND);
        }
        window.setLocationRelativeTo(null);
    }

    public static JPanel card(LayoutManager layout) {
        JPanel panel = new JPanel(layout);
        styleCard(panel);
        return panel;
    }

    public static void styleCard(JPanel panel) {
        panel.setOpaque(true);
        panel.setBackground(SURFACE);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER),
                new EmptyBorder(18, 20, 18, 20)));
    }

    public static JPanel header(String title, String subtitle) {
        JPanel panel = new JPanel(new BorderLayout(0, 4));
        JLabel titleLabel = new JLabel(title);
        JLabel subtitleLabel = new JLabel(subtitle);
        panel.add(titleLabel, BorderLayout.NORTH);
        panel.add(subtitleLabel, BorderLayout.CENTER);
        styleHeader(panel, titleLabel, subtitleLabel);
        return panel;
    }

    public static void styleHeader(JPanel panel, JLabel title, JLabel subtitle) {
        panel.setOpaque(true);
        panel.setBackground(HEADER);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 2, 0, PRIMARY),
                new EmptyBorder(18, 24, 18, 24)));
        title.setFont(fontHeading(19f));
        title.setForeground(SIDEBAR_TEXT);
        if (subtitle != null) {
            subtitle.setFont(fontBody(12.5f));
            subtitle.setForeground(SIDEBAR_MUTED);
        }
    }

    public static void primaryButton(JButton button) {
        styleButton(button, "#E04400", "#FFFFFF", "#E04400", "#C73C00", "#AD3400");
    }

    public static void secondaryButton(JButton button) {
        styleButton(button, "#FFFFFF", "#181816", "#8A867C", "#EBE8E0", "#DFDCD2");
    }

    public static void dangerButton(JButton button) {
        styleButton(button, "#991B1B", "#FFFFFF", "#991B1B", "#7F1D1D", "#681616");
    }

    private static void styleButton(JButton button, String background, String foreground,
            String border, String hover, String pressed) {
        if (button == null) {
            return;
        }
        button.setFont(fontHeading(13f));
        button.setMargin(new Insets(8, 16, 8, 16));
        button.setFocusPainted(false);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.putClientProperty(FlatClientProperties.STYLE,
                "arc: 4; borderWidth: 1; focusWidth: 1"
                + "; background: " + background
                + "; foreground: " + foreground
                + "; borderColor: " + border
                + "; hoverBorderColor: #1C1C1A"
                + "; focusedBorderColor: #1C1C1A"
                + "; focusedBackground: " + background
                + "; hoverBackground: " + hover
                + "; pressedBackground: " + pressed);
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
        field.setFont(fontMono(12.5f));
        field.setBackground(SURFACE_SUBTLE);
        field.setForeground(TEXT);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER),
                new EmptyBorder(7, 10, 7, 10)));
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
        table.setFont(fontBody(13f));
        table.setForeground(TEXT);
        table.setRowHeight(34);
        table.setFillsViewportHeight(true);
        table.setShowVerticalLines(false);
        table.setShowHorizontalLines(true);
        table.setGridColor(BORDER);
        table.setIntercellSpacing(new Dimension(0, 1));
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setSelectionBackground(PRIMARY_TINT);
        table.setSelectionForeground(TEXT);

        JTableHeader header = table.getTableHeader();
        if (header != null) {
            header.setReorderingAllowed(false);
            header.setPreferredSize(new Dimension(0, 38));
            header.setBackground(HEADER);
            header.setForeground(SIDEBAR_TEXT);
            header.setFont(fontMonoBold(11.5f));
        }
    }
}