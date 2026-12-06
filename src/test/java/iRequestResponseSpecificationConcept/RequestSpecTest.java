package iRequestResponseSpecificationConcept;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;

public class RequestSpecTest {
	
	@Test
	public void reqSpecTest() {
		
	RequestSpecification RequestSpec =RestAssured.given().log().all()
		      .baseUri("https://jsonplaceholder.typicode.com")
		      .header("Content-Type","application/json");
	
	//1. posts
	
	RequestSpec.get("/posts")
	     .then().log().all()
	     .statusCode(200);
	
	System.out.println("-----------space ---------------");
	
//	//2. Comments
//		RequestSpec.get("/Comments")
//		     .then().log().all()
//		     .statusCode(200);
//		
//   //3. Create a post using post call : /posts
//		RequestSpec.body("{\r\n"
//				+ "    \"userId\": 10,\r\n"
//				+ "    \"id\": 99,\r\n"
//				+ "    \"title\": \"Unicorn\",\r\n"
//				+ "    \"body\": \" My book \"\r\n"
//				+ "  }")
//		.post("/posts")
//		.then().log().all()
//	     .statusCode(201);
//			
	}
	
	@Test
	public void gorestAPITest() {
		
		RequestSpecification RequestSpec =RestAssured.given().log().all()
			      .baseUri("https://gorest.co.in")
			      .header("Content-Type","application/json")
			      .header("Authorization","Bearer YOUR_GOREST_TOKEN");
		
		RequestSpec.get("public/v2/users")
		.then().log().all()
	     .statusCode(200);
		
		RequestSpec.get("public/v2/users/8614689")
		.then().log().all()
	     .statusCode(200);
		
	}
	@Test
	public void gorestAPIWithQueryParamsTest() {
		
		RequestSpecification RequestSpec =RestAssured.given().log().all()
			      .baseUri("https://gorest.co.in")
			      .queryParam("name","naveen")
			      .queryParam("Status","Active")
			      .header("Content-Type","application/json")
			      .header("Authorization","Bearer YOUR_GOREST_TOKEN");
		
		RequestSpec.get("public/v2/users")
		.then().log().all()
	     .statusCode(200);
		
		
	}
	
	

}
