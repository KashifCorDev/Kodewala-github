package com.kodewala.constructors;

/* constructor it will help us init the state of an object(values for instance varaiable)*/
public class AccountHolder {

	int amount;
	String account;
	String phoneNumber;

	// constructor is same of class name then parnthesis then body{} construtor
	// doesnt have return type

	AccountHolder(int _amount, String _account, String _phoneNumber) {
		this.amount = _amount;
		this.account = _account;
		this.phoneNumber = _phoneNumber;
	}
}
