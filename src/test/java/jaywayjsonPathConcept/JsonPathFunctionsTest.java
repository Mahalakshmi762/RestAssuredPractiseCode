package jaywayjsonPathConcept;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.jayway.jsonpath.JsonPath;
import com.jayway.jsonpath.ReadContext;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class JsonPathFunctionsTest {

	@Test
	public void JsonPathFunctions() {
		
		RestAssured.baseURI= "https://fakestoreapi.com";
		
		Response response = RestAssured.given()
		  .header("Authorization","Bearer YOUR_GOREST_TOKEN")
		.when()
		  .get("/products");
		
		response.prettyPrint();
		Assert.assertEquals(response.statusCode(), 200);
		
		String JsonResponse =response.getBody().asString();
		
		ReadContext ctx =JsonPath.parse(JsonResponse);
		
		double min_price =ctx.read("min($[*].price)");
		System.out.println(min_price);
		
		double max_price =ctx.read("max($[*].price)");
		System.out.println(max_price);
		
		double avg_price =ctx.read("avg($[*].price)");
		System.out.println(avg_price);
		
		//length of the array 
		int length =ctx.read("length($)");
		System.out.println(length);
	}
}
