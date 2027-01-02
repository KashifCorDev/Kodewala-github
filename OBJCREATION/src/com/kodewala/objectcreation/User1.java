package com.kodewala.objectcreation;

public class User1 {
	
	String userId;
	String userName;
	String type;
	public static int liveCount=0;
	
	public User1(String userId, String userName, String type) {
		super();
		this.userId = userId;
		this.userName = userName;
		this.type = type;
	}
	
	
	{
		liveCount = liveCount+1;
	}
	
	

}
