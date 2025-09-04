package api.crudoperations;


import static io.restassured.RestAssured.*;
import api.endpoints.BaseURI;
import io.restassured.response.*;

public class DeleteUser 
{
  
	public static Response deleteUser(String payload)
	{
		Response response=given().log().all()
		.pathParam("username", payload)
		
		.when()
		.delete(BaseURI.delete_url);
		//System.out.println("***********Deleted User Details are :********************");
		return response;
		
		
	}
}





