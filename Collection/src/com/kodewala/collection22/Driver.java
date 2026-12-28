package com.kodewala.collection22;
import java.util.List;
import java.util.stream.Stream;
import java.util.ArrayList;
import java.util.stream.Collectors;
public class Driver {
	
	//Task : find the city name which starts with 'm'

	public static void main(String[] args) {
		//storage 
		// process and store the data purpose of the collection
		List<String> list = new ArrayList<String>();
		
		list.add("blengaluru");
		list.add("chennai");
		list.add("mumbai");
		list.add("ahemdabad");
		list.add("dhanbad");
		list.add("jharkhand");
		list.add("hydrabad");
		
		
		//processing 
		
		for(String city : list) 
		{
			if(city.startsWith("m")) 
			{
				System.out.println(city);
			}
		}
		//java 8 onwards -- streamapi
		
		Stream<String> stream = list.stream();// converting collection to stream
		
		//transform all elementd to uppercase
//		Stream<String> filteredStream =
//                stream.filter(city -> city.startsWith("m"));
		
		Stream<String> transformedStream = stream.map(city->city.toUpperCase());
		
		//transformedStream.forEach(city->System.out.println(city));
		List<String> result = transformedStream.collect(Collectors.toList());
		
		System.out.println(result);
//		Stream<String> transformedStream = stream.filter(c -> c.startsWith("d"));
		
		
	}

}
