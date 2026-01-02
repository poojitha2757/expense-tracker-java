package ui;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import dao.ExpenseDAO;
import model.Expense;
import model.User;

public class AddExpenseFrame extends JFrame {
    private JTextField amountField;
    private JTextField categoryField;
    private JTextField noteField;
    private JTextField dateField; // NEW: For date input
    private ExpenseDAO expenseDAO = new ExpenseDAO();
    private User currentUser;

    public AddExpenseFrame(User user) {
        this.currentUser = user;
        setTitle("Add Expense");
        setSize(400, 320);
        setLayout(new GridLayout(6, 2, 10, 10));
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(245, 245, 255));

        // Amount
        add(new JLabel("Amount:"));
        amountField = new JTextField();
        add(amountField);

        // Category
        add(new JLabel("Category:"));
        categoryField = new JTextField();
        add(categoryField);

        // Note
        add(new JLabel("Note:"));
        noteField = new JTextField();
        add(noteField);

        // Date (editable)
        add(new JLabel("Date (YYYY-MM-DD):"));
        dateField = new JTextField(LocalDate.now().toString()); // default = today
        add(dateField);

        // Buttons
        JButton addButton = new JButton("Add");
        JButton cancelButton = new JButton("Cancel");
        add(addButton);
        add(cancelButton);

        addButton.setBackground(new Color(144, 238, 144));
        cancelButton.setBackground(new Color(255, 182, 193));

        addButton.addActionListener(e -> addExpense());
        cancelButton.addActionListener(e -> dispose());

        setVisible(true);
    }

    private void addExpense() {
        try {
            double amount = Double.parseDouble(amountField.getText().trim());
            String category = categoryField.getText().trim();
            String note = noteField.getText().trim();
            String date = dateField.getText().trim(); // take user input

            if (category.isEmpty() || date.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields properly!");
                return;
            }

            // Create and save expense
            // create and save expense (Option A: do not expect a return value)
            Expense expense = new Expense(currentUser.getUserId(), category, amount, note, date);

            // If your DAO.addExpense is void, call it and assume success (or show appropriate message)
            try {
                expenseDAO.addExpense(expense); // call (void)
                JOptionPane.showMessageDialog(this, "Expense added successfully!");
                dispose();
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error: Could not add expense.");
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Amount must be a number!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "An error occurred while adding the expense.");
        }
    }
}