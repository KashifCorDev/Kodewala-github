package com.kodewala.scan;

import java.util.Scanner;

public class Driver {

	public static void main(String[] args) {
Scanner sc = new Scanner(System.in);

System.out.println("Enter account number :");
String name = sc.nextLine();
//reading the string input
String account = sc.nextLine();
System.out.println("account : " + account);
System.out.println("Name is :" +name);
sc.close();
	}

}
