package com.kodewala.oops.rev.encapsulation;

//for interview purpose we had to say this class is not well encapsulated
//this variable can be modified by other class
//so for encapsulation we have to make the class part private
public class Account 
{
	private int balance;
	// this method will modify the balance
	public void credit() 
	{
		checkBalance();
		validatePin("kashif");
		// check the balance of sender
		// check the pin of sender
		// credit the amount --> 0 --> 100;
		System.out.println("Account.crdit.... doing fund transfer ... ");
	}
	
	//here is our core funcanility
	private int checkBalance() {
		System.out.println("Account.checkbalance");
		return 20000;
	}
	private boolean validatePin(String userId) {
		System.out.println("Account.validatePin");
		return true;
	}
	
}
