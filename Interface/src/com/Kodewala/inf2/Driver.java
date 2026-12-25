package com.Kodewala.inf2;

public class Driver {
	
	public static void main(String [] args) 
	
	{
		
		IBooking booking = new BusBooking();
		booking.autoUpgrade();
		
	}

}
