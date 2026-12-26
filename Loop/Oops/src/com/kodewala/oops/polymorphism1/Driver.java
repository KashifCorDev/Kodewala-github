package com.kodewala.oops.polymorphism1;

class User
{
	}
class AdminUser extends User // Admin user is typpe of user
{
	
}
class FinanceDriver extends AdminUser{
	
}


public class Driver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		User user = new User();
		
		AdminUser aminUser = new AdminUser();
		//Parent class can refer child class object
		
		User a2 = new AdminUser();//parent class referring the child class obj that is UpCasting
		AdminUser a3 = new FinanceDriver();
		
		AdminUser U2 = (AdminUser) new User(); //-->explicity tells compiler to im downcasting my parent to child

	}

}
