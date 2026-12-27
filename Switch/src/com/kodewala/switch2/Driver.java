package com.kodewala.switch2;

public class Driver {

	public static void main(String[] args) {
		
		Driver driver = new Driver();
		int day =Integer.parseInt(args[0]); // command line taking input and parsing int
		driver.identifyDay(day);
		

	}
	
	public void identifyDay(int number) 
	{
		switch(number) 
		{
		case 1: 
			System.out.println("Mon");
			break;
		case 2:
			System.out.println("Tue");
			break;

		case 3:
			System.out.println("Wed");
			break;

		case 4:
			System.out.println("Thrus");
			break;

		case 5:
			System.out.println("Frid");
			break;

		case 6:
			System.out.println("Sat");
			break;

			default:
				System.out.println("Uknown day");
				break;
		}
		
	}
	

}
