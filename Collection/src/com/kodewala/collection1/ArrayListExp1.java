package com.kodewala.collection1;

import java.util.ArrayList;

public class ArrayListExp1 {

	public static void main(String[] args) {

		//create a container which will holds something(objects)
		
		ArrayList<String> learners = new ArrayList<String>();
		
		//Storing the data
		learners.add("kashif");
		learners.add(null);
		learners.add("Tato");
		learners.add("neelu");
		learners.add("aman");
		learners.add("kashif");
		//read the data container / arrayList
		System.out.println(learners);
	}
	

}
