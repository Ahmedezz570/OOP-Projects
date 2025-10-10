package Bank_System;

import java.util.ArrayList;
import java.util.List;

public class Bank {
    private String name;
    private List<Customer> customers;

    public Bank(String name) {
        this.name = name;
        this.customers = new ArrayList<>();
    }

    public void addCustomer (Customer customer){
        customers.add(customer);
    }

    public Customer findCustomer (String customerId){
        for(Customer c : customers){
            if(c.getCustomerId().equals(customerId)){
                return c;
            }
        }
        return null;
    }

    public void transfer (Account from , Account to , double amount){
        from.withdraw(amount);
        to.deposit(amount);
        System.out.println("Transferred " +amount +" from "+ from.getAccountNumber() +" to " + to.getAccountNumber());
    }
}
