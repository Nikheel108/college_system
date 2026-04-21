package com.college.ui;

import com.college.dao.UserDAO;
import com.college.util.DialogUtil;
import com.college.util.ValidationUtil;
import com.college.util.Theme;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

/**
 * Modern Password Reset Dialog.
 */
public class ForgotPasswordDialog extends JDialog {
    private JTextField identifierField;
    private JPasswordField newPasswordField;

    public ForgotPasswordDialog(JFrame parent) {
        super(parent, "Secure Password Reset", true);
        setupUI(parent);
    }

    private void setupUI(JFrame parent) {
        setSize(400, 300);
        setLocationRelativeTo(parent);
        setResizable(false);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(new EmptyBorder(30, 40, 30, 40));
        setContentPane(mainPanel);

        JLabel title = new JLabel("Reset Password");
        title.setFont(Theme.SUBTITLE);
        title.setForeground(Theme.PRIMARY);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        mainPanel.add(title);
        mainPanel.add(Box.createVerticalStrut(20));

        identifierField = addFormField(mainPanel, "Username or Email");
        newPasswordField = (JPasswordField) addFormField(mainPanel, "New Password", true);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        btnPanel.setOpaque(false);
        btnPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton cancel = new JButton("Cancel");
        cancel.setFont(Theme.HEADER);
        cancel.setCursor(new Cursor(Cursor.HAND_CURSOR));
        cancel.setContentAreaFilled(false);
        cancel.setBorderPainted(false);
        cancel.addActionListener(e -> dispose());

        JButton reset = new JButton("RESET");
        Theme.styleButton(reset);
        reset.addActionListener(e -> handleReset());

        btnPanel.add(cancel);
        btnPanel.add(reset);
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(btnPanel);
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

    private void handleReset() {
        String id = identifierField.getText();
        String pass = new String(newPasswordField.getPassword());
        if (ValidationUtil.isEmpty(id, pass)) {
            DialogUtil.showWarning(this, "All fields are required.");
            return;
        }
        if (UserDAO.resetPassword(id, pass)) {
            DialogUtil.showSuccess(this, "Password has been successfully reset!");
            dispose();
        } else {
            DialogUtil.showError(this, "User not found or database error.");
        }
    }
}
