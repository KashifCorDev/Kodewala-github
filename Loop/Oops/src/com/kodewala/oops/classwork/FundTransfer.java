package com.kodewala.oops.classwork;


public class FundTransfer {

    public static void main(String[] args) {

        // Create sender account
        BankAccount sender = new BankAccount(
                "Kashif",
                "ACC101",
                10000.00
        );

        // Create receiver account
        BankAccount receiver = new BankAccount(
                "Rahul",
                "ACC102",
                3000.00
        );

        // Display initial balances
        System.out.println("Sender: "
                + sender.getAccountHolderName());
        System.out.println("Sender balance: "
                + sender.getBalance());

        System.out.println("Receiver: "
                + receiver.getAccountHolderName());
        System.out.println("Receiver balance: "
                + receiver.getBalance());

        // Transfer funds
        sender.transferFunds(receiver, 2000.00);

        // Display updated balances
        System.out.println("\nAfter transfer:");

        System.out.println("Sender balance: "
                + sender.getBalance());
        System.out.println("Receiver balance: "
                + receiver.getBalance());
    }
}
