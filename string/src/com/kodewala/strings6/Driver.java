package com.kodewala.strings6;

class AccountManagemnet{ // This class class cannot become parent
	
  final int UPI_LIMIT = 100000;
  
  public final void doSomething1() 
  
  {
	  UPI_LIMIT = 20000; // able to change the values
  }
  
  public void doSomething2() {
	  
	 int LIMIT_EXCEEDS = 100000;
  }
  
}
  class Account extends AccountManagemnet{
	  
	  @Override
  public void doSomething2()
  {
	  
	  
  }

}
