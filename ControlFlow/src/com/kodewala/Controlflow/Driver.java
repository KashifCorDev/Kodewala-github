package com.kodewala.Controlflow;

public class Driver {

	public static void main(String[] args) {
Booking b = new Booking();
String pnr = b.doBooking("BLR", "DElHI", 15);
System.out.println("pnr is" + pnr);
	}

}
