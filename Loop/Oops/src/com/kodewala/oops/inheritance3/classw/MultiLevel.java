package com.kodewala.oops.inheritance3.classw;

class Persons{
	String name = "kashif";
	int age = 26;
	public void displayPerson() {
		System.out.println("Name is :" + name);
		System.out.println("age is : " + age);
	}
	
}
class Students extends Persons{
	int roll = 5;
	public void displayStudent() {
		System.out.println();
	}
	
	
}

class CollegeStudent extends Students{
	String institute="kodewala";
	public void displayCollege() {
		System.out.println("Institue is : " + institute);
	}
	
	
}

public class MultiLevel {
	
	 public static void main(String[] args) {
	        CollegeStudent cs = new CollegeStudent();

//	        cs.displayPerson();
//	        cs.displayStudent();
	        cs.displayCollege();
	    }

}
