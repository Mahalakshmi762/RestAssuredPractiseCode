package schemaValidation;

import static io.restassured.RestAssured.given;

import java.io.File;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class GetApi_SchemaValidation {
	
	@Test
	public void getAllUsersSchemaValidation() {
		
		RestAssured.baseURI="https://gorest.co.in";
				given().log().all()
				  .header("Authorization","Bearer YOUR_GOREST_TOKEN")
				  
				.when()
				   .get("/public/v2/users")
				.then().log().all()
				   .assertThat()
				     .statusCode(200)
				     .body(matchesJsonSchemaInClasspath("getUsersSchema.json"));
		
	}
	
	@Test
	public void CreateAUsersTestSchemaValidation() {
		
		RestAssured.baseURI="https://gorest.co.in";
				given().log().all()
				  .header("Authorization","Bearer YOUR_GOREST_TOKEN")
				  .contentType(ContentType.JSON)
				  .body(new File("./src/test/resource/jsons/NewUser.json"))
				  
				.when()
				   .post("/public/v2/users")
				.then().log().all()
				   .assertThat()
				     .statusCode(201)
				     .body(matchesJsonSchemaInClasspath("CreateAUser.json"));
		
	}
	
	

}
