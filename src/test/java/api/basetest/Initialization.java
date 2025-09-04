package api.basetest;


import org.testng.annotations.*;

import api.payloads.UserPayload;
import api.utilities.RandomUserData;

public class Initialization 
{
	public static UserPayload payload;
	
	
	@BeforeSuite
	public static void userDataSetUp()
	{
		payload=new UserPayload();
		
		// Creating payload data randomly by using Faker Class.Everytime it will create a new data.
		
		payload.setId(RandomUserData.generateRandomUserId());
		payload.setUsername(RandomUserData.generateRandomUsername());
		payload.setFirstName(RandomUserData.generateRandomUserFirstName());
		payload.setLastName(RandomUserData.generateRandomUserLastName());
		payload.setEmail(RandomUserData.generateRandomUserEmailId());
		payload.setPassword(RandomUserData.generateRandomUserPassword());
		payload.setPhone(RandomUserData.generateRandomUserPhoneNumber());
		
		System.out.println("Generated Payload: " + payload.getUsername() + " | " + payload.getEmail() + " | ID=" + payload.getId());
		
		
	}

}

/* String username;
	String firstName;
	String lastName;
	String email;
	String password;
	String phone;
	int userStatus=0;
	*/