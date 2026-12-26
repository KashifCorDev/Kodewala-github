package com.kodewala.oops.polymorphism3;

public class Client {
	
	public static void main(String args []) 
	{
		
		
		
		PaymentProcessor  paymentProcessor = new PaymentProcessor ();
		CreditCardPayment creditcard = new CreditCardPayment();
		paymentProcessor.processPayment(creditcard);
		
		//i want net banking
		NetBanking netBanking = new NetBanking();
		paymentProcessor.processPayment(netBanking);
		
		//i wane 
	}

}
