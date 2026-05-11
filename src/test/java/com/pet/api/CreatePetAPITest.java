package com.pet.api;

import static io.restassured.RestAssured.given;

import java.util.ArrayList;
import java.util.List;

import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.pet.api.PetLombok.Category;
import com.pet.api.PetLombok.Tag;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class CreatePetAPITest {
	
	
	@Test
	public void createPetTest_with_Lombok_POJO()
	{
		
		Category c=new Category(23,"Animal");
		List<String> photo=new ArrayList<String>();
		photo.add("https://www.dog.com");
		photo.add("https://www.dog1.com");
		
		
		Tag t1=new Tag(1, "pop");
		Tag t2=new Tag(2,"push");
		List<Tag> tagList=new ArrayList<Tag>();
		tagList.add(t1);
		tagList.add(t2);
		
		PetLombok pt=new PetLombok(111, c, "doggiee", photo, tagList, "available");
		
		
		RestAssured.baseURI="https://petstore.swagger.io";
		
		Response res=given().log().all()
		  .contentType(ContentType.JSON)
		      .body(pt)  // serealization
		      .when()
		        .post("/v2/pet");
		
	System.out.println("The resposne date is : "+res.prettyPrint());	
		
// 2. fetch the deatils with deserilzation.
	
	ObjectMapper obj=new ObjectMapper();
	
	try {
		PetLombok petResponse= obj.readValue(res.asString(), PetLombok.class);
	
	System.out.println(petResponse.getId());
	System.out.println(petResponse.getName());
	System.out.println(petResponse.getStatus());
	
	System.out.println("-----------------------------");
	
	System.out.println(petResponse.getCategory().getName());
	System.out.println(petResponse.getCategory().getId());
	
	System.out.println("----------------------------");
	
	System.out.println(petResponse.getPhotoUrls());
	
	System.out.println("---------------------------");
	
	System.out.println(petResponse.getTags().get(0).getId());
	System.out.println(petResponse.getTags().get(0).getName());
	
	System.out.println("-------------------------------");

	System.out.println(petResponse.getTags().get(1).getId());
	System.out.println(petResponse.getTags().get(1).getName());
	
	System.out.println("---------------------");
	
	System.out.println(petResponse.getStatus());
	
	
	
	} catch (JsonProcessingException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
		
		
	}

	@Test
	public void createPetTest_with_Lombok_POJO_With_Builder()
	{
		
		Category c=new Category(23,"Animal");
		List<String> photo=new ArrayList<String>();
		photo.add("https://www.dog.com");
		photo.add("https://www.dog1.com");
		
		
		Tag t1=new Tag(1, "pop");
		Tag t2=new Tag(2,"push");
		List<Tag> tagList=new ArrayList<Tag>();
		tagList.add(t1);
		tagList.add(t2);
		
		PetLombok pt=new PetLombok.PetLombokBuilder()
		               .name("cattiii")
		               .id(112)
		                .photoUrls(photo)
		                .tags(tagList)
		                .status("available")
		                .category(c)
		                .build();
		        
		
		//PetLombok pt=new PetLombok(111, c, "doggiee", photo, tagList, "available");
		
		
		RestAssured.baseURI="https://petstore.swagger.io";
		
		Response res=given().log().all()
		  .contentType(ContentType.JSON)
		      .body(pt)  // serealization
		      .when()
		        .post("/v2/pet");
		
	System.out.println("The resposne date is : "+res.prettyPrint());	
		
// 2. fetch the deatils with deserilzation.
	
	ObjectMapper obj=new ObjectMapper();
	
	try {
		PetLombok petResponse= obj.readValue(res.asString(), PetLombok.class);
	
	System.out.println(petResponse.getId());
	System.out.println(petResponse.getName());
	System.out.println(petResponse.getStatus());
	
	System.out.println("-----------------------------");
	
	System.out.println(petResponse.getCategory().getName());
	System.out.println(petResponse.getCategory().getId());
	
	System.out.println("----------------------------");
	
	System.out.println(petResponse.getPhotoUrls());
	
	System.out.println("---------------------------");
	
	System.out.println(petResponse.getTags().get(0).getId());
	System.out.println(petResponse.getTags().get(0).getName());
	
	System.out.println("-------------------------------");

	System.out.println(petResponse.getTags().get(1).getId());
	System.out.println(petResponse.getTags().get(1).getName());
	
	System.out.println("---------------------");
	
	System.out.println(petResponse.getStatus());
	
	
	
	} catch (JsonProcessingException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
		
		
	}
	
}
