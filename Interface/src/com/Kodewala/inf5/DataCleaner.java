package com.Kodewala.inf5;

public class DataCleaner {
	
	public void clean(Object obj) {		// object obj = new user();

		if(obj instanceof Cleanable) {
			System.out.println("Allowed to perform the data clean");
		}
		else {
			System.err.println("Not allowed");
		}
	}

}
