package com.file;

import io.restassured.path.json.JsonPath;

public class NestedJson {
	public static void main(String[] args) {
		JsonPath js = new JsonPath(Payload.CourseDetails());
		int Course_count = js.getInt("courses.size()");
		System.out.println(Course_count);
		
		int puechase_amt = js.getInt("dashboard.purchaseAmount");
		System.out.println(puechase_amt);
		
		String get_course = js.get("courses[0].title");
		System.out.println(get_course);
		
		for (int i=0;i<Course_count;i++)
		{
			System.out.println(js.get("courses["+i+"].title").toString());
			System.out.println(js.get("courses["+i+"].price").toString());
		}
		int copies = (js.getInt("courses[2].copies"));
		System.out.println(copies);
		
		
		for(int i=0;i<Course_count;i++)
		{
			String courseDetails = js.get("courses["+i+"].title");
			if(courseDetails.equalsIgnoreCase("RPA"))
			{
				System.out.println(js.get("courses["+i+"].copies").toString());
			}
		}
	}

}
