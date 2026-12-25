package com.kodewala.collection1;

public class Driver {

	public static void main(String[] args) {
		
		//1. store the price --> container(box) which holds integer value
		int price []= {200,300,400,1000,2000,3000};
		
		//2. process --> find the price value above 1000
		
		for(int index=0; index<price.length; index++ ) 
		{
			int currentPrice =price[index];
			
			if(currentPrice>=1000) 
			{
				System.out.println(currentPrice);
			}
		}
		
	}

}
