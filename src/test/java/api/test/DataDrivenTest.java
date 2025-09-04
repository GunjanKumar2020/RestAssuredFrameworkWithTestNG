package api.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import api.crudoperations.CreateUser;
import api.crudoperations.DeleteUser;
import api.payloads.UserPayload;
import api.utilities.DataProviders;
import io.restassured.response.Response;


public class DataDrivenTest 
{
	public UserPayload payload;
	
	@Test(priority=1, dataProvider="APIUserTestData",dataProviderClass=DataProviders.class)
  public void validateCreateUserByDDT(String userID,String userName,String firstName,String lastName,String emailID,String password,String phoneNumber)
  {
		// Creating paylaod using Excel Data by the help of Data Provider
		
		payload=new UserPayload();
		payload.setId(Integer.parseInt(userID));
		payload.setUsername(userName);
		payload.setFirstName(firstName);
		payload.setLastName(lastName);
		payload.setEmail(emailID);
		payload.setPassword(password);
		payload.setPhone(phoneNumber);
		
		System.out.println("********** Created User Details with DDT are************");
		 Response response = CreateUser.createUser(payload);
		 Assert.assertEquals(response.getStatusCode(), 200, "Expected status code doesn't match!");
  }
	
	// deleting the user by passing username in excel data
	
	@Test(priority=2,dataProvider="UserNames",dataProviderClass=DataProviders.class)
	public void validateDeleteUserByDDT(String userName)
	{
		 System.out.println("***********Deleted User Details are*************");
		 Response response= DeleteUser.deleteUser(payload.getUsername());
		 response.then().log().all();
		 Assert.assertEquals(response.getStatusCode(), 404);
	}
}
