package PostAPIs;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.io.File;

public class BookerAuth_Test {
	
	
	// How to pass the body data and from where all we can create the body data.

	@Test
	public void getBookingAuthAPITest_with_Json_String()
	
	{
			RestAssured.baseURI="https://restful-booker.herokuapp.com";
			
		String tokenId=given().log().all()
					.body("{\r\n"
							+ "    \"username\": \"admin\",\r\n"
							+ "    \"password\": \"password123\"\r\n"
							+ "}")
					.contentType(ContentType.JSON)
					.when()
					.post("/auth")
					.then().log().all()
					.assertThat().statusCode(200)
					.extract().path("token");
		
		System.out.println("token is :"+tokenId);
	}
	
	@Test
	public void getBookingAuthAPITest_with_Json_File()
	
	{
			RestAssured.baseURI="https://restful-booker.herokuapp.com";
			
			File fi= new File("D:\\RestAssured_Pro\\RestAssuerd_Master\\src\\test\\resources\\data\\basicAuth.json");
			
		String tokenId=given().log().all()
					.body(fi)
					.contentType(ContentType.JSON)
					.when()
					.post("/auth")
					.then().log().all()
					.assertThat().statusCode(200)
					.extract().path("token");
		
		System.out.println("token is :"+tokenId);
	}
	
	@Test
	public void addUserTestChaining_Concept() {
		
        RestAssured.baseURI="https://gorest.co.in";
		
		File fi=new File("D:\\RestAssured_Pro\\RestAssuerd_Master\\src\\test\\resources\\data\\addUser.json");
		
  //1. Create user request		
	int userId=	given().log().all()  
		      .contentType(ContentType.JSON)
		          .header("Authorization","Bearer 18873814ac6e73e16ccd9afddac1545b831b7744cdf16197086a508f2f1b4996 ")		
		             .body(fi)
                       .when()
                          .post("/public/v2/users/")
                             .then().log().all()
                               .assertThat()
                                  .statusCode(201)
                                    .and()
                                      .body("name",equalTo("Samadhan"))
                                        .extract().path("id");
                                       
     System.out.println("User id is : "+userId);   
     
     
     
     //. Get or Fetch the User request;
     
		//RestAssured.baseURI="https://gorest.co.in";

		
		given().log().all()  
	      .contentType(ContentType.JSON)
	          .header("Authorization","Bearer 18873814ac6e73e16ccd9afddac1545b831b7744cdf16197086a508f2f1b4996")		
	             .when()
                 .get("/public/v2/users/"+userId)
                    .then().log().all()
                      .assertThat().statusCode(200)
                        .and()
                           .body("id", equalTo(userId));
		
	}
		
	}


