package com.kodewala.constructors1;

public class Account {
	
	int amount;
	String name;
	
	/*if developer is not providing any constructor in a class then compiler will add
	 * default construtor*/
	
	Account(){
		
	}
	
	Account( int _amount, String _name){
		this.amount=_amount;
		this.name=_name;
	}

}
