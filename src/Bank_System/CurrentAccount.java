package Bank_System;

public class CurrentAccount extends Account {
    private double overdraftLimit;

    public CurrentAccount(String accountNumber, double initialBalance, double overdraftLimit) {
        super(accountNumber, initialBalance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount) {
        if (amount > balance + overdraftLimit) {
            throw new IllegalArgumentException("Overdraft limit exceeded!");
        }
        balance -= amount;
        System.out.println(amount + " withdrawn. New balance: " + balance);
    }

    @Override
    public double calculateInterest() {
        return 0;
}
}
