package model;

public class User {
    private int userId;
    private String username;
    private String password;
    private double monthlyIncome; // or monthly budget

    // Constructor for registration
    public User(String username, String password, double monthlyIncome) {
        this.username = username;
        this.password = password;
        this.monthlyIncome = monthlyIncome;
    }

    // Constructor for login
    public User(int userId, String username, String password, double monthlyIncome) {
        this.userId = userId;
        this.username = username;
        this.password = password;
        this.monthlyIncome = monthlyIncome;
    }

    public int getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public double getMonthlyIncome() {
        return monthlyIncome;
    }

    // 👇 Added this method for compatibility with DashboardFrame
    public double getMonthlyBudget() {
        return monthlyIncome;
    }

    @Override
    public String toString() {
        return "User [id=" + userId + ", username=" + username + ", monthlyIncome=" + monthlyIncome + "]";
    }
}