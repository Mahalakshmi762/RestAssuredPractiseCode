package iRequestResponseSpecificationConcept;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class ReqResponseSpecTest {
	
	RequestSpecification reqspec, reqQueryParamSpec,reqspecinvalidAuth;
	ResponseSpecification resspec,responsespecinvalidAuth,resspec_401;
	
	@BeforeTest
	public void setup() {
		
		reqspec = given().log().all()
				.baseUri("https://gorest.co.in")
		.header("Content-Type","application/json")
	   .header("Authorization","Bearer YOUR_GOREST_TOKEN");
		
		reqQueryParamSpec =
				given().log().all()
				.baseUri("https://gorest.co.in")
		.header("Content-Type","application/json")
	    .header("Authorization","Bearer YOUR_GOREST_TOKEN")
	    .queryParam("name","naveen")
	    .queryParam("Status","Active");
		
		reqspecinvalidAuth = 
				given().log().all()
				.baseUri("https://gorest.co.in")
		.header("Content-Type","application/json")
	   .header("Authorization","invalid");
		
		
		resspec = expect()
				  .statusCode(200)
					.header("Content-Type","application/json; charset=utf-8")
				    .header("Server","cloudflare")
				    .time(lessThan(5000L)); // reponsetime less than 5000 ms
		
		resspec_401=expect()
				  .statusCode(401)
				  .header("Content-Type","application/json; charset=utf-8")
				    .header("Server","cloudflare")
				    .time(lessThan(2000L))// reponsetime less than 2000 ms
		           .body("message",equalTo("Invalid token")); 
				  
		
		}
	@Test
	public void getUsersTest() {
		
		reqspec.get("public/v2/users")
				.then()
				.spec(resspec);
		
	}
    @Test
   public void getUsersWithQueryParamTest() {
		
	   reqQueryParamSpec.get("public/v2/users")
				.then()
				.spec(resspec);
		
	}
    @Test
   public void authTest() {
	   
	   reqspecinvalidAuth.get("public/v2/users")
		.then()
		.spec(resspec_401);

	 }
	

}
