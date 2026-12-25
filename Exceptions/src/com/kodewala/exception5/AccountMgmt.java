package com.kodewala.exception5;

public class AccountMgmt {
	
	void openAccount(String name , String address) 
	{
		System.out.println("accountmgmt.openaccount... START");
		activateAccount("2315300");
		System.out.println("AccountMgmt.openacc..END");
	}
	
	private void activateAccount(String accNo) 
	{
	System.out.println("AcccMgmt.activateAcc()...Start");
	
	try {
		checkAccountStatus(null);
		
	}catch(Exception e) 
	{
		e.printStackTrace();
	}
	System.out.println("Accountmgmt.activateAccount()....END");
	}
	private boolean checkAccountStatus(String accNo) 
	{
		try {
		accNo.startsWith("SBI");
		}catch (Exception e) 
		{
			throw new NullPointerException("Something is null");
		}
		return false;
	}

}
