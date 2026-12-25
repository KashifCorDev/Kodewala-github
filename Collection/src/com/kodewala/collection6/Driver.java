package com.kodewala.collection6;
import java.util.HashSet;
class person

{
	}

public class Driver {
	
	public static void main(String[] args) {
		
		String city1 = "Chennai";
		String city2 = "Chennai";
		int hash1 = city1.hashCode();
		int hash2 = city2.hashCode();
		
		System.out.println(hash1);
		
		person p1 = new person();
		person p2 = new person();
		
		System.out.println(p1.hashCode());
		System.out.println(p2.hashCode());
		

	}

}
