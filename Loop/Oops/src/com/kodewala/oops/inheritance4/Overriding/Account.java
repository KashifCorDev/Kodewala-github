package com.kodewala.oops.inheritance4.Overriding;

public class Account {
	
	public String openAccount(String name , int initBal) {
		System.out.println("account.openAccount()..");
		return "some string";
	}

}
// Method name should be same
// type , order , and number of args should be same
// return type should be same except covariant
//access modifier --> should be same or widen (public --> public -->
//protectd --protected of public)



class SavingAccount extends Account{
	@Override // im telling compiler that im overriding the method or funsnality
	public String openAccount(String _name, int _initBal) {
		return"Something";
	}
}

