package com.whatsapp.message;

import java.io.IOException;
public class Driver {
	
	public static void main(String [] args) 
	{
		Message message = new Message();
		
		MessageSerialization messageSerialization = new MessageSerialization();
		messageSerialization.serializeMsg(message);
	}

}
