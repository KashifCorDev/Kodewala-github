package com.kodewala.collection14;

public class Product implements Comparable<Product>

{
	
	String productName;
	String productType;
	
	public Product (String productName, String productType) 
	{
		super();
		this.productName= productName;
		this.productType= productType;
	}

	@Override
	public int compareTo(Product p) {

	    System.out.println("Comparing: " + this.productName
	                       + " with " + p.productName);

	    int result = this.productName.compareTo(p.productName);

	    System.out.println("Comparison result: " + result);

	    if (result == 0) {
	        return this.productType.compareTo(p.productType);
	    }

	    return result;
	}
}
