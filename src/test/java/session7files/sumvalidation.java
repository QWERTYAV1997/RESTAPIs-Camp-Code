package session7files;

import org.testng.annotations.Test;
import io.restassured.path.json.JsonPath;
import junit.framework.Assert;

public class sumvalidation {
	
	@Test
	public void sumOfcourses()
	{
		int sum = 0;
		JsonPath js = new JsonPath(payload.courseprice());	
		int count = js.getInt("courses.size()");
		
		for (int i=0 ;i<count;i++ )	
		{
		int price =js.getInt("courses["+i+"].price");	
		int copies=js.getInt("courses["+i+"].copies");	
		int amt = price*copies;
		System.out.println(amt);
		sum = sum+amt;
		}
		
		System.out.println(sum);
	    int purchaseAmount = js.getInt("dashboard.purchaseAmount");
	    Assert.assertEquals(sum, purchaseAmount);
	}
}
