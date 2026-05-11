 package jsonPathValidator_Test;

import static io.restassured.RestAssured.given;

import java.util.List;

import org.testng.annotations.Test;

import com.jayway.jsonpath.JsonPath;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class JsonPath_Test {
	
	@Test
	public void getAllProductsTest() {
		
		RestAssured.baseURI="https://fakestoreapi.com";
		
		Response res= given().log().all()
		.when()
		.get("/products");
		
		res.prettyPrint();
		
		// 1. Fetch all the Ids from the Json Response;
              
	List<Integer>listId=	JsonPath.read(res.asString(),"$..id");
	
	System.out.println(listId);
		
	// 2. Fetch all the Rate list from the Json Response.
	
	List<Float>rateList= JsonPath.read(res.asString(),"$..[?(@.rate>3)].rate");
	
System.out.println("*****************Rate List*********************");	
	
	for(int i=0; i<rateList.size(); i++)
	{
		
		System.out.println(rateList.get(i));
		
	}
	System.out.println("*****************Title and Category List*********************");	

	
	// Give Title and category of all those products whose price > 100:
	
	List<String> titleCategoryList=JsonPath.read(res.asString(), "$..[?(@.price>100)].[\"title\",\"category\"]");
	
	
	System.out.println(titleCategoryList);

	System.out.println("******Title and Price List*******");
	
// Fetch the title and price for category = Jewelery 
	
		List<Object> titlePriceList=JsonPath.read(res.asString(),"$..[?(@.category=='jewelery')].[\"title\",\"price\"]");
		
		System.out.println(titlePriceList);
		
	System.out.println("***********Title and Id list**************");
	
	// Give us all those title and ids of products whose rate is in between 2 and 4 and category is of electronics.
		
	List<Object> titleIdList = JsonPath.read(res.asString(),"$..[?(@.category=='electronics' && @.rating.rate>=2 && @.rating.rate<=4)].[\"title\",\"id\"]");
		
		System.out.println(titleIdList);
		
		
	}

}
