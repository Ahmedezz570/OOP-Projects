package Bank_System;

public class Test {
    public static void main(String[] args) {
        Bank bank = new Bank("National Bank");

        Customer c1 = new Customer("Omar", "C001");
        Account acc1 = new SavingsAccount("A001", 1000, 5);
        Account acc2 = new CurrentAccount("A002", 2000, 500);

        c1.addAccount(acc1);
        c1.addAccount(acc2);
        bank.addCustomer(c1);

        acc1.deposit(500);
        acc1.withdraw(200);
        System.out.println("Interest on Savings: " + acc1.calculateInterest());

        bank.transfer(acc1, acc2, 300);

        System.out.println("Final Balances:");
        System.out.println("Account 1: " + acc1.getBalance());
        System.out.println("Account 2: " + acc2.getBalance());
}

}
