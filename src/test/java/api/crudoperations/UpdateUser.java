package api.crudoperations;
import io.restassured.*;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

import api.endpoints.BaseURI;
import api.payloads.UserPayload;
import io.restassured.response.*;

public class UpdateUser 
{
  
	public static Response updateUser(String userName, UserPayload payload)
	{
		Response response=given().log().all()
		.contentType(ContentType.JSON)
		.accept(ContentType.JSON)
		.pathParam("username", userName)
		.body(payload)
		.when()
		.put(BaseURI.update_url);
		//System.out.println("***********Update User Details are :********************");
		return response;
		
		
	}
}





