package com.kodewala.scan;

import java.util.Scanner;

public class Class {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Please enter product name: ");
		String name = sc.nextLine();//reading the string input
		System.out.println("please enter the product price: ");
		int price = sc.nextInt(); // this will leave new line char
		sc.nextLine();//we have to consume new lines before entering address wala 
		System.out.println("please enter the delivery address : ");
		String address = sc.nextLine();
		
		System.out.println("Name is :" + name);
		System.out.println("Price is  :" + price);
		System.out.println("Please enter delivery adddress : "+ address);
		sc.close();//we have to close the connection after using the scanner class 
	}
	
}

