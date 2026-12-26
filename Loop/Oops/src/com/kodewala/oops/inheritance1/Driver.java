package com.kodewala.oops.inheritance1;

class Employee {

	String name = "kashif";
	String address = " wasepur";

	private String empCode = "IC123";

	public void markId(String empId) {
		System.out.println("Marking IN" + empId);
	}
	

}

class Manager extends Employee {

	public void doSomething() {

		System.out.println("Name :" + name);
		System.out.println("Address :" +address);
		markId(address);
		
		
	}
	public static void main(String[] args) {
		Manager m = new Manager();
		m.doSomething();
	}
}

