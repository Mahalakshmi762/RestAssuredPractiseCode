package authApis;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class ApiKeyTest {
	
	@Test
	public void googleGeminiAiModelTest() {
		
		RestAssured.baseURI="https://generativelanguage.googleapis.com";
		
		RestAssured.given()
		  .header("x-goog-api-key","YOUR_API_KEY")
		  .contentType(ContentType.JSON)
		  .body("{\r\n"
		  		+ "    \"model\": \"gemini-3.8-flash\",\r\n"
		  		+ "    \"input\": \"Explain how AI works\",\r\n"
		  		+ "    \"stream\": true\r\n"
		  		+ "  }")
		  .when().urlEncodingEnabled(false)
		     .post("/v1beta/interactions?alt=sse")
		  .then().log().all()
		     .assertThat()
		       .statusCode(200);
	}

	
}
