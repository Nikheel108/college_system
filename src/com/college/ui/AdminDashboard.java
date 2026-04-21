package com.college.ui;

import com.college.dao.UserDAO;
import com.college.util.Theme;
import com.college.util.TableUtil;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.ResultSet;

/**
 * Modern Admin Dashboard for high-level management.
 */
public class AdminDashboard extends JFrame {
    private String adminName;
    private JPanel contentArea;
    private CardLayout cardLayout;

    public AdminDashboard(String adminName) {
        this.adminName = adminName;
        setupUI();
    }

    private void setupUI() {
        setTitle("Admin Management System - " + adminName);
        setSize(1100, 750);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());
        setContentPane(mainPanel);

        // Sidebar
        JPanel sidebar = createSidebar();
        mainPanel.add(sidebar, BorderLayout.WEST);

        // Content Area
        cardLayout = new CardLayout();
        contentArea = new JPanel(cardLayout);
        contentArea.setBackground(Theme.BG_LIGHT);
        
        contentArea.add(createDashboardPanel(), "Dashboard");
        contentArea.add(createUserManagementPanel(), "Users");
        
        mainPanel.add(contentArea, BorderLayout.CENTER);
    }

    private JPanel createSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(250, getHeight()));
        sidebar.setBackground(new Color(33, 47, 61)); // Dark Admin Sidebar
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(new EmptyBorder(20, 0, 20, 0));

        JLabel logo = new JLabel("ADMIN CONSOLE");
        logo.setFont(Theme.HEADER);
        logo.setForeground(Color.WHITE);
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);
        sidebar.add(logo);
        sidebar.add(Box.createVerticalStrut(40));

        sidebar.add(createNavButton("Overview", "Dashboard"));
        sidebar.add(Box.createVerticalStrut(10));
        sidebar.add(createNavButton("Manage Users", "Users"));
        
        sidebar.add(Box.createVerticalGlue());

        JButton logout = new JButton("Logout");
        logout.setFont(Theme.HEADER);
        logout.setForeground(Color.WHITE);
        logout.setBackground(new Color(231, 76, 60, 150));
        logout.setBorderPainted(false);
        logout.setFocusPainted(false);
        logout.setCursor(new Cursor(Cursor.HAND_CURSOR));
        logout.setAlignmentX(Component.CENTER_ALIGNMENT);
        logout.setMaximumSize(new Dimension(200, 40));
        logout.addActionListener(e -> {
            this.dispose();
            new LoginPage().setVisible(true);
        });
        sidebar.add(logout);

        return sidebar;
    }

    private JButton createNavButton(String text, String cardName) {
        JButton btn = new JButton(text);
        btn.setFont(Theme.HEADER);
        btn.setForeground(Color.WHITE);
        btn.setBackground(new Color(255, 255, 255, 10));
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setMaximumSize(new Dimension(250, 50));
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setMargin(new Insets(0, 30, 0, 0));
        btn.addActionListener(e -> cardLayout.show(contentArea, cardName));
        return btn;
    }

    private JPanel createDashboardPanel() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(Theme.BG_LIGHT);
        p.setBorder(new EmptyBorder(40, 40, 40, 40));

        JLabel header = new JLabel("Admin Overview");
        header.setFont(Theme.TITLE);
        header.setForeground(Theme.TEXT_MAIN);
        p.add(header, BorderLayout.NORTH);

        JPanel stats = new JPanel(new GridLayout(1, 3, 25, 0));
        stats.setOpaque(false);
        stats.add(createStatCard("Total Users", "240", Theme.PRIMARY));
        stats.add(createStatCard("Active Students", "180", Theme.SUCCESS));
        stats.add(createStatCard("Pending Requests", "12", Theme.WARNING));
        
        p.add(stats, BorderLayout.CENTER);
        return p;
    }

    private JPanel createStatCard(String title, String value, Color color) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(230, 230, 230)),
            new EmptyBorder(25, 25, 25, 25)
        ));

        JLabel t = new JLabel(title);
        t.setFont(Theme.HEADER);
        t.setForeground(Theme.TEXT_LIGHT);
        
        JLabel v = new JLabel(value);
        v.setFont(new Font("Segoe UI", Font.BOLD, 36));
        v.setForeground(color);

        card.add(t);
        card.add(Box.createVerticalStrut(10));
        card.add(v);
        return card;
    }

    private JPanel createUserManagementPanel() {
        JPanel p = new JPanel(new BorderLayout(0, 20));
        p.setBackground(Theme.BG_LIGHT);
        p.setBorder(new EmptyBorder(40, 40, 40, 40));

        JLabel title = new JLabel("User Management");
        title.setFont(Theme.TITLE);
        p.add(title, BorderLayout.NORTH);

        // Placeholder for user table
        String[] cols = {"User ID", "Username", "Role", "Email", "Joined Date"};
        Object[][] data = {
            {"1", "admin", "Admin", "admin@college.edu", "2023-01-01"},
            {"2", "student1", "Student", "student1@college.edu", "2023-09-01"},
            {"3", "faculty1", "Faculty", "faculty1@college.edu", "2023-08-15"}
        };
        
        JTable table = new JTable(data, cols);
        table.setRowHeight(35);
        table.setFont(Theme.BODY);
        table.getTableHeader().setFont(Theme.HEADER);
        table.getTableHeader().setBackground(new Color(33, 47, 61));
        table.getTableHeader().setForeground(Color.WHITE);
        
        p.add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT));
        actions.setOpaque(false);
        JButton addBtn = new JButton("Add New User");
        Theme.styleButton(addBtn);
        JButton deleteBtn = new JButton("Delete User");
        Theme.styleButton(deleteBtn);
        deleteBtn.setBackground(Theme.DANGER);
        
        actions.add(addBtn);
        actions.add(deleteBtn);
        p.add(actions, BorderLayout.SOUTH);

        return p;
    }
}
