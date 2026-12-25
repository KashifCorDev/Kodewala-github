package com.kodewala.constructors1;

public class Driver {

	public static void main(String[] args) {
		//type refName = new class();
		
		Account acc = new Account();
		System.out.println(acc.amount + " " +acc.name);
		
		Account acc1 = new Account(500,"Kashif");
		System.out.println("Balance is :"+acc1.amount + "\n My name is :" + acc1.name);
	}

}
