package com.kodewala.strings5;

public class Driver {

	public static void main(String[] args) {
		
		String s1 = "this" + "is form" + "Kodewala academy Banglore";
		
		System.out.println(s1);
		
		String s2 = "Kodwala"; // scp
		String s3 = "academy"; // scp
		String s4 = s2+s3; // heap  
		String s5 = "Kodwalaacademy";//scp
		System.out.println(s4);
		
		System.out.println(s5 == s4); // false
		System.out.println(s5==s4.intern());// intern try to create copy content in scp from heap and if content is already there then it points out the content address instead of creating new 
		

	}

}


