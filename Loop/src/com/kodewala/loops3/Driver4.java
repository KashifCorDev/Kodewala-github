package com.kodewala.loops3;

import java.util.Iterator;

public class Driver4 {

	public static void main(String[] args) {
		int [] numbers= {10,20,30,62,-52,936,88,-523};
		//multiply only positive numbers
		
		for(int index=0; index<numbers.length;index++)
		{
			int currentNumber = numbers[index];
			if(currentNumber <0) 
			{
				continue; // skip the current iteration
			}
			System.out.println(currentNumber*10);
			
		}
	}

}
