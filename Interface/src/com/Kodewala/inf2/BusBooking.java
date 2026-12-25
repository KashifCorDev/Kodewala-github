package com.Kodewala.inf2;
/*
 * 
 * this class is implementing IBooking Interface and must implements all the abstract method of IBooking class
 * 
 */
public class BusBooking implements IBooking {

	@Override
	public void book() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void cancelBooking() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public Booking checkStatus() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public SearchResult search() {
		// TODO Auto-generated method stub
		return null;
	}

	
	public void autoUpgrade() 
	{
		System.out.println("BusBooking");
	}
	
	void printBusTicket(String path , String contents) 
	{
		IBooking.printTicket("","");
	}
	

}
