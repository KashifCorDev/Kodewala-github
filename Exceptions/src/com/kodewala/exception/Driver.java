package com.kodewala.exception;

public class Driver {

	public static void main(String[] args) {
		System.out.println("Driver .main().. START");
		
//		String name = null; // this may be null ?
//		
//		System.out.println(name.length()); // program is terminating here egnoring other lines 
//		
		String name = args[0];
		int marks = Integer.parseInt(args[1]);
		
		System.out.println(name);
		System.out.println(marks);
		
		int amount = 100;
		int part = 0;
		int total = amount/part;
		System.out.println(total);
		System.out.println("Driver.main().. END");
		

	}

}
