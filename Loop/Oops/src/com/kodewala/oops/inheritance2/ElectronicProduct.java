package com.kodewala.oops.inheritance2;

public class ElectronicProduct extends Product {
boolean inWaranty;
int warrantyInYear;
public ElectronicProduct(String productName, String description, int quantity, String status, boolean inWaranty,
		int warrantyInYear) {
	super(productName, description, quantity, status);
	this.inWaranty = inWaranty;
	this.warrantyInYear = warrantyInYear;
}
public void viewElectronicProductDetails() {
	System.out.println(productName);
	System.out.println(description);
	System.out.println(quantity);
	System.out.println(status);
	System.out.println(inWaranty);
	System.out.println(warrantyInYear);
}

public static void main(String args[]) {
	
	ElectronicProduct e1 = new ElectronicProduct("IPhone", "this is phone", 2, "active", false, 3);
	e1.viewElectronicProductDetails();
	
}
}
