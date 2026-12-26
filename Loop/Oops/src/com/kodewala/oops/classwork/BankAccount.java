package com.kodewala.oops.classwork;


public class BankAccount {

    // Private instance variables (Encapsulation)
    private String accountHolderName;
    private String accountNumber;
    private double balance;

    // Constructor
    public BankAccount(String accountHolderName,
                       String accountNumber,
                       double balance) {
        this.accountHolderName = accountHolderName;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // Getter methods: allow reading account details
    public String getAccountHolderName() {
        return accountHolderName;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    // Fund transfer method
    public boolean transferFunds(BankAccount receiver,
                                 double amount) {

        if (amount <= 0) {
            System.out.println("Transfer amount must be positive.");
//            return false;
        }

        if (amount > this.balance) {
            System.out.println("Insufficient balance.");
//            return false;
        }

        this.balance -= amount;
        receiver.balance += amount;

        System.out.println("Transfer successful!");
        return true;
    }
}
