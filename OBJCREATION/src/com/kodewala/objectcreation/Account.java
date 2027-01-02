package com.kodewala.objectcreation;

class AccountMgmt
{
	
	public AccountMgmt() 
	{
		System.out.println("AccountMgmt.AccountMgmt()");
	}
	}

public class Account extends AccountMgmt{

String accountNumber;
//Instance Init Block --> this will get executed whenever object is created

{
	System.out.println("Account IIB");
	}

	public Account(String accountNumber) 
	{
		//call to init block --> iib --> second line
		System.out.println("Account (String accountNumber)");
		this.accountNumber = accountNumber;
	}

}


