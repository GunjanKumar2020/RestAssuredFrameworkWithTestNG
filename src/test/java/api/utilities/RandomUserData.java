package api.utilities;

import com.github.javafaker.Faker;



public class RandomUserData 
{
	private static final Faker faker = new Faker(); 
	
	public static int generateRandomUserId()
	{
		
		return faker.number().numberBetween(1000, 9999);
	}
	
	public static String generateRandomUsername()
	{
		
		return faker.name().username();
		
	}
	
	public static String generateRandomUserFirstName()
	{
		
		return faker.name().firstName();
	}
	
	public static String generateRandomUserLastName()
	{
		
		return faker.name().lastName();
	}
	
	public static String generateRandomUserPhoneNumber()
	{
		
		return faker.phoneNumber().subscriberNumber(10);
	}
	
	public static String generateRandomUserEmailId()
	{
		
		return faker.internet().safeEmailAddress();
	}
	
	public static String generateRandomUserPassword()
	{
		
		return faker.internet().password(5,10);
	}


}

