package com.kodewala.oops.inheritance3;

class Account{


public void openAccount(String userId) {
		System.out.println("account.openAcc");
	}

}

class SavingAccount extends Account {
	@Override
	public void openAccount(String userId) {
		System.out.println("account.openAcc");
	}
}

class srCitAccount extends SavingAccount {
	@Override
	public void openAccount(String userId) {
		System.out.println("account.openAcc");
	}

}

class PensionAccount extends srCitAccount {
	@Override
	public void openAccount(String userId) {
		System.out.println("account.openAcc");
	}
	
}

public class Driver {

}
