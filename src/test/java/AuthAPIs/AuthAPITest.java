package AuthAPIs;

import static io.restassured.RestAssured.given;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class AuthAPITest {
	
	
	@BeforeTest
	public void generateAllureReport()
	{
		RestAssured.filters(new AllureRestAssured());
	}
	


	@Test
	public void jwtAuthWithJsonBody()
	{
		RestAssured.baseURI="https://fakestoreapi.com";
		
		String text="{\r\n"
				+ "    \"username\": \"mor_2314\",\r\n"
				+ "    \"password\": \"83r5^_\"\r\n"
				+ "}";
		
		String token=given().log().all()
		  .contentType(ContentType.JSON)
		    .body(text)
		      .when()
		         .post("/auth/login")
		            .then().extract().path("token");
		
		
		System.out.println("JWT token is : "+token);
		
		String jwt[]=token.split("\\.");
		
		System.out.println("header is :  "+jwt[0]);
		System.out.println("payload is : "+jwt[1]);
		System.out.println("signature is : "+jwt[2]);
	
	}
	
	@Test
	public void basicAuth_API_Test()
	{
		
		RestAssured.baseURI="https://the-internet.herokuapp.com";
		
		Response res=given().log().all()
		     .auth().basic("admin", "admin")
		        .when()
		          .get("/basic_auth");
		
		
		res.prettyPrint();
	}
	
	@Test
	public void preemptiveAuth_API_Test()
	{
		
		RestAssured.baseURI="https://the-internet.herokuapp.com";
		
		Response res=given().log().all()
		     .auth().preemptive().basic("admin","admin")
		        .when()
		          .get("/basic_auth");
		
		
		res.prettyPrint();
	}
	
	@Test
	public void digestAuth_API_Test()
	{
		
		RestAssured.baseURI="https://the-internet.herokuapp.com";
		
		Response res=given().log().all()
		     .auth().digest("admin","admin")
		        .when()
		          .get("/basic_auth");
		
		
		res.prettyPrint();
	}
	
	
	


}
