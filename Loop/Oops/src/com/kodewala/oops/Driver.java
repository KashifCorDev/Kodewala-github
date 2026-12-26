package com.kodewala.oops;

public class Driver {
	
	public static void main(String args[]) {
	Payment payment = new Payment(50);
	
	payment.doCredit(1000);
//	payment.balance = 200000;
  System.out.println(payment.getBalance());
}
}