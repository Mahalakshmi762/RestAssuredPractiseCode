package getApiWithBDD;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;

import static io.restassured.RestAssured.*;

public class GoRestApiBDDTest {
	
	@Test
	public void getUserTest() {
		
		RestAssured.baseURI="https://gorest.co.in";
		
		given().log().all()
		  .header("Authorization","Bearer YOUR_GOREST_TOKEN")
	    .when().log().all()
	      .get("/public/v2/users")
	    .then().log().all()
	       .assertThat()
	         .statusCode(200)
	           .and()
	             .statusLine("HTTP/1.1 200 OK");
	      
	     
		    }
	@Test
	public void authTest(){  //Negative use case 
		
RestAssured.baseURI="https://gorest.co.in";
		
		given().log().all()
		  .header("Authorization","Bearer --naveen")
	    .when().log().all()
	      .get("/public/v2/users")
	    .then().log().all()
	       .assertThat()
	         .statusCode(401)
	         .and()
	         .statusLine("HTTP/1.1 401 Unauthorized");
		
	}
	
	
	   @Test 
	   public void getauthErrorMsgTest(){ //Negative use case 
	  RestAssured.baseURI="https://gorest.co.in"; 
	  String errorMsg = given().log().all()
	      .header("Authorization","Bearer --naveen") 
	  .when().log().all() 
	       .get("/public/v2/users")
	  .then().log().all() 
	       .extract() 
	       .path("message");
	  
	  System.out.println("errorMessage "+errorMsg);
	  Assert.assertEquals(errorMsg,"Invalid token" );
	  
	  
	   }
	 }
