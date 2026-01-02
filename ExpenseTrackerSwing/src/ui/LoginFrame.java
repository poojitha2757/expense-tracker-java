package ui;

import javax.swing.*;
import java.awt.*;
import dao.UserDAO;
import model.User;

public class LoginFrame extends JFrame {
    private JTextField userField;
    private JPasswordField passField;
    private UserDAO userDAO = new UserDAO();

    public LoginFrame() {
        setTitle("Expense Tracker - Login");
        setSize(420, 260);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(245, 245, 255));
        setLayout(null);

        JLabel lblTitle = new JLabel("Personal Expense Tracker");
        lblTitle.setFont(new Font("SansSerif", Font.BOLD, 18));
        lblTitle.setBounds(70, 10, 300, 30);
        add(lblTitle);

        JLabel lblUser = new JLabel("Username:");
        lblUser.setBounds(50, 60, 80, 25);
        add(lblUser);

        userField = new JTextField();
        userField.setBounds(140, 60, 200, 25);
        add(userField);

        JLabel lblPass = new JLabel("Password:");
        lblPass.setBounds(50, 100, 80, 25);
        add(lblPass);

        passField = new JPasswordField();
        passField.setBounds(140, 100, 200, 25);
        add(passField);

        JButton btnLogin = new JButton("Login");
        btnLogin.setBounds(140, 140, 90, 30);
        btnLogin.setBackground(new Color(173, 216, 230));
        add(btnLogin);

        JButton btnRegister = new JButton("Register");
        btnRegister.setBounds(250, 140, 90, 30);
        btnRegister.setBackground(new Color(152, 251, 152));
        add(btnRegister);

        btnLogin.addActionListener(e -> doLogin());
        btnRegister.addActionListener(e -> {
            new RegisterFrame().setVisible(true);
            dispose();
        });
    }

    private void doLogin() {
        String username = userField.getText().trim();
        String password = new String(passField.getPassword()).trim();
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter username and password");
            return;
        }

        User user = userDAO.login(username, password);
        if (user != null) {
            // proceed to dashboard
            SwingUtilities.invokeLater(() -> {
                new DashboardFrame(user).setVisible(true);
            });
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Invalid credentials");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new LoginFrame().setVisible(true);
        });
    }
}