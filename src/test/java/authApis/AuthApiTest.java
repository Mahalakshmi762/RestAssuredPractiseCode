package authApis;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class AuthApiTest {
	
	@Test
	public void basicAuthApiTest() {
		
		RestAssured.baseURI="https://the-internet.herokuapp.com";
		
		RestAssured.given()
		         .auth().basic("admin","admin")
		    .when()
		      .get("/basic_auth")
		      
		    .then().log().all()
		       .assertThat().statusCode(200);
		      
		}
	@Test
	public void DigestAuthApiTest() {
		
		RestAssured.baseURI="https://postman-echo.com";
		
		RestAssured.given()
		         .auth().digest("postman","password")
		    .when()
		      .get("/digest-auth")
		      
		    .then().log().all()
		       .assertThat().statusCode(200);
		      
		}
	@Test
	public void PreemptiveAuthApiTest() {  // a step more secure than digest auth - actually this is deprecated now
		
		RestAssured.baseURI="https://the-internet.herokuapp.com";
		
		RestAssured.given()
		         .auth().preemptive().basic("admin","admin")
		    .when()
		      .get("/basic_auth")
		      
		    .then().log().all()
		       .assertThat().statusCode(200);
		      
		}

}
