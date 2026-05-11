package specificationConcept;

import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class ReqResSpecTest {
	
	
	
	public static RequestSpecification get_User_Request_Spec()
	{
	      RequestSpecification requestSpec=new RequestSpecBuilder()
		             .setBaseUri("https://gorest.co.in")
		                .addHeader("Authorization","Bearer 18873814ac6e73e16ccd9afddac1545b831b7744cdf16197086a508f2f1b4996")
		                   .setContentType(ContentType.JSON)
		                     .build();
	      
	      return requestSpec;
	}
	
	
	public static ResponseSpecification getUser_Test_200_Ok_With_Body()
	{
		
		ResponseSpecification responseSpec=new ResponseSpecBuilder()  
		     .expectContentType(ContentType.JSON)
		     .expectStatusCode(200)
		     .expectHeader("server","cloudflare")
		     .expectBody("$.size()",equalTo(10))
		     .build();
		return responseSpec;
		
	}
	
	@Test
	public void getUser_with_Req_Res_Spec_Test()
	{
		given().log().all()
		.spec(get_User_Request_Spec())
		.when()
		.get("/public/v2/users/")
		.then().log().headers()
		.spec(getUser_Test_200_Ok_With_Body());
		
		
	}
	

}
