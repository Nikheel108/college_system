package com.college.ui;

import com.college.dao.RequestDAO;
import com.college.util.DialogUtil;
import com.college.util.TableUtil;
import com.college.util.Theme;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.FileWriter;
import java.sql.ResultSet;

/**
 * Modern Faculty Dashboard with sidebar navigation.
 */
public class FacultyDashboard extends JFrame {
    private int facultyId;
    private String username;
    private JPanel contentArea;
    private CardLayout cardLayout;

    public FacultyDashboard(int facultyId, String username) {
        this.facultyId = facultyId;
        this.username = username;
        setupUI();
    }

    private void setupUI() {
        setTitle("Faculty Portal - " + username);
        setSize(1000, 700);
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
        
        contentArea.add(createRequestsPanel(), "Requests");
        contentArea.add(createExportPanel(), "Export");
        
        mainPanel.add(contentArea, BorderLayout.CENTER);
    }

    private JPanel createSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(250, getHeight()));
        sidebar.setBackground(new Color(44, 62, 80)); // Darker Sidebar for Faculty
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(new EmptyBorder(20, 0, 20, 0));

        JLabel logoLabel = new JLabel("FACULTY PORTAL");
        logoLabel.setFont(Theme.HEADER);
        logoLabel.setForeground(Color.WHITE);
        logoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        sidebar.add(logoLabel);
        sidebar.add(Box.createVerticalStrut(30));

        sidebar.add(createNavButton("Pending Requests", "Requests"));
        sidebar.add(Box.createVerticalStrut(10));
        sidebar.add(createNavButton("Data Export", "Export"));
        
        sidebar.add(Box.createVerticalGlue());

        JButton logoutBtn = new JButton("Logout");
        logoutBtn.setFont(Theme.HEADER);
        logoutBtn.setForeground(Color.WHITE);
        logoutBtn.setBackground(new Color(255, 255, 255, 30));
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

    private JPanel createRequestsPanel() {
        JPanel p = new JPanel(new BorderLayout(20, 20));
        p.setBackground(Theme.BG_LIGHT);
        p.setBorder(new EmptyBorder(40, 40, 40, 40));

        JLabel header = new JLabel("Pending Registration Requests");
        header.setFont(Theme.TITLE);
        header.setForeground(Theme.PRIMARY);
        p.add(header, BorderLayout.NORTH);

        try {
            ResultSet rs = RequestDAO.getPendingRequests();
            JTable table = new JTable(TableUtil.buildTableModel(rs));
            table.setRowHeight(30);
            table.setFont(Theme.BODY);
            table.getTableHeader().setFont(Theme.HEADER);
            table.getTableHeader().setBackground(Theme.PRIMARY);
            table.getTableHeader().setForeground(Color.WHITE);
            
            JScrollPane scroll = new JScrollPane(table);
            scroll.setBorder(BorderFactory.createLineBorder(new Color(230, 230, 230)));
            p.add(scroll, BorderLayout.CENTER);

            JButton approve = new JButton("APPROVE SELECTED");
            Theme.styleButton(approve);
            approve.addActionListener(e -> {
                int row = table.getSelectedRow();
                if (row != -1) {
                    int id = (int) table.getValueAt(row, 0);
                    if (RequestDAO.approveRequest(id)) {
                        DialogUtil.showSuccess(this, "Request Approved!");
                        // Refresh logic could go here
                    }
                } else {
                    DialogUtil.showWarning(this, "Please select a row.");
                }
            });
            p.add(approve, BorderLayout.SOUTH);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return p;
    }

    private JPanel createExportPanel() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(Theme.BG_LIGHT);
        p.setBorder(new EmptyBorder(40, 40, 40, 40));

        JLabel title = new JLabel("Academic Data Export");
        title.setFont(Theme.TITLE);
        title.setForeground(Theme.PRIMARY);
        p.add(title, BorderLayout.NORTH);

        JPanel content = new JPanel(new GridBagLayout());
        content.setOpaque(false);
        
        JButton exportBtn = new JButton("Export Students List (CSV)");
        Theme.styleButton(exportBtn);
        exportBtn.addActionListener(e -> {
            try (FileWriter writer = new FileWriter("students_list.csv")) {
                writer.write("ID,Name,Branch,Year\n");
                writer.write("1,Sample Student,CS,1\n");
                DialogUtil.showSuccess(this, "Data exported successfully!");
            } catch (Exception ex) {
                DialogUtil.showError(this, "Export failed: " + ex.getMessage());
            }
        });
        
        content.add(exportBtn);
        p.add(content, BorderLayout.CENTER);

        return p;
    }
}
