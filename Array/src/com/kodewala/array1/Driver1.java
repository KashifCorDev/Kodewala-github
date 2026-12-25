package com.kodewala.array1;

public class Driver1 {

	public static void main(String[] args) {
			// create an arraywhich will store city name = "banglore" , "chennai"
		
		String cities[] = new String[4];
		cities[0] = "banglore";
		cities[1] = "kolkata";
		cities[2] = "jharia";
		cities[3] = "asansol";
		
//		System.out.println(cities[0]);
		for(int i=0; i<cities.length; i++) 
		{
			if(cities[i].startsWith("j")) 
			{
				System.out.println(cities[i]);
			}
		}
	}

}
