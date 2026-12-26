package com.kodewala.oops.polymorphism.practice;

public class Driver {
	
	    public static void main(String[] args) {

	        Person person;

	        person = new Student();
	        person.showRole();

	        person = new Boyfriend();
	        person.showRole();

	        person = new Person();
	        person.showRole();
	    }
	}


