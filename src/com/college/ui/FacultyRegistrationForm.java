package com.college.ui;

import com.college.dao.FacultyDAO;
import com.college.util.DialogUtil;
import com.college.util.ValidationUtil;
import com.college.util.Theme;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

/**
 * Modern Faculty Registration Form.
 */
public class FacultyRegistrationForm extends JFrame {
    private JTextField nameF, emailF, deptF;
    private JPasswordField passF, confirmF;

    public FacultyRegistrationForm() {
        setupUI();
    }

    private void setupUI() {
        setTitle("Faculty Registration Portal");
        setSize(500, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(Theme.BG_LIGHT);
        setContentPane(mainPanel);

        // Header
        JPanel header = new JPanel();
        header.setBackground(new Color(44, 62, 80)); // Professional Dark
        header.setPreferredSize(new Dimension(getWidth(), 80));
        JLabel title = new JLabel("Faculty Onboarding");
        title.setFont(Theme.SUBTITLE);
        title.setForeground(Color.WHITE);
        header.add(title);
        mainPanel.add(header, BorderLayout.NORTH);

        // Form
        JPanel form = new JPanel();
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));
        form.setBackground(Color.WHITE);
        form.setBorder(new EmptyBorder(30, 40, 30, 40));

        nameF = addFormField(form, "Full Name");
        emailF = addFormField(form, "Institutional Email");
        deptF = addFormField(form, "Department");
        passF = (JPasswordField) addFormField(form, "Password", true);
        confirmF = (JPasswordField) addFormField(form, "Confirm Password", true);

        JButton submit = new JButton("CREATE ACCOUNT");
        Theme.styleButton(submit);
        submit.setBackground(new Color(44, 62, 80));
        submit.setAlignmentX(Component.CENTER_ALIGNMENT);
        submit.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        submit.addActionListener(e -> handleSubmit());
        
        form.add(Box.createVerticalStrut(20));
        form.add(submit);

        mainPanel.add(new JScrollPane(form), BorderLayout.CENTER);
    }

    private JTextField addFormField(JPanel p, String label) {
        return addFormField(p, label, false);
    }

    private JTextField addFormField(JPanel p, String label, boolean isPassword) {
        JLabel l = new JLabel(label);
        l.setFont(Theme.HEADER);
        l.setForeground(Theme.TEXT_MAIN);
        l.setAlignmentX(Component.LEFT_ALIGNMENT);
        p.add(l);
        p.add(Box.createVerticalStrut(5));

        JTextField field = isPassword ? new JPasswordField() : new JTextField();
        Theme.styleTextField(field);
        field.setAlignmentX(Component.LEFT_ALIGNMENT);
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        p.add(field);
        p.add(Box.createVerticalStrut(15));
        return field;
    }

    private void handleSubmit() {
        String name = nameF.getText();
        String email = emailF.getText();
        String pass = new String(passF.getPassword());
        String confirm = new String(confirmF.getPassword());

        if (ValidationUtil.isEmpty(name, email, pass)) {
            DialogUtil.showWarning(this, "All fields are required.");
            return;
        }

        if (!pass.equals(confirm)) {
            DialogUtil.showError(this, "Passwords do not match.");
            return;
        }

        if (FacultyDAO.registerFaculty(name, email, deptF.getText(), pass)) {
            DialogUtil.showSuccess(this, "Faculty account created successfully!");
            this.dispose();
            new LoginPage().setVisible(true);
        }
    }
}
