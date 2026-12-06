package deSerializationWithJsonArrayResponse;

import org.testng.Assert;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.restassured.RestAssured;
import io.restassured.response.Response;


public class GetAllProducts {
	
	public void GetAllProductsTest() {
		
       RestAssured.baseURI= "https://fakestoreapi.com";
		
		Response response = RestAssured.given()
		  .header("Authorization","Bearer YOUR_GOREST_TOKEN")
		.when()
		  .get("/products");
		
		response.prettyPrint();
		
       Assert.assertEquals(response.statusCode(), 200);
		
		// de-serialization : JSON Response to POJO
		 // Using jackson  --> ObjectMapper
		 
		 ObjectMapper mapper = new ObjectMapper();
		 
		 try {
			ProductLombok[] products =mapper.readValue(response.getBody().asString(),ProductLombok[].class);
			
			for(ProductLombok product : products ) {
				
				System.out.println("id :"+ product.getId());
				System.out.println("Title :"+ product.getTitle());
				System.out.println("Price :"+ product.getPrice());
				System.out.println("Image :"+ product.getImage());
				System.out.println("Description :"+ product.getDescription());
				System.out.println("Category :"+ product.getCategory());
				
				System.out.println("rate :"+ product.getRating().getRate());
				System.out.println("count :"+ product.getRating().getCount());
				
				System.out.println("-------------------------");
				
				
				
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
