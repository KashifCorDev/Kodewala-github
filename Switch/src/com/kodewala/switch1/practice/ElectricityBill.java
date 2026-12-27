package com.kodewala.switch1.practice;
import java.util.Scanner;


/*
 * 
 * Create a Java program that calculates an electricity bill based on the customer type.

Your program should accept:
- Customer type (Domestic, Commercial, Industrial)
- Units consumed.
Use switch to calculate the per-unit rate.
Customer type	Rate per unit
Domestic	₹5
Commercial	₹8
Industrial	₹10
Formula:

Total Bill = Units × Rate
 */

public class ElectricityBill
{
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	
	System.out.println("Enter customer type : +");
	String customerType = sc.nextLine();
	
	System.out.println("Enter electricity bill :");
	int units = sc.nextInt();
	
	int rate = 0;
	
	switch(customerType) 
	{
	case "Domestic":
		rate = 5;
		break;
	case "Commercial":
	rate = 8;
	
	case "Industrial":
		rate =10;
		break;
		default:
			System.out.println("Invalid customer type");
			sc.close();
	return;
	}
	int bill = units *rate;
	System.out.println("Customer type" + customerType);
	System.out.println("Units" + units);
	System.out.println("Bill " + bill);
	
	
}	
}