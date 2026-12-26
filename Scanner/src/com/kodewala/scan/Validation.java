package com.kodewala.scan;

import java.util.Scanner;

public class Validation 
{
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		while(!scanner.hasNextInt()) {
			System.out.println("Invalid input");
			scanner.next();//clear the invalid input from the scanner
			scanner.close();
		}
		int num=scanner.nextInt();
 System.out.println(num);
	}

}
