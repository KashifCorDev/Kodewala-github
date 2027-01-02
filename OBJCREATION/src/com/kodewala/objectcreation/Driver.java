package com.kodewala.objectcreation;

class User
{
	String userName;
	String id;
	String mobile;
	
	//static will get executed just after class loading 
	static 
	{
		System.out.println("i am a static class");
		//we cannot change it the runtime
	}
	
	public User(String userName, String id, String mobile) {
		super();
		this.userName = userName;
		this.id = id;
		this.mobile = mobile;
	}
	
}

public class Driver {

	public static void main(String[] args) {
		User user = new User("Kasdhif", "Ansari", "6201012502");
		User user1 = new User("Sharukh","Nawab" , "6202421946");
//		System.out.println(user + user1);
	}

}
