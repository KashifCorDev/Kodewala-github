package com.kodewala.collection5.rough;

import java.util.LinkedList;

public class Driver {

	public static void main(String[] args) {
		
		LinkedList<String> list = new LinkedList<String>();
		list.add("Delhi");
		list.add("blr");
		list.add("Ch");
		list.add("dhn");
		list.add(6,"kolkata");		//diffrence between arraylist linkedlist 
		//is timecomplexity contineous memory location
		// locationbased
		//using contiguos memory arraylist is better
		//for random access of memory linkedlist is better
	}

}
