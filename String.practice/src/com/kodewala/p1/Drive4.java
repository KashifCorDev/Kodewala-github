package com.kodewala.p1;

public class Drive4 {

	public static void main(String[] args) {

		String s1 = "This " + "is from " + "Kodewala Academy Banglore";
		
		System.out.println(s1); // only one object will be created
		
		String s2 = "Kodewala";
		String s3 = "Academy";
		
		String s4 = s2+s3; // this is created in heap only
		System.out.println(s4);
		
		String s5 = "KodewalaAcademy";
		//System.out.println(s5 .equals(s4)); // cuz it is in scp it is checking the only refrences
		System.out.println(s5 == s4.intern());
	}

}
