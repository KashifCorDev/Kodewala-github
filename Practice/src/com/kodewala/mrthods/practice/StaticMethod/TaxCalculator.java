package com.kodewala.mrthods.practice.StaticMethod;

public class TaxCalculator 
{
	//static method to calculate the tax
	
	static double calculateTax(double price) 
	{
		return price*.18; // for 18 percent tax
	}
	
	public static void main(String[] args) {
		// call static method without creatig method
		double result=TaxCalculator.calculateTax(100000);
		System.out.println(result);
	}
}
