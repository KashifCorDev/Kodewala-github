package com.kodewala.mrthods.practice.InstanceMethod;

public class BankAccount 

{
	
	public double balance;

	//instance method to deposit money
	// instance method belongs to object we have to create object for calling the instance method
	
		public void deposit(double amount) 
		{
			balance = balance+ amount;
			System.out.println("deposit" + amount + "new balance " + balance );
		}
	
	public static void main(String[] args) 
	{
	// creating a object bank account class
		BankAccount account = new BankAccount();
		account.balance=1000;
		account.deposit(5000);
	}
}
