package com.kodewala.collection14;

import java.util.Set;
import java.util.TreeSet;

public class Driver
{
 public static void main(String[] args) {
	
	 
	 Product p1 = new Product("Iphone", "Apple");
	 Product p2 = new Product("Iphone", "Apple");
	 Product p3 = new Product("Iphone", "Apple");
	 Product p4 = new Product("LG01", "Apple");
	 Product p5 = new Product("HP", "Apple");
	 Product p6 = new Product("Dell", "Apple");
	 
	 Set<Product> products = new TreeSet<>();
	 

	 products.add(p1);
	 products.add(p2);
	 products.add(p3);
	 products.add(p4);
	 products.add(p5);
	 products.add(p6);
	 System.out.println(products);
	
}
}
