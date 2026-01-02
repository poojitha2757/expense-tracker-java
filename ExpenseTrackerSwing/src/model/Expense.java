package model;

public class Expense {
    private int userId;
    private String category;
    private double amount;
    private String note;
    private String date;

    // ✅ 5-parameter constructor
    public Expense(int userId, String category, double amount, String note, String date) {
        this.userId = userId;
        this.category = category;
        this.amount = amount;
        this.note = note;
        this.date = date;
    }

    // ✅ Optional extra constructor (some old code may use it)
    public Expense(int userId, String category, double amount, String note) {
        this(userId, category, amount, note, "");
    }

    // ✅ Getters
    public int getUserId() { return userId; }
    public String getCategory() { return category; }
    public double getAmount() { return amount; }
    public String getNote() { return note; }
    public String getDate() { return date; }

    // ✅ Setters (if needed)
    public void setUserId(int userId) { this.userId = userId; }
    public void setCategory(String category) { this.category = category; }
    public void setAmount(double amount) { this.amount = amount; }
    public void setNote(String note) { this.note = note; }
    public void setDate(String date) { this.date = date; }
}