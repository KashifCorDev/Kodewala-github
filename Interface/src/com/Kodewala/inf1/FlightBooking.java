package com.Kodewala.inf1;

public class FlightBooking implements IDiscount {

    @Override
    public int calculateDiscount(int amount, int rate) {

        int finalFare = amount - (amount * rate) / 100;

        return finalFare;
    }

    @Override
    public void calculateDiscountTax(int tax) {

        System.out.println("FlightBooking.calculate");

    }
    @Override
    public void busBooking(int amount) 
    {
    	System.out.println("BusBooking"+55);
    }
}