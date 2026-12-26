package com.kodewala.oops.polymorphism3;

public class DebitCard extends Payment{
	
	@Override
	public void doPayment() {
		System.out.println("DebitCard Payment");
	}
	

}
