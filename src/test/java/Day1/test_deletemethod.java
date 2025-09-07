package Day1;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class test_deletemethod
{
	@Test
	public void test01()
	{
		
		 JSONObject jsonData = new JSONObject();
		 jsonData.put("name" , "abhivyas");
		 jsonData.put("job"  , "tester");
		 
		 RestAssured.baseURI = "https://reqres.in/api/users/419";
		 RestAssured.given().
			when().
		    delete().
		    then().
			log().all().statusCode(204);
	}
}
