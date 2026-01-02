package ui;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.Calendar;

import dao.ExpenseDAO;
import model.Expense;
import model.User;

public class DashboardFrame extends JFrame {
    private User currentUser;
    private ExpenseDAO expenseDAO = new ExpenseDAO();
    private JTextArea displayArea;
    private JLabel balanceLabel;

    public DashboardFrame(User user) {
        this.currentUser = user;
        setTitle("Dashboard - " + user.getUsername());
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(245, 245, 255));
        setLayout(new BorderLayout(10, 10));

        // Top panel
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 10));
        top.setBackground(new Color(176, 224, 230));

        JButton btnAdd = new JButton("Add Expense");
        JButton btnView = new JButton("View All Expenses");
        JButton btnMonthly = new JButton("View Monthly Summary");
        JButton btnCompare = new JButton("Compare Categories");
        JButton btnChart = new JButton("Show Pie Chart");
        JButton btnLogout = new JButton("Logout");

        btnAdd.setBackground(new Color(255, 182, 193));
        btnView.setBackground(new Color(152, 251, 152));
        btnMonthly.setBackground(new Color(255, 228, 181));
        btnCompare.setBackground(new Color(221, 160, 221));
        btnChart.setBackground(new Color(173, 216, 230));
        btnLogout.setBackground(new Color(240, 128, 128));

        top.add(btnAdd); top.add(btnView); top.add(btnMonthly);
        top.add(btnCompare); top.add(btnChart); top.add(btnLogout);
        add(top, BorderLayout.NORTH);

        // Center area
        displayArea = new JTextArea();
        displayArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        displayArea.setEditable(false);
        add(new JScrollPane(displayArea), BorderLayout.CENTER);

        // Right panel (budget + remaining)
        JPanel right = new JPanel();
        right.setPreferredSize(new Dimension(260, 0));
        right.setBackground(new Color(255, 250, 240));
        right.setLayout(new BoxLayout(right, BoxLayout.Y_AXIS));
        right.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        JLabel lblUser = new JLabel("User: " + currentUser.getUsername());
        lblUser.setFont(new Font("SansSerif", Font.BOLD, 14));
        lblUser.setAlignmentX(Component.LEFT_ALIGNMENT);
        right.add(lblUser);
        right.add(Box.createRigidArea(new Dimension(0,10)));

        JLabel lblBudget = new JLabel("Monthly Budget: ₹ " + String.format("%.2f", currentUser.getMonthlyBudget()));
        lblBudget.setAlignmentX(Component.LEFT_ALIGNMENT);
        right.add(lblBudget);
        right.add(Box.createRigidArea(new Dimension(0,8)));

        balanceLabel = new JLabel("Remaining: ₹ " + String.format("%.2f", getRemaining()));
        balanceLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        balanceLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        right.add(balanceLabel);
        right.add(Box.createVerticalGlue());
        add(right, BorderLayout.EAST);

        // Button actions
        btnAdd.addActionListener(e -> new AddExpenseFrame(currentUser).setVisible(true));
        btnView.addActionListener(e -> showAllExpenses());
        btnMonthly.addActionListener(e -> showMonthlySummary());
        btnCompare.addActionListener(e -> showCompare());
        btnChart.addActionListener(e -> new ChartFrame(currentUser).setVisible(true));
        btnLogout.addActionListener(e -> { new LoginFrame().setVisible(true); dispose(); });

        addWindowFocusListener(new java.awt.event.WindowAdapter() {
            public void windowGainedFocus(java.awt.event.WindowEvent e) {
                updateAfterActions();
            }
        });

        showAllExpenses();
    }

    private void updateAfterActions() {
        balanceLabel.setText("Remaining: ₹ " + String.format("%.2f", getRemaining()));
        showAllExpenses();
    }

    private double getRemaining() {
        Calendar cal = Calendar.getInstance();
        int year = cal.get(Calendar.YEAR);
        int month = cal.get(Calendar.MONTH) + 1;
        double spent = expenseDAO.getTotalExpense(currentUser.getUserId(), month, year);
        return currentUser.getMonthlyBudget() - spent;
    }

    // ✅ Fixed: date and note displayed correctly and aligned
    private void showAllExpenses() {
        List<Expense> list = expenseDAO.getExpensesByUser(currentUser.getUserId());
        StringBuilder sb = new StringBuilder();
    
        sb.append(String.format("%-12s | %-14s | %-12s | %-20s\n", 
                "Date", "Category", "Amount (₹)", "Note"));
        sb.append("---------------------------------------------------------------------\n");
    
        for (Expense e : list) {
            sb.append(String.format("%-12s | %-14s | %-12.2f | %-20s\n",
                    e.getDate(), e.getCategory(), e.getAmount(), e.getNote()));
        }
    
        double total = expenseDAO.getTotalExpense(currentUser.getUserId(), 
                        LocalDate.now().getMonthValue(), LocalDate.now().getYear());
    
        sb.append("\nTotal spent this month: ₹").append(String.format("%.2f", total));
        sb.append("\nRemaining: ₹").append(String.format("%.2f", getRemaining()));
    
        displayArea.setText(sb.toString());
    }
    private void showMonthlySummary() {
        try {
            String monthStr = JOptionPane.showInputDialog(this, "Enter month (1-12):");
            String yearStr = JOptionPane.showInputDialog(this, "Enter year (e.g., 2025):");

            int month = Integer.parseInt(monthStr);
            int year = Integer.parseInt(yearStr);

            Map<String, Double> map = expenseDAO.getCategoryWiseSum(currentUser.getUserId(), month, year);
            StringBuilder sb = new StringBuilder();
            sb.append("Category-wise summary for " + month + "/" + year + ":\n\n");

            double total = 0;
            for (Map.Entry<String, Double> en : map.entrySet()) {
                sb.append(String.format("%-15s : ₹ %.2f\n", en.getKey(), en.getValue()));
                total += en.getValue();
            }
            sb.append("\nTotal: ₹").append(String.format("%.2f", total));
            sb.append("\nRemaining: ₹").append(String.format("%.2f", currentUser.getMonthlyBudget() - total));

            displayArea.setText(sb.toString());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Please enter valid month/year!");
        }
    }

    private void showCompare() {
        Calendar cal = Calendar.getInstance();
        int year = cal.get(Calendar.YEAR);
        int month = cal.get(Calendar.MONTH) + 1;

        Map<String, Double> curr = expenseDAO.getCategoryWiseSum(currentUser.getUserId(), month, year);
        int prevMonth = month == 1 ? 12 : month - 1;
        int prevYear = month == 1 ? year - 1 : year;
        Map<String, Double> prev = expenseDAO.getCategoryWiseSum(currentUser.getUserId(), prevMonth, prevYear);

        Map<String, Double> combined = new HashMap<>();
        for (String k : curr.keySet()) combined.put(k, 0.0);
        for (String k : prev.keySet()) combined.put(k, 0.0);

        StringBuilder sb = new StringBuilder();
        sb.append("Category comparison: Current month vs Previous month\n\n");
        for (String cat : combined.keySet()) {
            double c = curr.getOrDefault(cat, 0.0);
            double p = prev.getOrDefault(cat, 0.0);
            sb.append(String.format("%-12s : ₹%.2f  vs  ₹%.2f  (Change: %+,.2f)\n", cat, c, p, (c - p)));
        }
        displayArea.setText(sb.toString());
    }
}