package com.kodewala.collection3;

import java.util.ArrayList;
public class ArrayListExp1 {

	public static void main(String[] args) {
		//defalut capacity : 10
		
		ArrayList <String>list = new ArrayList(140);// this will be grow dynamically
		list.add("kashif");
		list.add("Banglore");
		list.add("JitpurAcademy");
		list.add("BTM");
		list.add("Kodewala");
		list.add("Dec");
		list.add("Jamadoba");
		list.add("Jharkhand");
		list.add("Dhanbad");
		list.add("Maapharma");
		list.add(null);
		
			System.out.println(list.get(3)); // getting third element
	}

}
