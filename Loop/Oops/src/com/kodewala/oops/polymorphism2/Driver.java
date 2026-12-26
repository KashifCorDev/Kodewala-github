package com.kodewala.oops.polymorphism2;


class Employee{
  public void markIn() {
	  System.out.println("Employee");
  }	
}
class HRManager extends Employee{
	public void markIn() {
		System.out.println("HR");
	}
	
}
public class Driver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
   Employee e2 = new HRManager();// parent class can referr child class
   e2.markIn();// same method can behave diffrently on actual object
   //first in the time of compilation ot will check the methods exists in class
   //employee
   // by the time of ececution (while running ), it will call the method on actual object
   // 
	}

}
