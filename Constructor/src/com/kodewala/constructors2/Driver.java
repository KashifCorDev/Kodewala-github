package com.kodewala.constructors2;

class Invoice extends Object
{
	int amount;
	String itemName;
	String billingAddress;
	String customerId;
	String customerName;
	public Invoice(int _amount, String itemName, String billingAddress, String customerId, String customerName) {
		
		this.amount = _amount;
		this.itemName = itemName;
		this.billingAddress = billingAddress;
		this.customerId = customerId;
		this.customerName = customerName;
	}
	
}







public class Driver {

	public static void main(String[] args) {
		
		Invoice inv =new Invoice(1800, "iph","jmb","123","kashif");
		System.out.println(inv.amount);

	}

}
