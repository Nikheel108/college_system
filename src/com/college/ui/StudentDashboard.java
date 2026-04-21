package com.college.ui;

import com.college.dao.StudentDAO;
import com.college.dao.CourseDAO;
import com.college.util.DialogUtil;
import com.college.util.Theme;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.ResultSet;

/**
 * Modern Student Dashboard with sidebar navigation.
 */
public class StudentDashboard extends JFrame {
    private int studentId;
    private String username;
    private JPanel contentArea;
    private CardLayout cardLayout;

    public StudentDashboard(int studentId, String username) {
        this.studentId = studentId;
        this.username = username;
        setupUI();
    }

    private void setupUI() {
        setTitle("Student Portal - " + username);
        setSize(1000, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main Container
        JPanel mainPanel = new JPanel(new BorderLayout());
        setContentPane(mainPanel);

        // Sidebar
        JPanel sidebar = createSidebar();
        mainPanel.add(sidebar, BorderLayout.WEST);

        // Content Area with CardLayout
        cardLayout = new CardLayout();
        contentArea = new JPanel(cardLayout);
        contentArea.setBackground(Theme.BG_LIGHT);
        
        contentArea.add(createOverviewPanel(), "Overview");
        contentArea.add(createCoursesPanel(), "Courses");
        
        mainPanel.add(contentArea, BorderLayout.CENTER);
    }

    private JPanel createSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(250, getHeight()));
        sidebar.setBackground(Theme.PRIMARY);
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(new EmptyBorder(20, 0, 20, 0));

        // Profile Section
        JLabel logoLabel = new JLabel("STUDENT PORTAL");
        logoLabel.setFont(Theme.HEADER);
        logoLabel.setForeground(Color.WHITE);
        logoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        sidebar.add(logoLabel);
        sidebar.add(Box.createVerticalStrut(30));

        // Nav Buttons
        sidebar.add(createNavButton("Overview", "Overview"));
        sidebar.add(Box.createVerticalStrut(10));
        sidebar.add(createNavButton("Courses", "Courses"));
        
        sidebar.add(Box.createVerticalGlue());

        // Logout
        JButton logoutBtn = new JButton("Logout");
        logoutBtn.setFont(Theme.HEADER);
        logoutBtn.setForeground(Color.WHITE);
        logoutBtn.setBackground(new Color(255, 255, 255, 50));
        logoutBtn.setBorderPainted(false);
        logoutBtn.setFocusPainted(false);
        logoutBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        logoutBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        logoutBtn.setMaximumSize(new Dimension(200, 40));
        logoutBtn.addActionListener(e -> {
            this.dispose();
            new LoginPage().setVisible(true);
        });
        sidebar.add(logoutBtn);

        return sidebar;
    }

    private JButton createNavButton(String text, String cardName) {
        JButton btn = new JButton(text);
        btn.setFont(Theme.HEADER);
        btn.setForeground(Color.WHITE);
        btn.setBackground(new Color(255, 255, 255, 30));
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setMaximumSize(new Dimension(250, 50));
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setMargin(new Insets(0, 30, 0, 0));
        btn.addActionListener(e -> cardLayout.show(contentArea, cardName));
        return btn;
    }

    private JPanel createOverviewPanel() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(Theme.BG_LIGHT);
        p.setBorder(new EmptyBorder(40, 40, 40, 40));

        // Header
        JLabel header = new JLabel("Welcome back, " + username + "!");
        header.setFont(Theme.TITLE);
        header.setForeground(Theme.PRIMARY);
        p.add(header, BorderLayout.NORTH);

        // Stats Grid
        JPanel statsGrid = new JPanel(new GridLayout(1, 3, 20, 0));
        statsGrid.setOpaque(false);
        
        try {
            ResultSet rs = StudentDAO.getStudentStats(studentId);
            if (rs.next()) {
                statsGrid.add(createStatCard("CGPA", String.format("%.2f", rs.getDouble("cgpa")), Theme.SUCCESS));
                statsGrid.add(createStatCard("Attendance", String.format("%.1f%%", rs.getDouble("attendance")), Theme.ACCENT));
                statsGrid.add(createStatCard("Active Courses", String.valueOf(rs.getInt("courses")), Theme.SECONDARY));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        p.add(statsGrid, BorderLayout.CENTER);
        return p;
    }

    private JPanel createStatCard(String title, String value, Color color) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(230, 230, 230), 1),
            new EmptyBorder(20, 20, 20, 20)
        ));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(Theme.SMALL);
        titleLabel.setForeground(Theme.TEXT_LIGHT);
        
        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(Theme.TITLE);
        valueLabel.setForeground(color);

        card.add(titleLabel);
        card.add(Box.createVerticalStrut(10));
        card.add(valueLabel);
        
        return card;
    }

    private JPanel createCoursesPanel() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(Theme.BG_LIGHT);
        p.setBorder(new EmptyBorder(40, 40, 40, 40));

        JLabel title = new JLabel("Your Courses");
        title.setFont(Theme.TITLE);
        title.setForeground(Theme.PRIMARY);
        p.add(title, BorderLayout.NORTH);

        // Placeholder for course list
        JPanel content = new JPanel(new GridBagLayout());
        content.setOpaque(false);
        
        JButton enrollBtn = new JButton("Enroll in New Course");
        Theme.styleButton(enrollBtn);
        enrollBtn.addActionListener(e -> {
            if (CourseDAO.enrollStudent(studentId, 1)) {
                DialogUtil.showSuccess(this, "Enrolled Successfully!");
            } else {
                DialogUtil.showWarning(this, "Enrollment failed.");
            }
        });
        
        content.add(enrollBtn);
        p.add(content, BorderLayout.CENTER);

        return p;
    }
}
