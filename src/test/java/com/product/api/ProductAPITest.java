package com.product.api;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import pojo.ProductPOJO;
import pojo.ProductPOJOLombok;

public class ProductAPITest {

	@Test
	public void getAllProductsAPITest_with_POJO() {

		RestAssured.baseURI = "https://fakestoreapi.com";

		Response res = given().log().all().when().get("/products");

		ObjectMapper obj = new ObjectMapper();

		try {
			ProductPOJO product[] = obj.readValue(res.asString(), ProductPOJO[].class); // deserilzation

			for (ProductPOJO p : product) {
				System.out.println("Ids are : " + p.getId());

				System.out.println("---------------------------");

				System.out.println("Title is : " + p.getTitle());

				System.out.println("---------------------------");

				System.out.println("Description is: " + p.getDescription());

				System.out.println("---------------------------");

				System.out.println("Price is : " + p.getPrice());

				System.out.println("---------------------------");

				System.out.println("Category is : " + p.getCategory());

				System.out.println("---------------------------");

				System.out.println("Image is : " + p.getImage());

				System.out.println("---------------------------");

				System.out.println("Rating rate is : " + p.getRating().getRate());

				System.out.println("---------------------------");

				System.out.println("Rating count is : " + p.getRating().getCount());

			}

		} catch (JsonMappingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (JsonProcessingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	@Test
	public void getAllProductsAPITest_with_Lombok_POJO() {

		RestAssured.baseURI = "https://fakestoreapi.com";

		Response res = given().log().all().when().get("/products");

		ObjectMapper obj = new ObjectMapper();

		try {
			ProductPOJOLombok product[] = obj.readValue(res.asString(), ProductPOJOLombok[].class); // deserilzation

			for (ProductPOJOLombok p : product) {
				
				System.out.println("Ids are : " + p.getId());

				System.out.println("---------------------------");

				System.out.println("Title is : " + p.getTitle());

				System.out.println("---------------------------");

				System.out.println("Description is: " + p.getDescription());

				System.out.println("---------------------------");

				System.out.println("Price is : " + p.getPrice());

				System.out.println("---------------------------");

				System.out.println("Category is : " + p.getCategory());

				System.out.println("---------------------------");

				System.out.println("Image is : " + p.getImage());

				System.out.println("---------------------------");

				System.out.println("Rating rate is : " + p.getRating().getRate());

				System.out.println("---------------------------");

				System.out.println("Rating count is : " + p.getRating().getCount());

			}

		} catch (JsonMappingException e) {
			e.printStackTrace();
		} catch (JsonProcessingException e) {
			e.printStackTrace();
		}

	}

}