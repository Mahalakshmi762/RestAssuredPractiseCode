package petApiWithLombok;

import java.util.Arrays;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import petApiWithLombok.Pet.Tag;

import static io.restassured.RestAssured.*;

public class CreatePetApiTest {

	@Test
	public void createAPetTest() {
		
		RestAssured.baseURI="https://petstore.swagger.io";
		
		Pet.Category mycategory = new Pet.Category(101,"Dog");
		
		List<String> photoUrls = Arrays.asList("https://dog1.com","https://dog2.com");
		
		Pet.Tag tag1 = new Pet.Tag(201,"Red");
		Pet.Tag tag2 = new Pet.Tag(202,"Black");
		
		List<Tag> tags = Arrays.asList(tag1,tag2);
		
		Pet pet = new Pet(1,"Tom","Available",photoUrls,tags,mycategory);
		
		given().log().all()
		  .contentType(ContentType.JSON)
		  .body(pet) //serialization POJO to JSON
	   .when()
	      .post("/v2/pet")
	   .then().log().all()
	      .statusCode(200);
		
	  }
	
	@Test
public void createAPetUsingBuilderTest() {
		
		RestAssured.baseURI="https://petstore.swagger.io";
		
		Pet.Category mycategory = new Pet.Category.CategoryBuilder().id(101).name("DOG").build();
		
		List<String> photoUrls = Arrays.asList("https://dog1.com","https://dog2.com");
		
		Pet.Tag tag1 = new Pet.Tag.TagBuilder().id(201).name("Red").build();
		Pet.Tag tag2 = new Pet.Tag.TagBuilder().id(202).name("Black").build();
		
		List<Tag> tags = Arrays.asList(tag1,tag2);
		
		Pet pet = new Pet.PetBuilder().id(1).name("Tom").status("Available")
				.photoUrls(photoUrls).tags(tags).category(mycategory).build();
				//(1,"Tom","Available",photoUrls,tags,mycategory);
		
		given().log().all()
		  .contentType(ContentType.JSON)
		  .body(pet)
	   .when()
	      .post("/v2/pet")
	   .then().log().all()
	     .statusCode(200);
	      
	  }
	
	@Test
	public void createAPetWithAssertionTest() {
		
		RestAssured.baseURI="https://petstore.swagger.io";
		
		Pet.Category mycategory = new Pet.Category(101,"Dog");
		
		List<String> photoUrls = Arrays.asList("https://dog1.com","https://dog2.com");
		
		Pet.Tag tag1 = new Pet.Tag(201,"Red");
		Pet.Tag tag2 = new Pet.Tag(202,"Black");
		
		List<Tag> tags = Arrays.asList(tag1,tag2);
		
		Pet pet = new Pet(1,"Tom","Available",photoUrls,tags,mycategory);
		
		Response response =given().log().all()
		  .contentType(ContentType.JSON)
		  .body(pet) //serialization POJO to JSON
	   .when()
	      .post("/v2/pet");
		
		Assert.assertEquals(response.statusCode(),200);
		
		JsonPath js =response.jsonPath();
		
		Assert.assertEquals(js.getInt("id"),pet.getId());
		Assert.assertEquals(js.getString("name"),pet.getName());
		Assert.assertEquals(js.getString("status"),pet.getStatus());
		
		Assert.assertEquals(js.getInt("category.id"),mycategory.getId());
		Assert.assertEquals(js.getString("category.name"),mycategory.getName());
		
		for(int i=0;i<tags.size();i++) {
			
			Assert.assertEquals(js.getInt("tags["+i+"].id"),pet.getTags().get(i).getId());
			Assert.assertEquals(js.getString("tags["+i+"].name"),pet.getTags().get(i).getName());
			
		}
		
	   
	      
	  }
	
	
}
