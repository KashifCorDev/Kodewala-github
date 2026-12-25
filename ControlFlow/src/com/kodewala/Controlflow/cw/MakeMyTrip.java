package com.kodewala.Controlflow.cw;

public class MakeMyTrip 

{
	
	public double discount (int total) 
	
	{
		double finalPrice = total;
		
		if(total>0 && total < 5000) 
		{
			System.out.println("no dis");
		} else if(total>= 5000 && total <=10000) 
		{
			System.out.println("discount"+ (total * .10));
			finalPrice = total-(total*.10);
			
			}else if(total>10000) {
				double discount = total*.15;
				if(discount> 1250) 
				{
					finalPrice = total-1250;
				}else {
					finalPrice = total-discount;
				}
		}
		return finalPrice;
	}
}
