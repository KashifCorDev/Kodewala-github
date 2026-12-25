package com.kodewala.loops3;

import java.util.Scanner;

public class Driver {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		// design the game while user will guess the number
		int luckyNumber = 13;
		int userEntered =0;
		
		while(luckyNumber != userEntered) 
		{
			System.out.println("please enter the number");
			userEntered=sc.nextInt();
			if(userEntered == luckyNumber) 
			{
				System.out.println("You won !!!");
			}else 
			{
				System.err.println("please try again");
			}
		}
		
		 
	}

}
