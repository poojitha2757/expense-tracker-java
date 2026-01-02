package ui;

import javax.swing.*;
import java.awt.*;
import dao.UserDAO;
import model.User;

public class RegisterFrame extends JFrame {
    private JTextField userField;
    private JPasswordField passField;
    private JTextField budgetField;
    private UserDAO userDAO = new UserDAO();

    public RegisterFrame() {
        setTitle("Register - Expense Tracker");
        setSize(460, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(new Color(255, 250, 240));
        setLayout(null);

        JLabel lblTitle = new JLabel("Create Account");
        lblTitle.setFont(new Font("SansSerif", Font.BOLD, 18));
        lblTitle.setBounds(150, 10, 200, 30);
        add(lblTitle);

        JLabel lblUser = new JLabel("Username:");
        lblUser.setBounds(50, 60, 90, 25);
        add(lblUser);

        userField = new JTextField();
        userField.setBounds(160, 60, 220, 25);
        add(userField);

        JLabel lblPass = new JLabel("Password:");
        lblPass.setBounds(50, 100, 90, 25);
        add(lblPass);

        passField = new JPasswordField();
        passField.setBounds(160, 100, 220, 25);
        add(passField);

        JLabel lblBudget = new JLabel("Monthly Budget (₹):");
        lblBudget.setBounds(50, 140, 120, 25);
        add(lblBudget);

        budgetField = new JTextField();
        budgetField.setBounds(180, 140, 200, 25);
        add(budgetField);

        JButton btnRegister = new JButton("Register");
        btnRegister.setBounds(160, 190, 100, 30);
        btnRegister.setBackground(new Color(173, 216, 230));
        add(btnRegister);

        JButton btnCancel = new JButton("Cancel");
        btnCancel.setBounds(280, 190, 100, 30);
        btnCancel.setBackground(new Color(240, 128, 128));
        add(btnCancel);

        btnRegister.addActionListener(e -> doRegister());
        btnCancel.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });
    }

    private void doRegister() {
        String username = userField.getText().trim();
        String password = new String(passField.getPassword()).trim();
        String budgetStr = budgetField.getText().trim();
        double budget = 0;
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter username and password");
            return;
        }
        try {
            if (!budgetStr.isEmpty()) budget = Double.parseDouble(budgetStr);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter a valid budget amount");
            return;
        }

        User user = new User(username, password, budget);
        boolean ok = userDAO.registerUser(user);
        if (ok) {
            JOptionPane.showMessageDialog(this, "Registration successful. Please login.");
            new LoginFrame().setVisible(true);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Registration failed (username may already exist).");
        }
    }
}