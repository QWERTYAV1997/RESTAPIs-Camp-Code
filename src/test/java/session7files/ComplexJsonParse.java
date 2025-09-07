package session7files;

import static io.restassured.path.json.JsonPath.*;
import io.restassured.path.json.JsonPath;

public class ComplexJsonParse
    {	
	public static void main(String[] args)
	
	
	{    //PrintCouseSize
		JsonPath js = new JsonPath(payload.courseprice());
		int count = js.getInt("courses.size()");
		System.out.println(count);
		
		//printAmount
		int totalamt = js.getInt("dashboard.purchaseAmount");
		System.out.println(totalamt);
		
		//printTitle
		String FirstCourse = js.get("courses[2].title");
		System.out.println(FirstCourse);
		
		//printCourseTitle
		for(int i=0 ; i<count;i++)
		{		
			String courseTitles = js.get("courses["+i+"].title");
			System.out.println (js.get("courses["+i+"].price").toString());
			System.out.println(courseTitles);
		}	
		System.out.println("Print no. of copies sold by RPA courses");
		
		for(int i=0 ; i<count;i++)
		{
			String courseTitles = js.get("courses["+i+"].title");
			if (courseTitles.equalsIgnoreCase("RPA"))
			{
				//COPIES SOLD
				int copies = js.get("courses["+i+"].copies");
				System.out.println(copies);
				break;
			}
			}
	}
	}
