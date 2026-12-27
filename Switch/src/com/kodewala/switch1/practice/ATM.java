package com.kodewala.switch1.practice;
import java.util.Scanner;
public class ATM {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("1 .Check balance");
		//int checkBalance = sc.nextInt();
		System.out.println("2. Deposit balance");
		//int  depositBalance= sc.nextInt();
		System.out.println("3. Withdraw Balance");
		//int withdrawBalance = sc.nextInt();
		
		int choice = sc.nextInt(); // taking input from the user
		
		int initialBalance =10000;
		
		switch(choice) 
		{
		case 1:
			//check 
			System.out.println(initialBalance);
		case 2: 
			//Deposit
			System.out.println("Enter deposit amount :");
			int deposit = sc.nextInt();
			initialBalance=initialBalance+deposit;
			System.out.println("Updated balance " + initialBalance);
			break;
		case 3:
			//withdraw
			System.out.println("Withdraw balance : ");
			int withdraw = sc.nextInt();
			if(withdraw<=initialBalance) 
			{
				 initialBalance =initialBalance-withdraw;
				System.out.println("Remaining Balance :" +initialBalance );
			}else 
				System.out.println("Insufficient fund");
			{
				
			}
			
		case 4:
			System.out.println("Thanks you using the atm");
			break;
			default:
				System.out.println("Invald input");
	}
	}

}
