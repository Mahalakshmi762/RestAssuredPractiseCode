package updateUserWithPOJO;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.equalTo;

import org.testng.annotations.Test;

import createUserWithPOJO.User;
import io.restassured.http.ContentType;

public class UpdateUserPojo {
	
	public String getemailId() {
		return "apiautomation"+System.currentTimeMillis()+"@2026.com";
	}
	
	
	
	@Test
	public void CreateAUser() 
	{
		String emailId =getemailId();
		
	    baseURI = "https://gorest.co.in";

	  //create object of User Class:
		User user = new User("Saravana",emailId,"male","active");
				
	 int ID =given().log().all()
			  .contentType(ContentType.JSON)
			  .header("Authorization","Bearer YOUR_GOREST_TOKEN")
			  .body(user) //auto serialization 
	 .when()
	    .post("/public/v2/users")
	 .then().log().all()
	   .assertThat()
	     .statusCode(201)
	      .extract()
	       .path("id");
	 
	 System.out.println("Newly Created UserdID is :"+ID);
	     
	 System.out.println("-------------------2. GET CALL -------------------");
	 
	 given().log().all()
	   .header("Authorization","Bearer YOUR_GOREST_TOKEN")
	 .when()
	    .get("/public/v2/users/"+ID)
	 .then().log().all()
	   .assertThat()
	     .statusCode(200)
	     .and()
	       .body("id",equalTo(ID))
	       .body("name",equalTo(user.getName()))
	       .body("email",equalTo(emailId))
	       .body("status", equalTo(user.getStatus()));
	 
	 System.out.println("-------------------3. PUT CALL -------------------");
	 
	 //Update user info  using setters
	 user.setName("KARTHIK");
	 user.setStatus("inactive");
	 
	 given().log().all()
	  .contentType(ContentType.JSON)
	  .header("Authorization","Bearer YOUR_GOREST_TOKEN")
	  .body(user) //auto serialization 
   .when()
       .put("/public/v2/users/"+ID)
    .then().log().all()
       .assertThat()
          .statusCode(200)
          .and()
	       .body("id",equalTo(ID))
	       .body("name",equalTo(user.getName()))
	       .body("email",equalTo(emailId))
	       .body("status", equalTo(user.getStatus()));
	 
 System.out.println("-------------------4. GET CALL -------------------");
	 
	 given().log().all()
	   .header("Authorization","Bearer YOUR_GOREST_TOKEN")
	 .when()
	    .get("/public/v2/users/"+ID)
	 .then().log().all()
	   .assertThat()
	     .statusCode(200)
	     .and()
	       .body("id",equalTo(ID))  //actual(Use Response attributes) Vs Expected 
	       .body("name",equalTo(user.getName()))
	       .body("email",equalTo(emailId))
	       .body("gender",equalTo(user.getGender()))
	       .body("status", equalTo(user.getStatus()));
	 
	 

	       
	 
	    }

}
