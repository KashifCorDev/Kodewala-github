package com.Kodewala.inf5;

public class Driver {
	public static void main(String [] args) {

		User user = new User("Kashif","A56");
		DataCleaner cleanr = new DataCleaner();
		cleanr.clean(user);
		
	}
}
