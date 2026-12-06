package postApiWithDiffBody;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

import java.io.File;

import org.testng.annotations.Test;

public class PostApiWithDiffContentTypes {
	
@Test	
public void plainTextTest() {
	
	RestAssured.baseURI="https://postman-echo.com";
	String text ="That is Mahalakshmi";
	
	given().log().all()
	  .contentType(ContentType.TEXT) // if u don't want to add .header for content type u can simply use this
	  .body(text)
	.when()
	  .post("/post")
	.then().log().all()
	  .assertThat()
	   .statusCode(200);
	
}
@Test	
public void BodywithJSTest() {
	
	RestAssured.baseURI="https://postman-echo.com";
	String payload ="<script>\r\n"
			+ "    function clickButton() {\r\n"
			+ "        let s = document.createElement(\"script\");\r\n"
			+ "    s.src = \"demo_jsonp.php\";\r\n"
			+ "    document.body.appendChild(s);\r\n"
			+ "}\r\n"
			+ "</script>";
	
	given().log().all()
	  .contentType("application/javascript;charset=utf-8")  
	  .body(payload)
	.when()
	  .post("/post")
	.then().log().all()
	  .assertThat()
	   .statusCode(200);
	
  }
@Test	
public void BodywithHTMLTest() {
	
	RestAssured.baseURI="https://postman-echo.com";
	String payload ="<html>\r\n"
			+ "    <body>\r\n"
			+ "        <h2>Click the Button.</h2>\r\n"
			+ "        <p>A script tag with a src attribute is created and placed in the document.</p>\r\n"
			+ "        <p>The PHP file returns a call to a function with the JSON object as a parameter.</p>\r\n"
			+ "    </body>\r\n"
			+ "</html>";
	
	given().log().all()
	  .contentType(ContentType.HTML)  
	  .body(payload)
	.when()
	  .post("/post")
	.then().log().all()
	  .assertThat()
	   .statusCode(200);
	
  }
@Test	
public void BodywithXMLTest() {
	
	RestAssured.baseURI="https://postman-echo.com";
	String payload ="<?xml version=\"1.0\" encoding=\"UTF-8\"?>\r\n"
			+ "<UserProfile>\r\n"
			+ "    <User id=\"101\">\r\n"
			+ "        <Name>Rohith</Name>\r\n"
			+ "        <Status>Active</Status>\r\n"
			+ "        <ImageSource>user.jpg</ImageSource>\r\n"
			+ "    </User>\r\n"
			+ "</UserProfile>\r\n"
			+ "<!-- Note: Every tag is custom and must be closed -->";
	
	given().log().all()
	  .contentType("application/xml;charset=utf-8")  
	  .body(payload)
	.when()
	  .post("/post")
	.then().log().all()
	  .assertThat()
	   .statusCode(200);
	
   }
@Test	
public void BodywithFormDataMultiPartTest() {
	
	RestAssured.baseURI="https://postman-echo.com";
	
	
	given().log().all()
	  .contentType(ContentType.MULTIPART)
	  .multiPart("Name","Maheshwar")
	  .multiPart("Age", 30)
	  .multiPart("Dockerdoc",new File("./src/test/resource/Docker_Flow.docx")) //u can add many type of files here like profile picture,cover letter etc..
	.when()
	  .post("/post")
	.then().log().all()
	  .assertThat()
	   .statusCode(200);
	
   }

@Test	
public void BodywithSingleImagePngFile() {
	
	RestAssured.baseURI="https://postman-echo.com";
	
	
	given().log().all()
	  .contentType("image/png; charset=ISO-8859-1")
	  .body(new File("./src/test/resource/Treepic.png"))
   .when()
	  .post("/post")
   .then().log().all()
	  .assertThat()
	   .statusCode(200);
	
   }

}
