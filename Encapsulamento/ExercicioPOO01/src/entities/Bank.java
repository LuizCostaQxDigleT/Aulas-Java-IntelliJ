package entities;

public class Bank {
    private String holder;
    private int account;
    private double balance;

    public Bank(String holder, int account) {
        this.holder = holder;
        this.account = account;
    }

    public Bank(String holder, int account, double initialDeposit) {
        this.account = account;
        this.holder = holder;
        deposit(initialDeposit);
    }

    public int getAccount() {
        return account;
    }

    public String getHolder() {
        return holder;
    }

    public void setHolder(String holder) {
        this.holder = holder;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) {
        balance -= amount + 5.0;
    }

    public String toString() {
        return "Account "
                + account
                + ", Holder: "
                + holder
                + ", Balance $ "
                + String.format("%.2f", balance);
    }

}
