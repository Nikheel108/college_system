package com.college.ui;

import com.college.util.Theme;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

/**
 * Modern Role Selection Page.
 */
public class RoleSelectionPage extends JFrame {
    public RoleSelectionPage() {
        setTitle("Select Role");
        setSize(500, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(Theme.BG_LIGHT);
        setContentPane(mainPanel);

        JLabel title = new JLabel("Choose Your Account Type", SwingConstants.CENTER);
        title.setFont(Theme.SUBTITLE);
        title.setBorder(new EmptyBorder(30, 0, 10, 0));
        mainPanel.add(title, BorderLayout.NORTH);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 40));
        buttons.setOpaque(false);

        JButton studentBtn = createRoleButton("I AM A STUDENT", Theme.PRIMARY);
        JButton facultyBtn = createRoleButton("I AM FACULTY", new Color(44, 62, 80));

        studentBtn.addActionListener(e -> {
            new StudentRegistrationForm().setVisible(true);
            this.dispose();
        });
        facultyBtn.addActionListener(e -> {
            new FacultyRegistrationForm().setVisible(true);
            this.dispose();
        });

        buttons.add(studentBtn);
        buttons.add(facultyBtn);
        mainPanel.add(buttons, BorderLayout.CENTER);
    }

    private JButton createRoleButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setPreferredSize(new Dimension(200, 100));
        btn.setFont(Theme.HEADER);
        btn.setForeground(Color.WHITE);
        btn.setBackground(color);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createLineBorder(color.darker(), 2));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }
}
