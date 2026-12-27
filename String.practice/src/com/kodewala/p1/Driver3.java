package com.kodewala.p1;

public class Driver3 {

	public static void main(String[] args) {
		String s1 = "kodewala";
		String s2 = "academy";
		String s3 = new String("academy"); // heap + scp 
		System.out.println(s3.equals(s2));
		
		System.out.println(s2==s3);
	}

}
