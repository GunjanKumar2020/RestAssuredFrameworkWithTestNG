package api.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import api.basetest.Initialization;
import api.crudoperations.DeleteUser;
import api.crudoperations.GetUser;
import io.restassured.response.Response;

public class DeleteUserTest extends Initialization
{
  @Test(priority=4)
  public void validateDeleteUserAPI()
  {
	  System.out.println("***********Deleted User Details are*************");
	 Response response= DeleteUser.deleteUser(payload.getUsername());
	 response.then().log().all();
	 Assert.assertEquals(response.getStatusCode(), 200);
	
	 
  }
  
  @Test(priority=5)
  public void validatedDeletedUserDetails()
  {
	  System.out.println("***********Getting Deleted User Details are*************");
	  Response response=GetUser.getUser(payload.getUsername());
	  response.then().log().all();
	  Assert.assertEquals(response.getStatusCode(), 404);
	  
  }
}
