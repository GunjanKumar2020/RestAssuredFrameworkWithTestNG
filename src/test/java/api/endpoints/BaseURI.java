package api.endpoints;

public class BaseURI 
{
	
  public static final String base_URL="https://petstore.swagger.io/v2";
  
  // User Modules end points for CRUD operations
  
         //public static final String post_url = "https://petstore.swagger.io/v2/user";
           public static final String post_url=base_URL+"/user";
           public static final String get_url=base_URL+"/user/{username}"; 
    	   public static final String update_url=base_URL+"/user/{username}";
    	   public static final String delete_url=base_URL+"/user/{username}";
	 

  
}
