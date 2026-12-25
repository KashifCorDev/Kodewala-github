package com.kodewala.collection4;

import java.util.ArrayList;

public class Driver {

	public static void main(String[] args) {
		ArrayList<String> cities = new ArrayList<String>();
		cities.add("Banglore");
		cities.add("Mysore");
		cities.add("Hydrabad");
		cities.add("ch");
		
		cities.remove(0);
		cities.add(0, "dhn");
		cities.get(0);
		System.out.println(cities);
	}

}
