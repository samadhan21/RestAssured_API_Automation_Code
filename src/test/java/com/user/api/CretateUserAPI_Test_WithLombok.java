package com.user.api;

import static io.restassured.RestAssured.given;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class CretateUserAPI_Test_WithLombok {
	
	public static String generateEmailId()
	{
		String email="apiAutomation"+Math.random()+"@gmail.com";
		return email;
	}
	
	@Test
	public void createUser_with_Lombok_Pojo()
	{
		RestAssured.baseURI="https://gorest.co.in";
		
		UserPojo up=new UserPojo("Samadhan",generateEmailId() ,"male","inactive");
		
//1. Create user request--> doing serealization	
	Response res=given().log().all()  
		      .contentType(ContentType.JSON)
		          .header("Authorization","Bearer 18873814ac6e73e16ccd9afddac1545b831b7744cdf16197086a508f2f1b4996")		
		             .body(up)  // serealization
                       .when()
                          .post("/public/v2/users/");
	
	res.prettyPrint();
	
	int Userid=res.path("id");
	System.out.println("userId :"+Userid);
	
	// Fetch the user id
	
	Response getResponse =given().log().all()
						.contentType(ContentType.JSON)
					    .header("Authorization","Bearer 18873814ac6e73e16ccd9afddac1545b831b7744cdf16197086a508f2f1b4996")		
					     .when()
					     .get("/public/v2/users/"+Userid);
	
	         ObjectMapper obj = new ObjectMapper();
	
		try {
			
			UserPojo userResponse=obj.readValue(getResponse.asString(), UserPojo.class);
			
		System.out.println(userResponse.getId()+" "+userResponse.getName()+" "+userResponse.getStatus());
		
	     // Validations are taking place : Checking the Request data is equal to response data or not.
			Assert.assertEquals(up.getEmail(), userResponse.getEmail());
			Assert.assertEquals(up.getGender(), userResponse.getGender());
			
			
			
			
		} catch (JsonMappingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (JsonProcessingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	

}
	
}
