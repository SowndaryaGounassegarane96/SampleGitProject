package com.sample;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.Assert;

import com.file.Payload;

public class RestAssuredBasics {
	public static void main(String[] args) {
		
		//given() - all the input details - BaseURI
		//when() - submits the API - HTTP methods, resources
		//then() - validate the response
		RestAssured.baseURI="https://rahulshettyacademy.com";
		String response = given().log().all().queryParam("Key", "qaclick123")
		.body(Payload.AddPlace())
		.when().post("maps/api/place/add/json")
		.then().log().all().assertThat().statusCode(200).body("scope", equalTo("APP"))
		.header("Server", "Apache/2.4.52 (Ubuntu)").extract().response().asString();
		System.out.println(response);
		JsonPath js = new JsonPath(response); // for parsing JSON (input as String)
		//From the JSON response we created the JSON Path class to Parse the JSON by extracting the Place_Id
		String place_id=js.getString("place_id");
		System.out.println(place_id);
		
		String newAddress = "Summer Walk,Australia";
		
		given()
	    .log().all()
	    .queryParam("key", "qaclick123")
	    .header("Content-Type", "application/json")
	    .body("{\r\n"
	            + "\"place_id\":\"" + place_id + "\",\r\n"
	            + "\"address\":\""+newAddress+"\",\r\n"
	            + "\"key\":\"qaclick123\"\r\n"
	            + "}")
	.when()
	    .put("maps/api/place/update/json")
	.then()
	    .log().all()
	    .assertThat()
	    .statusCode(200)
	    .body("msg", equalTo("Address successfully updated"));
		
		
	String addressResponse = 	given().log().all().queryParam("key", "qaclick123")
		.queryParam("place_id", place_id)
		.when().get("maps/api/place/get/json")
		.then().assertThat().statusCode(200).extract().response().asString();
	System.out.println(addressResponse);
	
JsonPath js1 = new JsonPath(addressResponse);
String address = js1.getString("address");
System.out.println(address);

Assert.assertEquals(address, newAddress);
}
}