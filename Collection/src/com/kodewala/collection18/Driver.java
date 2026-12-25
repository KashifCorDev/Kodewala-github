package com.kodewala.collection18;
//import java.util.*;
import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
public class Driver {

	public static void main(String[] args) {
		
		//1st   it is dynamic in nature
		List<String> list = new ArrayList<String>();
		//2nd 
		//
		List<String> list1 = Arrays.asList("BLR","DL","AHM"); // 3 elements this is fixed capacity
		//in interview there ask what is arrays List
		
		// trying to modify
		// we able to only modify the list 
		//put if we want to add extra elemets then we got an error ava.lang.UnsupportedOperationException
		list1.set(2,"Mysore");
		System.out.println(list1);
		
		  List<String>unmodifiableList= Collections.unmodifiableList(list);// read only
		  unmodifiableList.set(0, "Something");
		}

}
