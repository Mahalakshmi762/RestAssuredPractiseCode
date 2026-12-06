package deSerializationWithJsonArrayResponse;


import org.testng.Assert;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.restassured.RestAssured;
import io.restassured.response.Response;


public class GetAllUsers {
	
	
	@Test
	public void GetAllUsersTest() {
		
		RestAssured.baseURI= "https://gorest.co.in";
		
		Response response = RestAssured.given()
		  .header("Authorization","Bearer YOUR_GOREST_TOKEN")
		.when()
		  .get("/public/v2/users");
		
		response.prettyPrint();
		
		Assert.assertEquals(response.statusCode(), 200);
		
		// de-serialization : JSON Response to POJO
		 // Using jackson  --> ObjectMapper
		 
		 ObjectMapper mapper = new ObjectMapper();
		 
		 try {
			 UserLombok[] users =mapper.readValue(response.getBody().asString(),UserLombok[].class);
			
			for(UserLombok user: users) {
				
				System.out.println("id :" +user.getId());
				System.out.println("Name :" +user.getName());
				System.out.println("Email :" +user.getEmail());
				System.out.println("Status :" +user.getStatus());
				System.out.println("Gender :" +user.getGender());
				System.out.println("---------------------------");
				
			}
		} catch (JsonMappingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (JsonProcessingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		 
		   
		
	
	}
	

}
