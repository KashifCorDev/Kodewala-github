package com.kodewala.p;

 class AccountMgmt //this class cannot become parent
{
	 
	final int UPI_LIMIT =100000; 
	public final void dosSomething() 
	{ 
UPI_LIMIT = 2000;	}
}

class Account extends AccountMgmt
{
	public void doSomething() {
	}
}
public class Driver {

	public static void main(String[] args) {

	}

}
