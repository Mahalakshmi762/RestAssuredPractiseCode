package createUserWithPostApi;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.equalTo;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class CreateUserApiTest {
	
   public String getemailid() {
		
		return "Apiautomation"+System.currentTimeMillis()+"@outlook.com";
	}
   
	@Test
	public void CreateAUserTest() throws IOException {

		String emailId =getemailid();
		
		//Convert the Json file content to string 
		String rawjson = new String(Files.readAllBytes(Paths.get("./src/test/resource/jsons/User.json")));
		rawjson= rawjson.replace("{{email}}", emailId);
		
		System.out.println("-----------------POST CALL------------------");
		
		baseURI = "https://gorest.co.in";

		//1. POST : Create a User
		int UserId = given().log().all()
			  .contentType(ContentType.JSON)
			  .header("Authorization","Bearer YOUR_GOREST_TOKEN")
			  .body(rawjson)
		   .when()
		     .post("/public/v2/users")
		     
		   .then().log().all()
		     .assertThat()
		       .statusCode(201)
		          .extract()
		          .path("id");
			
		System.out.println("UserId :" +UserId);	
		System.out.println("-----------------GET CALL------------------");
		//2. Get a User by using the same userID
		
		given().log().all()
		 .header("Authorization","Bearer YOUR_GOREST_TOKEN")
		.when() 
		  .get("/public/v2/users/"+UserId)
		.then().log().all()
		  .assertThat()
            .statusCode(200)
             .and()
              .body("id",equalTo(UserId))
              .body("name",equalTo("RohithSharma"))
              .body("email", equalTo(emailId));
             
	  }


}
