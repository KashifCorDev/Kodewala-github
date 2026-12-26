package com.kodewala.oops.abstraction.cw;

public class order {
	public boolean placeOrder(String name, int qty) {
		connectWithDB(name);
		validateItemName(name);
		quantity(qty);
		return true;
	}

	//herer we achive abstraction by not showing our core logic to the other classes by using private keyword
	private void connectWithDB(String name) {
		
		System.out.println("Connection Stablished");
	}
	
	//core logic 
	private boolean validateItemName(String name) {
		System.out.println("AccountValidateName");
		return true;
	}

	
	//core logic
	private boolean quantity(int qty) {
		
		System.out.println("quantity is ok");
	return true;
		
	}

}
