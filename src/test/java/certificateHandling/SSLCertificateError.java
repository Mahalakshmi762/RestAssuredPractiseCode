package certificateHandling;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.config.RestAssuredConfig;
import io.restassured.config.SSLConfig;

public class SSLCertificateError {
	
	@Test
	public void sslTest() {
		
		RestAssured.given().log().all()
	              .relaxedHTTPSValidation()
		    .when()
		      .get("https://untrusted-root.badssl.com/")
		    .then().log().all()
		      .statusCode(200);
		
	}
	
	@Test
	public void SslHandleWithConfigTest() {
		
		RestAssured.config = RestAssuredConfig.config()
				.sslConfig(SSLConfig.sslConfig().relaxedHTTPSValidation());
		
		RestAssured.given().log().all()
        .relaxedHTTPSValidation()
           .when()
               .get("https://untrusted-root.badssl.com/")
               .then().log().all()
               .statusCode(200);

		
	}

}
