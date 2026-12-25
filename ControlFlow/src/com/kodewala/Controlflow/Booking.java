package com.kodewala.Controlflow;

public class Booking 
{
//\ more than 6 pacenger per pnr is not allowed
	
	public String doBooking(String from, String to , int noOfPax) 
	{
		String pnr = null;
		if(noOfPax >6) // if true the only below code gets executed 
		{
			System.err.println("As per IRCTC policy only 6 paccenger allowed per pnr");
		}else 
		{
			//confirming
			pnr ="34567890";
			System.out.println("confirming " + pnr);
			System.out.println("Status : conferme");
			System.out.println("seat :23 a1");
		}
		
		return pnr;
	}
	}
