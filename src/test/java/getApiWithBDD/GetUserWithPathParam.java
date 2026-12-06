package getApiWithBDD;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

import java.util.HashMap;
import java.util.Map;

public class GetUserWithPathParam {
	
	@Test
	public void getSpecificUserWithPathparam() {
		
		RestAssured.baseURI="https://gorest.co.in";
		
		given().log().all()
		  .header("Authorization","Bearer YOUR_GOREST_TOKEN")
		  .pathParam("userId", 8538645)
		.when()
		   .get("public/v2/users/{userId}")
		.then().log().all()
		   .assertThat()
		     .statusCode(200);
		
	}
	@Test
	public void getAllUsersWithQueryAndPathparam() {
		
		RestAssured.baseURI="https://reqres.in";
		
		Map<String,String> PathParamMap = new HashMap<String,String>();
		PathParamMap.put("apiname","api");
		PathParamMap.put("resource","users");
		
		Map<String,Integer> QueryParamMap = new HashMap<String,Integer>();
		QueryParamMap.put("page", 2);
		
		given().log().all()
		  .header("x-api-key","reqres_046e01a6d58349818f63ac11c0382a1e") 
		  .pathParams(PathParamMap)
		  .queryParams(QueryParamMap)
		.when()
		   .get("/{apiname}/{resource}")
		.then().log().all()
		   .assertThat()
		     .statusCode(200);
		
		
	}
	

}
