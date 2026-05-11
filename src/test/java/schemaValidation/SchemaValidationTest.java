package schemaValidation;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import PUTAPIs.UserPOJO;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;


public class SchemaValidationTest {

	
	public static String generateEmailId()
	{
		String email="apiAutomation"+Math.random()+"@gmail.com";
		return email;
	}
	
	@Test
	public void createUser_Update_User_with_Lombok_Pojo()
	{
		RestAssured.baseURI="https://gorest.co.in";
		
		UserPOJO ups=new UserPOJO("Arushi", generateEmailId(), "female", "inactive");
	
		
//1. Create user request for schema Validation.
	given().log().all()  
		      .contentType(ContentType.JSON)
		          .header("Authorization","Bearer 18873814ac6e73e16ccd9afddac1545b831b7744cdf16197086a508f2f1b4996")		
		             .body(ups) 
                       .when()
                          .post("/public/v2/users/")
                             .then()
                                .assertThat().body(matchesJsonSchemaInClasspath("createUser.json"));
                             

}
}