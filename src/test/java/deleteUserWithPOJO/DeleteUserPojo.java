package deleteUserWithPOJO;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import org.testng.annotations.Test;

import createUserWithPOJO.User;
import io.restassured.http.ContentType;

public class DeleteUserPojo {
	
	public String getemailId() {
		return "apiautomation"+System.currentTimeMillis()+"@2026.com";
	}
	
	
	
	@Test
	public void CreateAUser() 
	{
		String emailId =getemailId();
		
	    baseURI = "https://gorest.co.in";

	  //create object of User Class:
		User user = new User("Shanmukh",emailId,"male","active");
				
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
	 
	 System.out.println("-------------------3. DELETE CALL -------------------");
	 
	 
	 // Delete a user by using the same userid
	 given().log().all()
	  .header("Authorization","Bearer YOUR_GOREST_TOKEN")
	  
   .when()
       .delete("/public/v2/users/"+ID)
    .then().log().all()
       .assertThat()
          .statusCode(204);
          
 System.out.println("-------------------4. GET CALL -------------------");
	 
	 given().log().all()
	   .header("Authorization","Bearer YOUR_GOREST_TOKEN")
	 .when()
	    .get("/public/v2/users/"+ID)
	 .then().log().all()
	   .assertThat()
	     .statusCode(404)
	     .and()
	       .body("message",equalTo("Resource not found")); //actual(Use Response attributes) Vs Expected 
	       
	 }
}





