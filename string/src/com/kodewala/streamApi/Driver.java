package com.kodewala.streamApi;

import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.stream.Collectors;
public class Driver 
{	
	
	public static void main(String[] args) 
	{
		List<String> cities = Arrays.asList("Banglore","Mumbai","Hydrabad", "Ahemdabad","Mysore","Chennai");
		
		//task find the city name whose length is more than
//any operation which is return stream it is intermediate operations
		List<String>output=cities.stream().filter(w->w.length()>7).collect(Collectors.toList());
		System.out.println(output);
	}

}
