package Day1;

import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import io.restassured.response.Response;

import java.util.*;


public class RestRequests 
{
	@Test 
	public void test01() 
	{ 
		Response response = get("https://reqres.in/api/users?page=2");
		System.out.println("Response code :" +response.getStatusCode());
		System.out.println("Response body :" + response.getBody().asString());
		System.out.println("Response Time :" + response.getTime());
		System.out.println("Response Header :" + response.getHeader("Content-Type"));
		
		//validate status code if it matches or not
		int expectedstatuscode = 200;
		int statuscode = response.getStatusCode();
		Assert.assertEquals( expectedstatuscode,statuscode) ;
		
	}
	
	@Test
	
	public void test02()
	{
		//given when then 
		baseURI = "https://reqres.in/api/users";
        given().queryParam("Page" ,"2").when().get().then().statusCode(200);
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	}
	
	
	
