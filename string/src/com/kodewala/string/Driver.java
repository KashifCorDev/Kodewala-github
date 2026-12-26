package com.kodewala.string;

public class Driver {

	public static void main(String[] args) {
		
		//creating a string object
		// string is a immutable object
		// equal method doesnot check the content
		//
		String s1 = "Kodewala"; //create obj in scp--> s1 address --> s1 abc123
		String s2 = "Kodewala"; //obj with content kodewala already created
								// and s2 will refer the existing address
								//and s2 is also pointing the address abc123
		
		System.out.println(s1==s2); // == compare to string object address (abc123==abc123)  
		

	}

}
