package specificationConcept;

import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.ResponseSpecification;
import static org.hamcrest.Matchers.*;

public class ResponseSpecBuilderTest {
	
	
	public static ResponseSpecification getUser_Test_200_Ok()
	{
		
		ResponseSpecification responseSpec=new ResponseSpecBuilder()
		     .expectContentType(ContentType.JSON)
		       .expectStatusCode(200)
		         .expectHeader("server","cloudflare")
		           .build();
		
		return responseSpec;
	}
	
	public static ResponseSpecification getUser_Test_401_Auth_Failed()
	{
		
		ResponseSpecification responseSpec=new ResponseSpecBuilder()
	 
										       .expectStatusCode(401)
										         .expectHeader("server","cloudflare")
										           .build();
			
			return responseSpec;
		
	}
	
	public static ResponseSpecification getUser_Test_200_Ok_With_Body()
	{
		
		ResponseSpecification responseSpec=new ResponseSpecBuilder()  
		     .expectContentType(ContentType.JSON)
		     .expectStatusCode(200)
		     .expectHeader("server","cloudflare")
		     .expectBody("$.size()",equalTo(10))
		     .build();
		return responseSpec;
		
	}
	
	
	
	@Test
	public void get_User_Response_200_Ok_Test()
	{
		RestAssured.baseURI = "https://gorest.co.in";
		
		given().log().all()
		.header("Authorization","Bearer 18873814ac6e73e16ccd9afddac1545b831b7744cdf16197086a508f2f1b4996")
		.when()
		.get("/public/v2/users/")
		.then().log().all()
		  .spec(getUser_Test_200_Ok());
	
	}
	
	@Test
	public void get_User_Response_401_AuthFailed_Test()
	{
		RestAssured.baseURI = "https://gorest.co.in";
		
		given().log().all()
		.header("Authorization","Bearer cf1500a6f560ce889fce62cb41c691cb38ed175df154db2310d1663f856e1")
		.when()
		.get("/public/v2/users/")
		.then().log().all()
		  .spec(getUser_Test_401_Auth_Failed());
	
	}
	
	
	@Test
	public void get_User_Response_200_Ok_With_Body_Test()
	{
		RestAssured.baseURI = "https://gorest.co.in";
		
		given().log().all()
		.header("Authorization","Bearer 18873814ac6e73e16ccd9afddac1545b831b7744cdf16197086a508f2f1b4996")
		.when()
		.get("/public/v2/users/")
		.then().log().all()
		  .spec(getUser_Test_200_Ok_With_Body());
	
	}
	
	

}
