package com.kodewala.loops3;

public class Driver3 {

	public static void main(String[] args) 
	{
		//1000 cities
		String cities[]= {
			    "Delhi",
			    "Mumbai",
			    "Bangalore",
			    "Kolkata",
			    "Chennai",
			    "Hyderabad",
			    "Pune",
			    "Bangalore",
			    "Ahmedabad",
			    "Lucknow",
			    "Patna",
			    "Ranchi",
			    "Dhanbad",
			    "Bangalore",
			    "Indore",
			    "Surat",
			    "Bangalore",
			    "Kanpur",
			    "Varanasi",
			    "Bhubaneswar"
			};
		
		//find if banglore is part of the list or not
		
		for (int index =0; index<cities.length; index++) 
		{
			String currentCity = cities[index];
			if(currentCity.equals("Bangalore")) 
			{
				System.out.println("Banglore is part of cities ");
				break; //break the loop
			}
		}
		
	}

}
