package ui;

import javax.swing.*;
import java.awt.*;
import java.util.*;
import dao.ExpenseDAO;
import model.Expense;
import model.User;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PiePlot;
import org.jfree.data.general.DefaultPieDataset;

public class ChartFrame extends JFrame {

    public ChartFrame(User user) {
        setTitle("Category-wise Expense Pie Chart");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        ExpenseDAO dao = new ExpenseDAO();
        Calendar cal = Calendar.getInstance();
        int year = cal.get(Calendar.YEAR);
        int month = cal.get(Calendar.MONTH) + 1;

        Map<String, Double> totals = dao.getCategoryWiseSum(user.getUserId(), month, year);

        DefaultPieDataset dataset = new DefaultPieDataset();
        for (Map.Entry<String, Double> en : totals.entrySet()) {
            dataset.setValue(en.getKey(), en.getValue());
        }

        if (dataset.getItemCount() == 0) {
            JOptionPane.showMessageDialog(this, "No expenses found for this month to display chart.");
            return;
        }

        JFreeChart chart = ChartFactory.createPieChart(
                "Expenses by Category - " + month + "/" + year,
                dataset, true, true, false);

        // styling
        chart.setBackgroundPaint(new Color(245, 245, 250));
        PiePlot plot = (PiePlot) chart.getPlot();
        plot.setBackgroundPaint(Color.white);
        plot.setLabelFont(new Font("SansSerif", Font.PLAIN, 12));
        plot.setCircular(true);
        plot.setLabelGap(0.02);

        ChartPanel panel = new ChartPanel(chart);
        setContentPane(panel);
    }
}