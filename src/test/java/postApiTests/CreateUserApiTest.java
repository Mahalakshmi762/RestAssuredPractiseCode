package postApiTests;

import static io.restassured.RestAssured.*;

//import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

@Test
public class CreateUserApiTest {
	
	@BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://gorest.co.in";
    }

	public String getemailid() {
		
		return "Apiautomation"+System.currentTimeMillis()+"@outlook.com";
	}
	
	public void CreateUserWithJsonStringTest() { // 1st approach - don't prefer for lengthy input
		
		given().log().all()
		  .contentType(ContentType.JSON)
		  .header("Authorization","Bearer YOUR_GOREST_TOKEN")
		  .body("{\r\n"
		  		+ "    \"name\": \"Ramu\",\r\n"
		  		+ "    \"email\": \"lassy@outlook.com\",\r\n"
		  		+ "    \"gender\": \"Female\",\r\n"
		  		+ "    \"status\": \"active\"\r\n"
		  		+ "}")
	   .when()
	     .post("/public/v2/users")
	     
	   .then().log().all()
	     .assertThat()
	       .statusCode(201);
	}
	
@Test	
public void CreateUserWithRandomEmailTest() {
		
		
		String emailid =getemailid();
		
		given().log().all()
		  .contentType(ContentType.JSON)
		  .header("Authorization","Bearer YOUR_GOREST_TOKEN")
		  .body("{\r\n"
		  		+ "    \"name\": \"Maheshwari\",\r\n"
		  		+ "    \"email\": \""+emailid+"\",\r\n"
		  		+ "    \"gender\": \"Female\",\r\n"
		  		+ "    \"status\": \"active\"\r\n"
		  		+ "}")
	   .when()
	     .post("/public/v2/users")
	   .then().log().all()
	     .assertThat()
	       .statusCode(201);
	}

	/*
	 * @Test public void CreateUserWithJsonFileTest() {
	 * 
	 * RestAssured.baseURI = "https://gorest.co.in";
	 * 
	 * given().log().all() .contentType(ContentType.JSON) .header(
	 * "Authorization","Bearer YOUR_GOREST_TOKEN"
	 * ) .body(new File("./src/test/resource/jsons/User.json")) .when()
	 * .post("/public/v2/users")
	 * 
	 * .then().log().all() .assertThat() .statusCode(201); }
	 */
@Test
public void CreateUserWithJsonFileWithEmailReplacementTest() throws IOException {

	String emailId =getemailid();
	
	//Convert the Json file content to string 
	String rawjson = new String(Files.readAllBytes(Paths.get("./src/test/resource/jsons/User.json")));
	rawjson= rawjson.replace("{{email}}", emailId);
		
		given().log().all()
		  .contentType(ContentType.JSON)
		  .header("Authorization","Bearer YOUR_GOREST_TOKEN")
		  .body(rawjson)
	   .when()
	     .post("/public/v2/users")
	     
	   .then().log().all()
	     .assertThat()
	       .statusCode(201);
  }

}
