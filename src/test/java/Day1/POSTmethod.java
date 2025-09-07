package Day1;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;


public class POSTmethod 

{
 @Test
 public void test03() 
 {
	 JSONObject jsonData = new JSONObject();
	 jsonData.put("name" , "abhi");
	 jsonData.put("job"  , "qa");
	 
	 
	RestAssured.baseURI = "https://reqres.in/api/users";
	RestAssured.given().header("Content-type","application/json").
	contentType(ContentType.JSON).body(jsonData.toJSONString()).
	when().post().then().statusCode(201).
	log().all();
 }
}