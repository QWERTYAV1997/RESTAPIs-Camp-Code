package session06;

import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.RequestSpecification;
import junit.framework.Assert;

public class validresponsebody 
{
	//https://reqres.in/api/users/2
	
	@Test
	public void userlistResponseBody()
	
	{   
		RequestSpecification requestSpec = RestAssured.given();		
		requestSpec.baseUri("https://reqres.in");
		requestSpec.basePath("api/users?page=2");
		Response response = requestSpec.get();
		
		//readresponseBODY
		ResponseBody responseBody = response.getBody();	
		
	    /*String responseString = responseBody.asString();
		System.out.println("Response Body" + responseString);
		
		//CHECK FOR PRESENCE OF GEORGE IN RESPONSE BODY
		Assert.assertEquals(responseString.contains("Prachi",true);*/
		
		//get-json path view of response body
		JsonPath jsonPathview = responseBody.jsonPath();
		String firstName = jsonPathview.get("data[0].first_name");
		Assert.assertEquals(firstName,"George","Check for presence of first name :");
	}
}
