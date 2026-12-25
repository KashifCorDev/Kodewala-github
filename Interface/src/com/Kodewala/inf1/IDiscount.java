package com.Kodewala.inf1;

   public interface IDiscount 

//abstract means which doesnt exist only thaughts
//idea which doesnt work in real world
 //only abstract part thaughts or idea
   
   
      {
	   
	  public static int MAX_VALUE = 100; // public ,static , final --> cosnstant
	   
	public abstract int calculateDiscount(int amount ,int rate);
	public abstract void calculateDiscountTax(int tax);
	public abstract void busBooking(int amount);
	
       }
