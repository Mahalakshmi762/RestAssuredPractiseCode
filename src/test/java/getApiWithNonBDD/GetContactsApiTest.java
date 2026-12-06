package getApiWithNonBDD;

import java.util.List;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class GetContactsApiTest {

	@Test
	public void getContactsTest()
	{
		RestAssured.baseURI="https://thinking-tester-contact-list.herokuapp.com";
		
		RequestSpecification request= RestAssured.given();
		request.header("Authorization", "Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJfaWQiOiI2OTYyM2VkN2I5NTVhMDAwMTU5MDRhOWMiLCJpYXQiOjE3NzUzMjI3NDV9.igVLuXdSQ3exjdokP2Fm99H8pWI11Yjx441td9AfBcc");
		
		Response response = request.get("/contacts"); // here response is the object reference Variable
		
		int statusCode = response.statusCode();
		String statusLine =  response.statusLine();
		
		System.out.println("statusCode is"+ statusCode);
		System.out.println("statusLine is"+ statusLine);
		
		response.prettyPrint(); //To get response on the console 
		
		List<Header>headersList =response.headers().asList();
		System.out.println("Total number of Headers : "+headersList.size());
		
		for(Header e :headersList) {
			String Headername =e.getName();
			String HeaderValue = e.getValue();
			System.out.println(Headername + ":" + HeaderValue);
		}
		
		
	}
}
