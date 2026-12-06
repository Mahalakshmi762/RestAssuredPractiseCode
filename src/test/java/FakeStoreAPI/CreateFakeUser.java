package FakeStoreAPI;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import FakeStoreAPI.FakeUser.Address;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class CreateFakeUser {
	
	@Test
	public void CreateAFakeUserTest() {
		
		RestAssured.baseURI="https://fakestoreapi.com";
		
		Address.GeoLocation geolocation = new Address.GeoLocation("-37.3159","81.1496");
		
		FakeUser.Address address = new FakeUser.Address("Bangalore","new road st",9090,"12926-3874",geolocation);
		
		FakeUser.Name name = new FakeUser.Name("Revathy","Verma");
		
		FakeUser user = new FakeUser("peter@gamil.com","Peter","peter123","7989560419",name,address);
		
		given().log().all()
		  .contentType(ContentType.JSON)
		  .body(user)
	   .when()
	      .post("/users")
	   .then().log().all()
	     .statusCode(201);
	      
		
	}

	@Test
public void CreateAFakeUserBuilderTest() {
		
		RestAssured.baseURI="https://fakestoreapi.com";
		
		Address.GeoLocation geolocation = new Address.GeoLocation.GeoLocationBuilder().lang("-37.3159")
				.longitude("81.1496").build();
		
		FakeUser.Address address = new FakeUser.Address.AddressBuilder()
				.city("Bangalore").street("new road st").number(9090).zipcode("12926-3874")
				.geolocation(geolocation).build();
				//Address("Bangalore","new road st",9090,"12926-3874",geolocation);
		
		FakeUser.Name name = new FakeUser.Name.NameBuilder()
				.firstname("Revathy").lastname("Verma").build();
				//("Revathy","Verma");
		
		FakeUser user = new FakeUser("peter@gamil.com","Peter","peter123","7989560419",name,address);
		
		given().log().all()
		  .contentType(ContentType.JSON)
		  .body(user)
	   .when()
	      .post("/users")
	   .then().log().all()
	     .statusCode(201);
	      
		
	}

}
