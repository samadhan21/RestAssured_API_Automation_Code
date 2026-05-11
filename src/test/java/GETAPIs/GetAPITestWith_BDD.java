package GETAPIs;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.notNullValue;

import java.util.List;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class GetAPITestWith_BDD {
	
	
	@Test
	public void getAllUserFromFakeStore()
	{
		//https://fakestoreapi.com
		
		given()
		  .when().get("https://fakestoreapi.com/users")
		    .then()
		      .assertThat().statusCode(200)
	         	.and()
		         .assertThat().contentType(ContentType.JSON)
		           .header("server", "cloudflare");
		
	}
	
	
	@Test
	public void getAllProductFromFakeStore()
	{
		 RestAssured.baseURI="https://fakestoreapi.com";
		
		given().log().all()   
		  .when().get("/products")  // end point
		     .then().log().all()
		       .assertThat().statusCode(200)
	         	 .and()
		           .assertThat().headers("Content-Type","application/json; charset=utf-8")
		             .header("Transfer-Encoding", "chunked");
		
	}
	
	@Test
	public void getAllProducts_Matchers_Library()
	{
		 RestAssured.baseURI="https://fakestoreapi.com";
		
		given().log().all()   
		  .when().get("/products")  // end point
		    .then().log().all()
		      .assertThat().statusCode(200)
	         	.and()
		         .assertThat().headers("Content-Type","application/json; charset=utf-8")
		           .body("$.size()", equalTo(20))
		             .and()
		                .body("id", is(notNullValue()))
                          .and()
                            .body("title", hasItem("Mens Cotton Jacket"));
		
	}
	
	@Test
	public void getAllUserTest() {
		
		RestAssured.baseURI="https://gorest.co.in";
		
		given().log().all()
		.header("Authorization","Bearer 18873814ac6e73e16ccd9afddac1545b831b7744cdf16197086a508f2f1b4996")
		.when().get("/public/v2/users")
		.then().log().all()
		.assertThat().statusCode(200)
		.and()
		.contentType(ContentType.JSON)
		.and()
		.body("$.size()", equalTo(10));
		
	}
	
	@Test
	public void getAllProductFromFakeStore_QueryParam()
	{
		 RestAssured.baseURI="https://fakestoreapi.com";
		
		given().log().all()
		.queryParam("limit", 5)
		  .when().get("/products")  // end point
		     .then().log().all()
		       .assertThat().statusCode(200)
	         	 .and()
		           .body("$.size()", equalTo(5));
	}
	
	@Test
	public void getAllProducts_with_ExtarctBodyResponse()
	{
		 RestAssured.baseURI="https://fakestoreapi.com";
		
		Response res= given().log().all()
					   .queryParam("limit", 5)
					     .when()
					        .get("/products") ; // end point
		
		res.prettyPrint();
		
		JsonPath js=res.jsonPath();
		int productID= js.getInt("[0].id");
		System.out.println("Product id is : "+productID);
		
		String firstProductTile=js.getString("[0].title");
		System.out.println("first ProductTile :"+firstProductTile);
		
		float firstProuctrate	=js.getFloat("[0].rating.rate");
		System.out.println("firstProuctrate is="+firstProuctrate);
	
	}
	
	@Test
	public void getAllProducts_with_ExtarctBodyResponse_JsonArray()
	{
		 RestAssured.baseURI="https://fakestoreapi.com";
		
		Response res= given().log().all()
					   .queryParam("limit", 5)
					     .when()
					        .get("/products") ; // end point
		
		res.prettyPrint();
		
		JsonPath js=res.jsonPath();
		
		List<Integer>listIds=js.getList("id");
		
		List<String>listTile=js.getList("title");
		
		List<Float>listRatingRate=js.getList("rating.rate");
		
		List<Integer>listRatingCount=js.getList("rating.count");
		
		System.out.println("All ids are : "+listIds);
		System.out.println("All titles are : "+listTile);
		
		System.out.println("List of Rating rate: "+listRatingRate);
		
		System.out.println("List of Rating Count: "+listRatingCount);
		
		for(int i=0; i<listIds.size(); i++)
		{
			
			int id=listIds.get(i);
			String title=listTile.get(i);
			Float rate=listRatingRate.get(i);
			int count=listRatingCount.get(i);
			
		System.out.println(id + ":: " +title+ ":: "+rate+ "::" +count);	
		}
		
	}
	
	@Test
	public void get_Single_UserTest_ExtractBody_JsonObject()
	
	{
        RestAssured.baseURI="https://gorest.co.in";
		
		Response res=given().log().all()
		.header("Authorization","Bearer 5eacf1500a6f560ce889fce62cb41c691cb38ed175df154db2310d1663f856e1")
		.when()
		.get("/public/v2/users/8370625");
		
		
		res.prettyPrint();
		
		JsonPath js=res.jsonPath();
		
		System.out.println(js.getString("name"));
		System.out.println(js.getString("email"));
		System.out.println(js.getInt("id"));
		
	}
	
	// Let us see the direct extraction way to extra the body data :
	
	@Test
	public void get_Single_UserTest_ExtractBody_JsonObject_DirectExtarctMethod()
	
	{
		RestAssured.baseURI="https://gorest.co.in";
//		
//		int userId=given().log().all()
//		.header("Authorization","Bearer 5eacf1500a6f560ce889fce62cb41c691cb38ed175df154db2310d1663f856e1")
//		.when()
//		.get("/public/v2/users/8370625")
//		.then().log().all()
//		.extract().path("id");
//		
//		System.out.println("Id is : "+userId);
		
		
// ******************Another Way to extract the response body*************	
		
		
		Response res=given().log().all()
				.header("Authorization","Bearer 5eacf1500a6f560ce889fce62cb41c691cb38ed175df154db2310d1663f856e1")
				.when()
				.get("/public/v2/users/8370625")
				.then().log().all()
				.extract().response();
		
	
			int userId=res.path("id");
			String name=res.path("name");
			
			System.out.println("Id is : "+userId + ": " +"name is : "+name);
		
	}
	
	@Test
	public void get_Single_UserDetails_PathPrameter() {
		
		RestAssured.baseURI="https://gorest.co.in";
		
		Response res=given().log().all()
				.pathParam("id", 8370600)
				.header("Authorization","Bearer 18873814ac6e73e16ccd9afddac1545b831b7744cdf16197086a508f2f1b4996")
				.when()
				.get("/public/v2/users/{id}");
		
		       res.prettyPrint();
		
	}
	
	// ********************** Set to Data to Be provided for the resp0nse fetching*****************
	
	
		@DataProvider
		public Object[][] supplyUserData()
		{
			
			Object obj[][]=new Object[3][2];
			
			obj[0][0]=8370596;
			obj[0][1]="Ashok Shah";
			
			obj[1][0]=8370590;
			obj[1][1]="Sanka Ahuja";
			
			obj[2][0]=8370589;
			obj[2][1]="Ekaaksh Sethi";
			
			return obj;
			
		}
		
		@Test(dataProvider ="supplyUserData")
		public void get_Single_UserDetails_Path_Params_With_DataProvider(int userId, String name)
		{
			RestAssured.baseURI="https://gorest.co.in";
			
		    given().log().all()
			.header("Authorization","Bearer 18873814ac6e73e16ccd9afddac1545b831b7744cdf16197086a508f2f1b4996")
			.pathParam("id",userId)
			.when()
			.get("/public/v2/users/{id}")
			.then()
			.assertThat()
			.statusCode(200)
			.and()
			.assertThat()
			.body("id", equalTo(userId))
			.and()
			.body("name", equalTo(name));
			
		
	}
	
	

	
}
