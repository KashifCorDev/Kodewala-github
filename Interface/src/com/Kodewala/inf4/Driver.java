package com.Kodewala.inf4;

public class Driver {
	
	public static void main(String [] args) throws CloneNotSupportedException 
	{
		Account acc = new Account("2","3","5");
//		Account acc1 =(Account) acc.clone();//try to clone
//		System.out.println(acc1.accNo);
		if(acc instanceof Cloneable) 
			
		{
			System.out.println("true");
		}
		else 
		{
			System.out.println("false");
		}
	
	}
	
	
	
}
