package session7files;

import io.restassured.path.json.JsonPath;
import junit.framework.Assert;

public class Resuablemethod {
	
	public static JsonPath rawtojson(String response)
	{
		JsonPath js1 = new JsonPath(response);
	    return js1;
	}
}
