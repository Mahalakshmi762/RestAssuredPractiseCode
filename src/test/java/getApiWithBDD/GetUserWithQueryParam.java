package getApiWithBDD;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

import java.util.HashMap;
import java.util.Map;


public class GetUserWithQueryParam {
	
	@Test
	public void getUserWithQueryParam(){
		
		RestAssured.baseURI="https://gorest.co.in";
		
		given().log().all()
		       .header("Authorization","Bearer YOUR_GOREST_TOKEN")
		       .queryParam("name","Bhoopati")
		       .queryParam("status","inactive")
	   .when().log().all()
	          .get("public/v2/users")
	          
	   .then().log().all()
	          .assertThat()
	          .statusCode(200)
	    .and()
	         .contentType(ContentType.JSON);
	          
	}
	@Test
	public void getUserWithHashMapQueryParam(){
		
		RestAssured.baseURI="https://gorest.co.in";
		
		Map<String,String> UserQueryMap = new HashMap<String,String>();
		UserQueryMap.put("name", "Bhoopati");
		UserQueryMap.put("status", "inactive");
		UserQueryMap.put("gender", "male");
		
		
		given().log().all()
	       .header("Authorization","Bearer YOUR_GOREST_TOKEN")
	       .queryParams(UserQueryMap)
	       
       .when().log().all()
           .get("public/v2/users")
       
       .then().log().all()
              .assertThat()
              .statusCode(200)
       .and()
            .contentType(ContentType.JSON);
		
	}

}
