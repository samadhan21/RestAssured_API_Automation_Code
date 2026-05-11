package specificationConcept;

import org.testng.annotations.Test;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import static io.restassured.RestAssured.*;

public class RequestSpecBuilderTest {
	
	
	public static RequestSpecification get_User_Request_Spec()
	{
	      RequestSpecification requestSpec=new RequestSpecBuilder()
		             .setBaseUri("https://gorest.co.in")
		                .addHeader("Authorization","Bearer 18873814ac6e73e16ccd9afddac1545b831b7744cdf16197086a508f2f1b4996")
		                   .setContentType(ContentType.JSON)
		                     .build();
	      
	      return requestSpec;
	}
	
	@Test
	public void getUserTest_with_Request_Spec()
	{
	      given().log().all()
	        .spec(get_User_Request_Spec())
	        .when()
	        .get("/public/v2/users/")
	          .then()
	          .assertThat().statusCode(200);
	
	}
	
	
	@Test
	public void getUser_Query_Param_with_Request_Spec()
	{
		given().log().all()
		  .queryParam("name", "Rep. Meena Marar")
		  .queryParam("status", "active")
		  .spec(get_User_Request_Spec())
		  .when()
		  .get("/public/v2/users")
		  .then().log().all()
          .assertThat().statusCode(200);
		
	}
	
	
	

}
