package com.college.ui;

import com.college.dao.UserDAO;
import com.college.util.DialogUtil;
import com.college.util.ValidationUtil;
import com.college.util.Theme;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;

/**
 * Fixed and Optimized LoginPage for College Management System.
 */
public class LoginPage extends JFrame {
    private JTextField userField;
    private JPasswordField passField;

    public LoginPage() {
        setupUI();
    }

    private void setupUI() {
        setTitle("College Management System - Login");
        setSize(1000, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Main Panel with Gradient
        JPanel mainPanel = Theme.createGradientPanel();
        mainPanel.setLayout(new GridBagLayout());
        setContentPane(mainPanel);

        // Login Card
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(Color.WHITE); // Solid white to prevent glitches
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 40, 40);
            }
        };
        card.setOpaque(false);
        card.setPreferredSize(new Dimension(450, 550));
        card.setLayout(new GridBagLayout());
        card.setBorder(new EmptyBorder(40, 40, 40, 40));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 0, 5, 0);
        gbc.gridx = 0;

        // Title section
        JLabel titleLabel = new JLabel("ERP LOGIN", SwingConstants.CENTER);
        titleLabel.setFont(Theme.TITLE);
        titleLabel.setForeground(Theme.PRIMARY);
        gbc.gridy = 0;
        card.add(titleLabel, gbc);

        JLabel subTitle = new JLabel("Enter your credentials below", SwingConstants.CENTER);
        subTitle.setFont(Theme.SMALL);
        subTitle.setForeground(Theme.TEXT_LIGHT);
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 30, 0);
        card.add(subTitle, gbc);

        // Username Field
        JLabel uLabel = new JLabel("USERNAME");
        uLabel.setFont(Theme.HEADER);
        uLabel.setForeground(Theme.TEXT_MAIN);
        gbc.gridy = 2;
        gbc.insets = new Insets(10, 0, 5, 0);
        card.add(uLabel, gbc);

        userField = new JTextField();
        Theme.styleTextField(userField);
        gbc.gridy = 3;
        gbc.insets = new Insets(0, 0, 20, 0);
        card.add(userField, gbc);

        // Password Field
        JLabel pLabel = new JLabel("PASSWORD");
        pLabel.setFont(Theme.HEADER);
        pLabel.setForeground(Theme.TEXT_MAIN);
        gbc.gridy = 4;
        gbc.insets = new Insets(10, 0, 5, 0);
        card.add(pLabel, gbc);

        passField = new JPasswordField();
        Theme.styleTextField(passField);
        gbc.gridy = 5;
        gbc.insets = new Insets(0, 0, 30, 0);
        card.add(passField, gbc);

        // Login Button
        JButton loginBtn = new JButton("LOGIN");
        Theme.styleButton(loginBtn);
        gbc.gridy = 6;
        gbc.insets = new Insets(10, 0, 15, 0);
        card.add(loginBtn, gbc);

        // Register link
        JButton regBtn = new JButton("Don't have an account? Register");
        regBtn.setFont(Theme.SMALL);
        regBtn.setForeground(Theme.PRIMARY);
        regBtn.setContentAreaFilled(false);
        regBtn.setBorderPainted(false);
        regBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        gbc.gridy = 7;
        gbc.insets = new Insets(5, 0, 0, 0);
        card.add(regBtn, gbc);

        // Forgot Password link
        JButton forgotBtn = new JButton("Forgot Password?");
        forgotBtn.setFont(Theme.SMALL);
        forgotBtn.setForeground(Theme.TEXT_LIGHT);
        forgotBtn.setContentAreaFilled(false);
        forgotBtn.setBorderPainted(false);
        forgotBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        gbc.gridy = 8;
        card.add(forgotBtn, gbc);

        mainPanel.add(card);

        // Actions
        loginBtn.addActionListener(e -> handleLogin());
        regBtn.addActionListener(e -> {
            new RoleSelectionPage().setVisible(true);
            this.dispose();
        });
        forgotBtn.addActionListener(e -> new ForgotPasswordDialog(this).setVisible(true));
    }

    private void handleLogin() {
        String user = userField.getText();
        String pass = new String(passField.getPassword());

        if (ValidationUtil.isEmpty(user, pass)) {
            DialogUtil.showWarning(this, "Please fill all fields.");
            return;
        }

        String role = UserDAO.authenticate(user, pass);
        if (role != null) {
            DialogUtil.showSuccess(this, "Welcome " + user);
            this.dispose();
            if (role.equalsIgnoreCase("Student")) {
                new StudentDashboard(UserDAO.getStudentId(user), user).setVisible(true);
            } else if (role.equalsIgnoreCase("Faculty")) {
                new FacultyDashboard(UserDAO.getFacultyId(user), user).setVisible(true);
            } else if (role.equalsIgnoreCase("Admin")) {
                new AdminDashboard(user).setVisible(true);
            }
        } else {
            DialogUtil.showError(this, "Invalid credentials.");
        }
    }

    public static void main(String[] args) {
        com.college.db.DBConnection.initializeDatabase("schema.sql");
        
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {}

        SwingUtilities.invokeLater(() -> new LoginPage().setVisible(true));
    }
}
