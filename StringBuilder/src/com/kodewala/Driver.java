package com.kodewala;

public class Driver {
	
	/*here we get 3 objects only one refers to the local 
	 * str in scp kodewala and another one is in heap 
	 * string buffer we can modify
	 * */

	public static void main(String[] args) {
	StringBuilder sb = new StringBuilder("Kodewala");
	
	sb.append(" Academy");
	
	System.out.println(sb);

	}

}
