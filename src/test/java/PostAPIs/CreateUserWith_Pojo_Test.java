package PostAPIs;

import static io.restassured.RestAssured.given;

import java.io.File;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import pojo.UserPojo;

import static org.hamcrest.Matchers.*;

public class CreateUserWith_Pojo_Test {
	
	public static String generateRandomEmailId() {
		
		String email="apiAutomation"+Math.random()+"@gmail.com";
		
		return email;
		
	}

	@Test
	public void addUserTestChaining_Concept() {
		
        RestAssured.baseURI="https://gorest.co.in";
        
        UserPojo up =new UserPojo("samadhan",generateRandomEmailId(),"male","active");
		
		
  //1. Create user request		
		given().log().all()  
		      .contentType(ContentType.JSON)
		          .header("Authorization","Bearer 18873814ac6e73e16ccd9afddac1545b831b7744cdf16197086a508f2f1b4996 ")		
		             .body(up)
                       .when()
                          .post("/public/v2/users/")
                             .then().log().all()
                             .assertThat()
                             .body("name", equalTo(up.getName()))
                             .and()
                             .body("email", equalTo(up.getEmail()));
	
}
}
