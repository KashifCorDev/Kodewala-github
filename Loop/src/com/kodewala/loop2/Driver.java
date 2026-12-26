package com.kodewala.loop2;
public class Driver {

	public static void main(String[] args) {
		Customer user1 = new Customer("kashif",2000,"185284515");
		Customer user2 = new Customer("neelesh" ,1000 , "6352654125");
		Customer user3 = new Customer("sharukh",5000,"52644252");
		
		Customer user[] = new Customer[3];
		 user[0]=user1;
		 user[1]=user2;
		 user[2]=user3;
		 
		 for(int i=0; i<user.length; i++) 
		 {
			 if(user[i].balance<2000) 
			 {
				 System.out.println(user[i].name + " " + user[i].balance);
			 }
		 }
	}

}
