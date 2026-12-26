package com.kodewala.strings2;

public class Driver {

	public static void main(String[] args) {
		String s1 = "Kodewala"; // scp --> 123qwe
		
		String s2 = new String("Academy");// one boj in scp(original)+ one in heap---->426xr
		
		System.out.println(s1==s2);//123qwe ==423x --->FALSE
		
		String s3 = new String("Kodewala");
		String s4 = new String("Kodewala");
		
		System.out.println(s4==s3);// new keyword create a obj store in heap area and whenever we create a obj using new keyword for creating obj it creates new obj with diffrent address
		System.out.println(s4.equals(s3));/*equals methods use compare two strings and returns it compares the value*/

	}

}
