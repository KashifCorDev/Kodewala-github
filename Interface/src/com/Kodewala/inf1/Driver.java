package com.Kodewala.inf1;

public class Driver {

	public static void main(String[] args) 
		
	/*
	 * 
	 * interface doesnt have constructor
	 * 
	 * we r talking during elmbda expression 
	 * interface can reffer the obj of child class
	 */
	{
			IDiscount discount = new FlightBooking();
			int result = discount.calculateDiscount(200,20);
			System.out.println(result);
	
	}

}
