package api.crudoperations;
import io.restassured.http.ContentType;
import static io.restassured.RestAssured.*;
import api.endpoints.BaseURI;
import api.payloads.UserPayload;
import io.restassured.response.*;

public class CreateUser 
{
	
	public static Response createUser(UserPayload payload)
	{
		//payload=new UserPayload();
		Response response=given().log().all()
		.contentType(ContentType.JSON)
		.accept(ContentType.JSON)
		.body(payload)
		.when()
		.post(BaseURI.post_url);
		response.then().log().all();
		//System.out.println("***********Create User Details are :********************");
		return response;
		
		
	}
}
