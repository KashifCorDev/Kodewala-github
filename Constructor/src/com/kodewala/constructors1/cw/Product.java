package com.kodewala.constructors1.cw;

public class Product {
	
	String productName;
	double price;
	String discription;
	int quantity;
	
	public Product(String _productName,double _price, String _discription, int _quantity) {
		this.productName = _productName;
		this.price=_price;
		this.discription=_discription;
		this.quantity=_quantity;
	}
	
	public void displayProduct() {
		
		System.out.println("Product name is :" + productName);
		System.out.println("Price :"+ 55555555);
		System.out.println("Product Discription : "+ discription);
		System.out.println("Producr quantity :"+ quantity);
	}

}
