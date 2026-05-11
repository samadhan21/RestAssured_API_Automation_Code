package demo_api;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;


public class Create_USerAPI_Test_with_Lombok {
	
	public static String generateEmailId()
	{
		String email="apiAutomation"+Math.random()+"@gmail.com";
		return email;
	}
	
	
	@Test
	public void create_User_with_Lombok() {
		
		RestAssured.baseURI="https://gorest.co.in";
		
		UserPojo_examp up= new UserPojo_examp("samadhan","samadhan124@gamil.com","male","active");
		
	Response res=	given().log().all()
		.contentType(ContentType.JSON)
        .header("Authorization","Bearer 18873814ac6e73e16ccd9afddac1545b831b7744cdf16197086a508f2f1b4996")		
           .body(up)  // serealization
             .when()
                .post("/public/v2/users/");
		res.prettyPrint();
		
		int userId=res.path("id");
		System.out.println(userId);
	}
	
	

}
