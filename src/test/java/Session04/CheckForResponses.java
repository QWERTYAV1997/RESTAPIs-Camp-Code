package Session04;

import org.testng.Assert;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;

public class CheckForResponses
{
	//https://reqres.in/api/users/2
	
	@Test (enabled = false)
	public void GetSingleuser()
	{
		//specify BaseURI
		baseURI = "https://reqres.in/api/users/2";
		//GetRequestSpecification
		RequestSpecification requestSpec = given();
		//call-getmethod
		Response response = requestSpec.get();
		//gets response code
	//------------------------------------------------------------ASSERT STATUS-----------------------
	    int statuscode = response.getStatusCode();
		//validate actual status code with expected
	    Assert.assertEquals(statuscode, 200,"inCorrect status code received"); 
	    String statusLine = response.getStatusLine();
	    Assert.assertEquals(statusLine,"HTTPS/1.1 200 Ok" , "incorrect status line returned"); 
	    
}	
	@Test (enabled = false)
	public void GetSingleuservalidatableResponse()
	{
		//specify BaseURI
		baseURI = "https://reqres.in/api/users/2";
		//GetRequestSpecification
		RequestSpecification requestSpec = given();
		//call-getmethod
		Response response = requestSpec.get();
	//----------------------------------------------Validatable-response Method --------------------------------------	
		ValidatableResponse validateRes = response.then();
		//status--code
		validateRes.statusCode(200);
		//statusLine
		validateRes.statusLine("HTTPS/1.1 200 Ok");  
	}	

	@Test
	public void GetSingleuserBDDstyle()
	{
		//-------------------------BDD STYLE FOR Response Status VLIDATION-------------------
		given()
		
		.when().get("https://reqres.in/api/users/2")
		
		.then().statusCode(200).statusLine("HTTP/1.1 200 OK");
	}

}
