package com.tcs.emp;

public class Driver {
	
	Address address;
	Employee emp1;
	Employee cloneEmp;
	
	public void doSomething() throws CloneNotSupportedException
	{
		address = new Address("16 mainroad", "27th cross", "Banglore");
		emp1 = new Employee(null, null, address);
		cloneEmp = (Employee) emp1.clone();
	}
	

	public static void main(String[] args) {
		
	
	}

}
