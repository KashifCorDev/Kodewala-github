package com.kodewala.scan;

import java.util.Scanner;

public class Driver1 {
	

	public static void main(String[] args) {
		int price=0;
Scanner sc = new Scanner(System.in);
//before reading the integer you are goingt o mkae sure that user supply an int

if(sc.hasNextInt()) 
{
	price = sc.nextInt();
	}else {
		System.out.println("please enter the price in right format");
	}
System.out.println("price : " + price);
sc.close();

	}

}
