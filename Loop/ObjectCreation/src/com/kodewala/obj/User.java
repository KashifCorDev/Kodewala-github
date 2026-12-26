package com.kodewala.obj;

public class User {

	String userName;
	String userId;
	String mobileNumber;
	
	//static block will get executed just  after the class loading
	
	static {
		
		System.out.println("i am a static block");
	}
	
	
	public User(String userName, String userId, String mobileNumber) {
		super(); // by default when we creating constructor then then first keyword is always super() or this() super without argument
		
		System.out.println("User.user()..Constructor()");
		this.userName = userName;
		this.userId = userId;
		this.mobileNumber = mobileNumber;
	}
	
	
	
		
		

	

}
