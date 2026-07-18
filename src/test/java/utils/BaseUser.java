package utils;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class BaseUser {

	public static RequestSpecification request;
	public static Response response;
	
	public static void setup() {
		
		RestAssured.baseURI = "https://jsonplaceholder.typicode.com/posts";
		
		request = RestAssured.given();
	}
	
	
	
}
