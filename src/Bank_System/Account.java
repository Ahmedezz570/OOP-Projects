package Bank_System;

public abstract class Account {
    protected String accountNumber;
    protected double balance;

    public Account (String accountNumber , double balance){
        this.accountNumber = accountNumber;
        this.balance = balance;
    };

    public void deposit (double amount){
        if (amount <= 0){
            throw new IllegalArgumentException("Deposit Account Must Be > 1 ");
        }
        balance += amount;

        System.out.println("New Balance "+ balance);
    };

    public void withdraw (double amount){
        if (amount > balance){
            throw new IllegalArgumentException("You are Poor");
        }
        balance -= amount;
        System.out.println("New Balance "+ balance);
    }
    public double getBalance (){
        return balance;
    }

    public String getAccountNumber (){
        return accountNumber;
    }

    public abstract double calculateInterest();
}
