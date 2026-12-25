package com.kodewala.exception6;

public class PaymentMgmt {
	
	public void doPayment(String account , int amount) 
	{
		//check the balance 
		 try 
		 {
			 checkBalance(account, amount);
		 }catch (InsufficientBalanceException e)
		 {throw new FundTransferException("you do not have enough"
		 		+ "balance OR in case you have opend the new account");}
		 }
private boolean checkBalance(String account, int amount ) 
{
	boolean checkBalanceStatus = false;
	int balance = 100;
	if(amount>balance) {
		throw new InsufficientBalanceException(account + balance);
	}else 
	{
		checkBalanceStatus=true;
	}
	return checkBalanceStatus;
	}
}
