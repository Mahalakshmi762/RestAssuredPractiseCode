package getApiWithBDD;

import static io.restassured.RestAssured.*;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class GoRestApiTest {
	
	@Test
	public void getSingleUserTest() { //get specific user
		
		RestAssured.baseURI="https://gorest.co.in";
		
		Response response =given().log().all()
		  .header("Authorization","Bearer YOUR_GOREST_TOKEN")
	    .when().log().all()
	      .get("/public/v2/users/8535442");
		
		System.out.println("Status code"+response.statusCode());
		System.out.println("Status code"+response.statusLine());
		
		Assert.assertEquals(response.statusCode(), 200);
		Assert.assertTrue(response.statusLine().contains("200 OK"));
		
		response.prettyPrint();
		
		String ContentType =response.getHeader("Content-Type");
		System.out.println("ContentType is : "+ContentType);
		Assert.assertEquals(ContentType,"application/json; charset=utf-8");
		
		//fetch json response body
		
		JsonPath js = response.jsonPath();
		int userID = js.getInt("id");
		System.out.println("user id is "+userID );
		Assert.assertEquals(userID, 8535442);
		
		String UserName =js.getString("name");
		System.out.println("user name is "+UserName );
		Assert.assertTrue(UserName.contains("Euna"),"The name does not contain the expected value!");
		
		String Userstatus =js.getString("status");
		System.out.println("User Status is "+Userstatus);
		Assert.assertEquals(Userstatus, "active");
		
		String UserEmail=js.get("email");
		System.out.println("User email is "+UserEmail);
		
		
		}	
	@Test
	public void getAllUserTest() { //get ALL users
		
		RestAssured.baseURI="https://gorest.co.in";
		
		Response response =given().log().all()
		  .header("Authorization","Bearer YOUR_GOREST_TOKEN")
	    .when().log().all()
	      .get("/public/v2/users");
		
		System.out.println("Status code"+response.statusCode());
		System.out.println("Status code"+response.statusLine());
		
		Assert.assertEquals(response.statusCode(), 200);
		Assert.assertTrue(response.statusLine().contains("200 OK"));
		
		response.prettyPrint();
		
		String ContentType =response.getHeader("Content-Type");
		System.out.println("ContentType is : "+ContentType);
		Assert.assertEquals(ContentType,"application/json; charset=utf-8");
		
		//fetch the json response body
		
		JsonPath js = response.jsonPath();
		List<Integer> Idlist=js.getList("id");
		System.out.println(" This is the User Idlist - "+Idlist);
		
		List<String> Namelist=js.getList("name");
		System.out.println("This is UserNamelist - "+Namelist);
		
		for(String e :Namelist) {
			System.out.println(e);
			Assert.assertNotNull(e);
		}
	}
		
		

}
