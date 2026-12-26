package com.kodewala.oops.polymorphism3;


//here we r achiving the polymorphism
public class PaymentProcessor {
	
	public void processPayment(Payment payment) // can accept anytype of payment(Credit,debit) object
	{
		payment.doPayment();//polymorphism happening here
	}

}
