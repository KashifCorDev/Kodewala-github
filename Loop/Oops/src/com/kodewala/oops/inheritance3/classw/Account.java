package com.kodewala.oops.inheritance3.classw;


class Person {
	String name;
	int roll;
	
	public void displayPerson() {
		System.out.println("Name is :" + name);
		System.out.println("Roll : " + roll);
	}
    
}

class Student extends Person {
	int age;
	public void displayStudent() {
		System.out.println("Age : " + age);
		System.out.println(name="kashif");
	}
   
}

public class Account {
	
	public static void main(String[] args) {
        Student s = new Student();

//        s.displayPerson();
        s.displayStudent();
    }
}
