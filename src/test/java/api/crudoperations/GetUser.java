package api.crudoperations;

import static io.restassured.RestAssured.*;
import api.endpoints.BaseURI;
import io.restassured.response.*;

public class GetUser 
{

  
	public static Response getUser(String username)
	{
		Response response=given().log().all()
		.pathParam("username", username)
		
		.when()
		.get(BaseURI.get_url);
		
		//System.out.println("***********Get User Details are :********************");
		return response;
		
		
	}
}




