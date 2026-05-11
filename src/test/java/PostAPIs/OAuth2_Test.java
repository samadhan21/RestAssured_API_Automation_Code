package PostAPIs;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class OAuth2_Test {
	
	@Test
	public void getFilghtDetails_API_Chaining()
	
	{
				RestAssured.baseURI="https://test.api.amadeus.com";	
				
		String AuthToken=	given().log().all()
				.contentType(ContentType.URLENC)
				.formParam("grant_type", "client_credentials")
				.formParam("client_id", "WjL5G9zhjMgHAcBhpYnn3ydF2TA3rkYM")
				.formParam("client_secret", "d26k2zUWAEcAs1gH")
				.when()
				.post("/v1/security/oauth2/token")
				.then().log().all()
				.assertThat().statusCode(200)
				.extract().path("access_token");
		
		System.out.println("OAuthToken is :"+AuthToken);
		
		//ftech flight details
		
		 given().log().all()
	       .header("Authorization","Bearer "+AuthToken)
	         .queryParam("origin","PAR")
	           .queryParam("maxPrice",200)
	             .when()
	               .get("/v1/shopping/flight-destinations")
                    .then().log().all()
                       .assertThat().statusCode(200);
//                         .and()
//                           .body("data[0].price.total", equalTo("102.68"));
		
		
	}

}
