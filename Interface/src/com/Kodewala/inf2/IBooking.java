package com.Kodewala.inf2;

/*
 * in 2010 MMT
 */

public interface IBooking 
{
	
	/*
	 * all the methods of interface  in java 1.7 or 7 is public and abstracted 
	 */
	
	//what to do
	public abstract void book();
	public abstract void cancelBooking();
	public abstract Booking checkStatus();
	SearchResult search();
	
	// optional 
	public default void autoUpgrade() {
		// using default keyword we use this methods only where we want this method is 
		//introduced in java 8 after java 7
		connecttoDB();
		System.out.println("IBookingautoupgrade");
	}
	
	// static is using for only common and utility method like want to print ticket in every platform
	public static void  printTicket(String path,String contents)
	{
		//200 lines of code 
		
		System.out.println("Printing ticket");
	}
	private void connecttoDB() {
		System.out.println("connectDb(_)");
	}
	
}
