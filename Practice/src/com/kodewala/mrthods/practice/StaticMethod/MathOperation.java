package com.kodewala.mrthods.practice.StaticMethod;

public class MathOperation {
	
	public static int multiplyNumber(int num1,int num2) 
	{
		return num1*num2;
	}

	public static void main(String[] args) {
		
		int result=MathOperation.multiplyNumber(10, 10);
		
		System.out.println(result);

	}

}
// static method belongs to the class itself u dont need to create the 
// object for calling this class