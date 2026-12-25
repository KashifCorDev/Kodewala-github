package com.Kodewala.inf3;

//functional interface for achiving lembda expression 
public class Driver { 
	
		public static void main(String args[]) 
		{
			IAccount acc = (a,b,c) ->
			{
				System.out.println("Open acc " + a);
			};
			
			acc.openAccount("Kodewala" , "Banglore ",455 );
		}

}