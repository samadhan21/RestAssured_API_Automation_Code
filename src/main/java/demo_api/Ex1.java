package demo_api;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static org.hamcrest.Matchers.*;

import static io.restassured.RestAssured.*;

public class Ex1 {
	
	@Test
	public void getData() {
		
		RestAssured.baseURI="https://gorest.co.in";
		
		given().log().all()
          .header("Authorization","Bearer 18873814ac6e73e16ccd9afddac1545b831b7744cdf16197086a508f2f1b4996")
		    .when()
		       .get("/public/v2/users")
		       .then().log().all()
		       .assertThat().statusCode(200)
		       .contentType(ContentType.JSON)
		        .and()
		        .body("$.size()", equalTo(10));
		       
		       
		
	}

}
