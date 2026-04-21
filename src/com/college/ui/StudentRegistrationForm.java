package com.college.ui;

import com.college.dao.RequestDAO;
import com.college.util.DialogUtil;
import com.college.util.ValidationUtil;
import com.college.util.Theme;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

/**
 * Modern Student Registration Form.
 */
public class StudentRegistrationForm extends JFrame {
    private JTextField nameF, emailF, phoneF, branchF, yearF;
    private JPasswordField passF, confirmF;

    public StudentRegistrationForm() {
        setupUI();
    }

    private void setupUI() {
        setTitle("Student Enrollment Form");
        setSize(500, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(Theme.BG_LIGHT);
        setContentPane(mainPanel);

        // Header
        JPanel header = new JPanel();
        header.setBackground(Theme.PRIMARY);
        header.setPreferredSize(new Dimension(getWidth(), 80));
        JLabel title = new JLabel("Create Student Account");
        title.setFont(Theme.SUBTITLE);
        title.setForeground(Color.WHITE);
        header.add(title);
        mainPanel.add(header, BorderLayout.NORTH);

        // Form Panel
        JPanel form = new JPanel();
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));
        form.setBackground(Color.WHITE);
        form.setBorder(new EmptyBorder(30, 40, 30, 40));

        nameF = addFormField(form, "Full Name");
        emailF = addFormField(form, "Email Address");
        phoneF = addFormField(form, "Phone Number");
        branchF = addFormField(form, "Department / Branch");
        yearF = addFormField(form, "Academic Year");
        passF = (JPasswordField) addFormField(form, "Password", true);
        confirmF = (JPasswordField) addFormField(form, "Confirm Password", true);

        JButton submit = new JButton("SUBMIT REGISTRATION");
        Theme.styleButton(submit);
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
        String phone = phoneF.getText();
        String pass = new String(passF.getPassword());
        String confirm = new String(confirmF.getPassword());

        if (ValidationUtil.isEmpty(name, email, phone, pass)) {
            DialogUtil.showWarning(this, "All fields are required.");
            return;
        }

        if (!ValidationUtil.isValidEmail(email)) {
            DialogUtil.showError(this, "Invalid email format.");
            return;
        }

        if (!pass.equals(confirm)) {
            DialogUtil.showError(this, "Passwords do not match.");
            return;
        }

        if (RequestDAO.submitRegistration(name, email, phone, branchF.getText(), yearF.getText(), pass)) {
            DialogUtil.showSuccess(this, "Registration request submitted for approval!");
            this.dispose();
            new LoginPage().setVisible(true);
        }
    }
}
