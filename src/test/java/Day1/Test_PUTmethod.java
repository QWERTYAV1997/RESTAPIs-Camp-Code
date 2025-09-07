package Day1;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class Test_PUTmethod
{
	
	@Test
	public void test04()
	
	{
	
		 JSONObject jsonData = new JSONObject();
		 jsonData.put("name" , "abhivyas");
		 jsonData.put("job"  , "teacher");
		 
		 RestAssured.baseURI = "https://reqres.in/api/users/419";
			RestAssured.given().header("Content-type","application/json").
			contentType(ContentType.JSON).body(jsonData.toJSONString()).
			when().put().then().statusCode(200).
			log().all();
	
}
}
