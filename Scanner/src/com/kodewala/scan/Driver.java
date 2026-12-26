package com.kodewala.scan;

import java.util.Scanner;

public class Driver {

	public static void main(String[] args) {
		System.out.println("please enter the name :" );// reading string input
		Scanner sc = new Scanner(System.in); // Creates connection with console
		String name = sc.nextLine();//reading string input
		
		System.out.println("pls enter the product price: " );
		int price = sc.nextInt();// reading int
		sc.nextLine(); // for consuming extra character its inly happens with int only
	
		
		System.out.println("please enter the address..");
		String address = sc.nextLine();
		
		System.out.println("name is " + name);
		System.out.println("price is " + price);		
		System.out.println("address is " + address);		

		sc.close(); // close the connection.
		/**
		 * if i m not close the connection this object is still using then 
		 * garbage collection not performing 
		 * for removing object after use then we have to make the object null after it will be used
		 */
		
		
		
	}

}
