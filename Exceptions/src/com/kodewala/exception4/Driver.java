package com.kodewala.exception4;

public class Driver {

	public static void main(String[] args) {
String name= null;
System.out.println(name.length()); //nullpointerexception

String className = "com.kodewala";
	try {
	Class.forName(className);//loading the class into the memory
	System.out.println("class loaded");
	}catch(ClassNotFoundException e)
	{
		e.printStackTrace();
	}
	}

}
