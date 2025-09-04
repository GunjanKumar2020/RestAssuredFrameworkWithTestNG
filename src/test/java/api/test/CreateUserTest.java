package api.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import api.basetest.Initialization;
import api.crudoperations.CreateUser;


import io.restassured.response.Response;

public class CreateUserTest extends Initialization
{
	
	
	@Test(priority=1)
	public void validateCreateUserAPI()
	{
		System.out.println("********** Created User Details are************");
		 Response response = CreateUser.createUser(payload);
		 
		 Assert.assertEquals(response.getStatusCode(), 200, "Expected status code doesn't match!");
		
	}
	
}
