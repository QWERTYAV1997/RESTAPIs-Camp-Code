package Day1;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import java.util.*;

/*GHERKIN LANGUAGE METHODS
given()-when sending API request-set cookies , add auth , add param , set headers info etc...

when()-get post put patch delete 

then()-validate status code , extract response , extract behavior
*/

public class HTTPrequest 
{
	int id;
  @Test(priority=1)
	
   void getUsers() 
   {
		 given()
	            
		.when()
		    .get("https://reqres.in/api/users?page=2")
		
		.then()
	          .statusCode(200)
		      .body("page",equalTo(2))
		      .log().all();	
   }
	
	@Test(priority=2)
	void createUser()
	
	{
		HashMap data=new HashMap();
		data.put("name", "abhi");
		data.put("job","qa");
		
		id=given()
		.contentType("application/json")
		.body(data)
		
		.when()
		   .post("https://reqres.in/api/users")
		   .jsonPath().getInt("id");
		
		  // .then()
	        //  .statusCode(201)
		      //.log().all();	
	}
	
	@Test(priority=3,dependsOnMethods  = {"createUser"})    //updatedependsOn create user
	void updateUser()
	{
		HashMap data=new HashMap();
		data.put("name", "abhishek");
		data.put("job","qa");
		
	given()
		.contentType("application/json")
		.body(data)
		
		.when()
		   .post("https://reqres.in/api/users"+id) //concatenateID
		
		  .then()
	        .statusCode(201)
		      .log().all();	
		
	}
	
	@Test(priority=4)    
	void deleteUser()
	{
		
		when()
		   .delete("https://reqres.in/api/users"+id) //concatenateID
		
		  .then()
	        .statusCode(204)
		      .log().all();	
		
	}	
}




















