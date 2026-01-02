package service;
import model.Expense;
import java.util.*;

public class AnalyticsService {

    // Calculate total per category
    public Map<String, Double> getCategoryTotals(List<Expense> expenses) {
        Map<String, Double> totals = new HashMap<>();
        for (Expense e : expenses) {
            totals.put(e.getCategory(),
                    totals.getOrDefault(e.getCategory(), 0.0) + e.getAmount());
        }
        return totals;
    }

    // Find the top spending category
    public String getTopCategory(List<Expense> expenses) {
        Map<String, Double> totals = getCategoryTotals(expenses);
        String top = "None";
        double max = 0.0;
        for (Map.Entry<String, Double> entry : totals.entrySet()) {
            if (entry.getValue() > max) {
                max = entry.getValue();
                top = entry.getKey();
            }
        }
        return top + " (₹" + max + ")";
    }

    // Calculate total expense
    public double getTotalExpense(List<Expense> expenses) {
        double total = 0;
        for (Expense e : expenses)
            total += e.getAmount();
        return total;
    }
}
