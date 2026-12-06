package jaywayjsonPathConcept;

import java.util.List;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.jayway.jsonpath.JsonPath;
import com.jayway.jsonpath.ReadContext;

import io.restassured.RestAssured;
import io.restassured.response.Response;


public class FakeProductsApi {
	
	@Test()
	public void FakeProductsApiTest() {
		
	       RestAssured.baseURI= "https://fakestoreapi.com";
			
			Response response = RestAssured.given()
			  .header("Authorization","Bearer YOUR_GOREST_TOKEN")
			.when()
			  .get("/products");
			
			response.prettyPrint();
			Assert.assertEquals(response.statusCode(), 200);
			
			String JsonResponse =response.getBody().asString();
			
			ReadContext ctx =JsonPath.parse(JsonResponse);
			List<Number> prices =ctx.read("$[?(@.price>50)].price");
			System.out.println("Total products where prices >50 :: "+prices.size());
			System.out.println(prices);
			
			System.out.println("---------------------------");
			
			List<Number> IDs =ctx.read("$[?(@.price>50)].id");
			System.out.println("Total IDs where prices >50 :: "+IDs.size());
			System.out.println(IDs);
			
            System.out.println("---------------------------");
			
			List<Number> rate =ctx.read("$[?(@.price>50)].rating.rate");
			System.out.println("Total Ratings of Products where prices >50 ::"+rate.size());
			System.out.println(rate);
			
    System.out.println("---------------------------");
			
    //Contains - /.*Value.*/i
			List<Number> Backpack_Prices =ctx.read("$[?(@.title=~/.*Backpack.*/i)].price");
			System.out.println("Total no.of backpacks ::"+Backpack_Prices.size());
			System.out.println("Backpack_Price"+Backpack_Prices);
			
System.out.println("---------------------------");
			
		    //Starts With - /^Value.*/i
		List<Number> category =ctx.read("$[?(@.title=~/^Rain Jacket.*/i)].category");
		System.out.println("Total no.of category :: "+category.size());
		System.out.println("category "+category);		
			
   System.out.println("---------------------------");
			
		    //Ends With - /.*Value$/i
		List<Number> TShirts =ctx.read("$[?(@.title=~/.*T-Shirts $/i)].price");
		System.out.println("Total no.of TShirts :: "+TShirts.size());
		System.out.println("TShirts_Price "+TShirts);
			
			
	}
	
	@Test()
	public void FakeProductsApiTest_WithJsonPathQuery() {
		
	       RestAssured.baseURI= "https://fakestoreapi.com";
			
			Response response = RestAssured.given()
			  .header("Authorization","Bearer YOUR_GOREST_TOKEN")
			.when()
			  .get("/products");
			
			response.prettyPrint();
			Assert.assertEquals(response.statusCode(), 200);
			
			String JsonResponse =response.getBody().asString();
			
			ReadContext ctx =JsonPath.parse(JsonResponse);
			
			//SIngle  Attribute 
			List<Map<Integer,Object>> allIds =ctx.read("$[*].id");
			System.out.println(allIds.size());
			System.out.println(allIds);
			
			System.out.println("----------------------");
			
			// TWO ATTRIBUTES
			//Fetch all the id's and title
			List<Map<Integer,Object>> Two_Attributes =ctx.read("$[*].['id','title']");
			System.out.println(Two_Attributes.size());
			System.out.println(Two_Attributes);
			
			for(Map<Integer,Object> e : Two_Attributes)
			{
				int id =(Integer)e.get("id");
				String title =(String)e.get("title");
				System.out.println(" id :"+id);
				System.out.println(" Title :"+title);
				
				System.out.println("----------------------");
			}
			System.out.println("----------------------");
			
			List<Number> rates =ctx.read("$[*].rating.rate");
			System.out.println(rates);
			
			System.out.println("----------------------");
			
			// Multiple Condition 
			//fetch id where category='jewelery' and price <50
			//$[?((@.category==='jewelery') && (@.price<50))].id
			
			
			
			
	
			
	}
}
