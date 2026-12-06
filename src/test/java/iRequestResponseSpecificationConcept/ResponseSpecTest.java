package iRequestResponseSpecificationConcept;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.specification.ResponseSpecification;

public class ResponseSpecTest {
	
	@Test
	public void ResSpecTest() {
		
		ResponseSpecification ResSpec= RestAssured.expect()
		.statusCode(200)
		.header("Content-Type","application/json; charset=utf-8")
	    .header("Server","cloudflare");
		
	RestAssured.given()
	    .baseUri("https://gorest.co.in/")
	    .header("Authorization","Bearer YOUR_GOREST_TOKEN")
	.when()
	  .get("public/v2/users")
	.then()
	  .spec(ResSpec);
		
	}

}
