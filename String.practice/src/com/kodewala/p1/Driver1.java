package com.kodewala.p1;

public class Driver1 {

	public static void main(String[] args) {

		String s1 = "Kodewala"; //scp --> 123we
		String s2 = new String ("Kodewala"); //one objedt in scp one in heap
		
		System.out.println(s1.equals(s2)) ;
		
		String s3 = new String("Kashif");
		String s4 = new String ("Kashif");
		System.out.println(s3.equals(s4));
		System.out.println(s3==s4);
	}

}
