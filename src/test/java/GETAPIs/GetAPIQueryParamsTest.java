package GETAPIs;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class GetAPIQueryParamsTest {

	RequestSpecification request;

	@BeforeTest
	public void commonGetWeatherAPIData() {
		
		RestAssured.baseURI = "http://api.weatherapi.com";

		request = RestAssured.given().log().all();

		request.headers("key", "131b79df86c5487a9cf121754251308");

	}

	@Test
	public void getWeatherInfoUsingQueryParam() {

		// Adding the Query Params :

		request.queryParam("q", "London");
		request.queryParam("aqi", "no");

		Response res = request.get("/v1/current.json");

		// Status code :

		System.out.println(res.statusCode());

		// Status Message :

		System.out.println(res.statusLine());

		// Fetching the entire response body :

		res.prettyPrint();

		// Fetching the response headers :

		String resHeader = res.header("Transfer-Encoding");

		System.out.println("Res Header is : " + resHeader);

		// Fetching the entire response headers :

		Headers he = res.headers();

		System.out.println("All Response Headers are : " + he);

	}

	@Test
	public void getWeatherInfoUsing_Hash_Map_QueryParam() {

		// Adding the Query Params :

//		request.queryParam("q","London");
//		request.queryParam("aqi","no");

		Map<String, String> queryMap = new HashMap<String, String>();
		queryMap.put("q", "London");
		queryMap.put("aqi", "yes");

		request.queryParams(queryMap);

		Response res = request.get("/v1/current.json");

		// Status code :

		System.out.println(res.statusCode());

		// Status Message :

		System.out.println(res.statusLine());

		// Fetching the entire response body :

		res.prettyPrint();

		// Fetching the response headers :

		String resHeader = res.header("Transfer-Encoding");

		System.out.println("Res Header is : " + resHeader);

		// Fetching the entire response headers :

		Headers he = res.headers();

		System.out.println("All Response Headers are : " + he);

	}

}
