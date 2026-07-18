package com.sample;

import static org.testng.Assert.*;

import org.testng.annotations.Test;

import com.file.Payload;

import io.restassured.path.json.JsonPath;

public class SumCourse {
	
	@Test
	public void SumCourse()
	{
		int sum = 0;
		JsonPath js = new JsonPath(Payload.CourseDetails());
		int course = js.getInt("courses.size()");
		for(int i =0;i<course;i++)
		{
			int price = js.getInt("courses["+i+"].price");
			int copies =js.getInt("courses["+i+"].copies");
			int val = price * copies ;
			System.out.println(val);
			sum = sum + val;
		
			
		}
		System.out.println(sum);
		int pur_amt =  js.getInt("dashboard.purchaseAmount");
		System.out.println(pur_amt);	
		assert.assertEquals(sum, pur_amt);
	}

}
