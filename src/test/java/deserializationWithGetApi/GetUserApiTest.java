package deserializationWithGetApi;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;


import org.testng.Assert;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;


import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class GetUserApiTest {
	
	
	public String getemailId() {
		return "apiautomation"+System.currentTimeMillis()+"@2026.com";
	}
	
	@Test
	public void CreateAUserTest() 
	{
		String emailId =getemailId();
		
	    baseURI = "https://gorest.co.in";

	  //create object of User Class:
		UserLombok user = new UserLombok(null,"Subramanyam",emailId,"male","active");
				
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
	     
	 System.out.println("-------------------GET CALL -------------------");
	 
	 Response response = given().log().all()
	   .header("Authorization","Bearer YOUR_GOREST_TOKEN")
	 .when()
	    .get("/public/v2/users/"+ID);
	 
	 // de-serialization : JSON Response to POJO
	 // Using jackson  --> ObjectMapper
	 
	 ObjectMapper mapper = new ObjectMapper();
	 try {
		UserLombok userRes = mapper.readValue(response.getBody().asString(),UserLombok.class);
		// Here the UserLombok.class is used for template - ( i.e blue print)
		//It will create a new UserLombok class object 
		System.out.println(userRes);
		
		Assert.assertEquals(ID,userRes.getId());
		
		Assert.assertEquals(userRes.getName(), user.getName());
		Assert.assertEquals(userRes.getEmail(), user.getEmail());
		Assert.assertEquals(userRes.getGender(), user.getGender());
		Assert.assertEquals(userRes.getStatus(), user.getStatus());
		
	} catch (JsonMappingException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (JsonProcessingException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	 
	       
	    }
	

}
