package com.kodewala.oops.inheritance4.Overloading;

public class Login {
	
	public void doLogin(String mobile, int otp) {
		
		System.out.println("login double");
		
	}
public void doLogin(String email, String pass) {
	System.out.println("With Email And Pass Client able to login");
		
	}

public void doLogin(int otp) {
	System.out.println("With otp should login");
}




}
