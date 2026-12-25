package com.kodewala.Controlflow.cw;

public class Driver {

	public static void main(String[] args) {
		MakeMyTrip trip = new MakeMyTrip();
		double finalPrice = trip.discount(6000);
		System.out.println("dinal price need to pay: " + finalPrice);
	}

}
