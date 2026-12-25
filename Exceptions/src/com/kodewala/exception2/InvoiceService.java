package com.kodewala.exception2;

public class InvoiceService {
	
	public void genrateInvoice() 
	
	{
		try {
		connectDatabase();//creating connection
		String name= null;
		name.lastIndexOf("a");
		System.out.println("Generating an invoice..");
		//closing 
		closeDbConnection();
		}catch (Exception e) 
		{
			System.out.println("Some exception");
			e.printStackTrace();
		}
		finally 
		{
			System.out.println("im mandat");
		}
	}
	

	private void closeDbConnection() {
System.out.println("cloase db");		
	}


	private void connectDatabase() {
		System.out.println("connection establish");
		
	}

}

