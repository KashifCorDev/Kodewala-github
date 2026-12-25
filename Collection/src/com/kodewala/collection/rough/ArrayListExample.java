package com.kodewala.collection.rough;

import java.util.ArrayList;

public class ArrayListExample 
{
	public static void main(String[] args) {
		ArrayList<String> products = new ArrayList<>();
		//creating arraylist of electronic product
		
		//adding elements
		products.add("Laptop");
		products.add("Smartphone");
		products.add("Headphone");
		
		System.out.println("Electronic Products" + products);
		System.out.println("First product " + products.get(0));
		System.out.println(products.size());
		
	}
}
