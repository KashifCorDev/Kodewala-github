package com.kodewala.mrthods.practice;

public class Calculator{
// create a program to define adding to methods by instance method
	
	 public int addTwoNumber(int num1 , int num2) 
	  {
		 int sum=num1+num2;
		return sum ;
		  
	  }
				
	
	
	public static void main(String[] args) {
		Calculator c = new Calculator();
	System.out.println(c.addTwoNumber(5, 10));
	}

}

// by using instance method that belongs to object
