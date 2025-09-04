package api.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import api.basetest.Initialization;
import api.crudoperations.GetUser;

import io.restassured.response.Response;

public class GetUserTest extends Initialization
{

	@Test(priority=2)
	public void ValidateGetUserAPI()
	{
		System.out.println("***********GET User Details are*************");
		Response response=GetUser.getUser(payload.getUsername());
		response.then().log().all();
		Assert.assertEquals(response.statusCode(), 200);
		
	}
}
