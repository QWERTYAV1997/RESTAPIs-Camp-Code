package session7;

import static io.restassured.RestAssured.*;
import io.restassured.path.json.JsonPath;
import static org.hamcrest.Matchers.*;
import io.restassured.RestAssured;
import junit.framework.Assert;
import session7files.Resuablemethod;
import session7files.payload;

public class RSAapi {
	
	public static void main(String[] args)
	
	{
		RestAssured.baseURI= "https://rahulshettyacademy.com";
	    String response  = given().log().all().queryParam("key", "qaclick123").header("Content-Type","application/json")
	    		
//AddPlace-----API		
		.body(payload.addplace()).when().post("maps/api/place/add/json")
		.then().assertThat().statusCode(200).body("scope", equalTo("APP"))
		.header("server","Apache/2.4.52 (Ubuntu)")
		.extract().response().asString();
	    System.out.println(response);
	    
	    JsonPath js = new JsonPath(response);
	    String placeid = js.getString("place_id");
	    System.out.println(placeid);
	    
	    String newAddress =  " Summer walk africa ";
	    given().log().all().queryParam("key", "qaclick123").header("Content-Type","application/json")
	    .body("{\r\n"
	    		+ "    \"place_id\": \""+placeid+"\",\r\n"
	    		+ "    \"address\": \""+newAddress+"\",\r\n"
	    		+ "    \"key\": \"qaclick123\"\r\n"
	    		+ "}")
	    
//UpdatePlace-----API
	    .when().put("maps/api/place/update/json")
	    .then().assertThat().log().all().statusCode(200).body("msg", equalTo("Address successfully updated"));
	    
	    String getPlaceResponse = given().log().all().queryParam("key", "qaclick123")
	    .queryParam("placeid",placeid)
	    
//GetPlace-----API
	    .when().get("maps/api/place/get/json")
	    .then().assertThat().log().all().statusCode(200).extract().response().asString();
	    
	   JsonPath js1 =  Resuablemethod.rawtojson(getPlaceResponse);
	    String actualAddress  = js1.getString("address");
	    System.out.println(actualAddress);
	    Assert.assertEquals(actualAddress, newAddress);
	}
}










