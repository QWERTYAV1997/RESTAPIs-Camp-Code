package Session05;

import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class ValidateResHeader 
{   
	@Test
	public void GetSingleUser()
	{
	//GetequestSpecification	
	RequestSpecification requestSpec = RestAssured.given();	
	
	//SpecifyBaseURI
	requestSpec.baseUri("https://reqres.in");
	requestSpec.basePath("/api/users/2");
	
	//createGetRequest
	Response response = requestSpec.get();
	String contentType = response.getHeader("Content-Type");
	String connection =  response.getHeader("Connection");
	System.out.println("Value of content-type:" + contentType);
	System.out.println("Value of connection:" + connection); 
	
	//ToListsThe header collection 
	Headers headersLists = response.getHeaders();
    for(Header header:headersLists)
{
	System.out.println( header.getName() + ":" + header.getValue());
}
}		
}
