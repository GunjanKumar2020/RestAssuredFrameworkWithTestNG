package api.test;

import org.testng.Assert;
import org.testng.annotations.Ignore;
import org.testng.annotations.Test;
import api.basetest.Initialization;
import api.crudoperations.UpdateUser;
import api.utilities.RandomUserData;
import io.restassured.response.Response;

public class UpdateUserTest extends Initialization
{
	
	
	@Test(priority=3)
	public void validateUpdateUserAPI()
	{
		System.out.println("***********Updated User Details are*************");
		payload.setFirstName("Kumar");
		payload.setLastName("Sanu");
		payload.setEmail("k.Shanu@gmail.com");
		
		Response response=UpdateUser.updateUser(payload.getUsername(),payload);
		response.then().log().all();
		Assert.assertEquals(response.statusCode(), 200);
		
		
	}

}
