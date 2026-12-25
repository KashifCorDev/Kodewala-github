package com.kodewala.exception;

public class Driver1 {

	public static void main(String[] args) {
		System.out.println("Driver1.main() Start");
		Driver1 driver1 = new Driver1();
		driver1.doSomething();
		System.out.println("Driver1.main() END");
	}
	
	public void doSomething() 
	{
		System.out.println("Driver1,doSomething() Start");
		String name = null;
		int amount = 100;
		System.out.println(amount);
		
		try {
		System.out.println(name.length());
		}catch(NullPointerException e)
		{
			System.out.println("name is null");
			e.printStackTrace();
		}
		}

}
