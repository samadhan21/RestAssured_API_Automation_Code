package PostAPIs;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import pojo.Credentials;

public class BookerAuthWithPOJOTest {
	
	// POJO class means stands for Plain Old Java Object.
	
		// Rules for Creating POJO class :
		
		  // 1. This class can never be the parent class or the child class or it can never extend any other class.
		  // 2. This class will be purely independent class.
		  // 3. POJO works or follow the principle of encapsulation.
		
		      // for an encapsulated class we should have these below things :
		         // a. It should have the private data members ( variables )
		         // b. it should have some parameterized constructors
		         // it should have some public methods or public getters and setters.
	
	
	@Test
	public void getBookingAuthAPITest_with_Json_String()
	{
		
		RestAssured.baseURI="https://restful-booker.herokuapp.com";
		
     Credentials cred=new Credentials("admin","password123");
		
		String tokenId=given().log().all()
							.contentType(ContentType.JSON)
							 .body(cred)
										 .when()
										   .post("/auth")
										      .then().log().all()
										        .assertThat()
										           .statusCode(200)
										             .extract() .path("token");
		
	       System.out.println("Token id is : "+tokenId);
		
}
	
}
