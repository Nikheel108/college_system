package com.college.util;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

/**
 * Centralized Theme configuration for the College Management System.
 */
public class Theme {
    // Primary Color Palette - Modern Vibrant Blue/Purple
    public static final Color PRIMARY = new Color(75, 101, 186);    // Royal Blue
    public static final Color SECONDARY = new Color(142, 68, 173);  // Amethyst Purple
    public static final Color ACCENT = new Color(52, 152, 219);     // Peter River Blue
    public static final Color SUCCESS = new Color(46, 204, 113);    // Emerald Green
    public static final Color DANGER = new Color(231, 76, 60);      // Alizarin Red
    public static final Color WARNING = new Color(241, 196, 15);    // Sun Flower Yellow
    
    // Backgrounds and Surfaces
    public static final Color BG_LIGHT = new Color(245, 247, 250);
    public static final Color SURFACE = Color.WHITE;
    public static final Color TEXT_MAIN = new Color(44, 62, 80);
    public static final Color TEXT_LIGHT = new Color(127, 140, 141);
    
    // Fonts
    public static final Font TITLE = new Font("Segoe UI", Font.BOLD, 28);
    public static final Font SUBTITLE = new Font("Segoe UI", Font.BOLD, 18);
    public static final Font HEADER = new Font("Segoe UI", Font.BOLD, 14);
    public static final Font BODY = new Font("Segoe UI", Font.PLAIN, 14);
    public static final Font SMALL = new Font("Segoe UI", Font.PLAIN, 12);

    /**
     * Creates a standard gradient background panel.
     */
    public static JPanel createGradientPanel() {
        return new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, PRIMARY, getWidth(), getHeight(), SECONDARY);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
    }

    /**
     * Styles a button with rounded corners and primary color.
     */
    public static void styleButton(JButton btn) {
        btn.setFont(HEADER);
        btn.setForeground(Color.WHITE);
        btn.setBackground(PRIMARY);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(120, 45));
        
        // For modern feel, use a standard rounded border if needed, 
        // but for now, we keep it simple to avoid glitches.
        btn.setOpaque(true);
    }

    /**
     * Styles a text field with a modern underline look.
     */
    public static void styleTextField(JTextField field) {
        field.setFont(BODY);
        field.setBackground(Color.WHITE); // Use solid white to avoid glitches
        field.setForeground(TEXT_MAIN);
        field.setCaretColor(PRIMARY);
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 2, 0, new Color(189, 195, 199)),
            new EmptyBorder(8, 10, 8, 10)
        ));
    }
}
