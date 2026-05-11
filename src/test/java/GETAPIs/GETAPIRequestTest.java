package GETAPIs;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class GETAPIRequestTest {
	
	@Test
	public void getAllUserAPITest()
	{
	
		RestAssured.baseURI="https://fakestoreapi.com";
		
		RequestSpecification request= RestAssured.given();
		Response res= request.get("/users");
		
		// status code
		
		int responseCode = res.statusCode();
		System.out.println("response Code is :"+responseCode);
		
		// Assertions
		
		Assert.assertEquals(responseCode,200);
		
		// status Message
		
		String message=res.statusLine();
		System.out.println("Response message is: "+message);
		
		//response body
		
//		res.prettyPrint();
		
		//OR
		
		System.out.println(res.asString());
		
		//Fetch the specific headers
		String headerValue= res.header("Content-Type");
		System.out.println("headers value :"+headerValue);
		
		//Fetching the entire Response Headers
		
		Headers he=res.headers();
		
		System.out.println("Headers :"+he);
		
		// fetch all the entire response headers => length way 
		
		List<Header>listheaders=res.headers().asList();
		System.out.println("list of herader is :"+listheaders.size());
		
		for(Header h : listheaders)
		{
			System.out.println(h.getName() + ":: "+h.getValue());
			
		}
		
	}
	 

}
 