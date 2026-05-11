package deleteAPIs;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class DeleteUserTest {
	
	
	
	public static String generateEmailId()
	{
		String email="apiAutomation"+Math.random()+"@gmail.com";
		return email;
	}
	
	@Test
	public void createUser_deleting_User_with_Lombok_Pojo()
	{
		RestAssured.baseURI="https://gorest.co.in";
		
		UserPOJO ups=new UserPOJO("Manish", generateEmailId(), "male", "active");
	
		
//1. Create user request
	Response res=given().log().all()  
		      .contentType(ContentType.JSON)
		          .header("Authorization","Bearer 18873814ac6e73e16ccd9afddac1545b831b7744cdf16197086a508f2f1b4996")		
		             .body(ups) 
                       .when()
                          .post("/public/v2/users/");
	
	res.prettyPrint();
	int userId=res.path("id");
	
	System.out.println("User id is : "+userId);
	
// 2. Deleting the created user with PUT call :
		
	
	String response=given().log().all()  
    .contentType(ContentType.JSON)
        .header("Authorization","Bearer 18873814ac6e73e16ccd9afddac1545b831b7744cdf16197086a508f2f1b4996")		
            .when()
                .delete("/public/v2/users/"+userId)
                    .then().assertThat().statusCode(204)
                       .extract().statusLine();
	                  

	
	System.out.println(response);
	
// 3. Get call for fetching the updated data.
	
	
	given().log().all()  
    .contentType(ContentType.JSON)
        .header("Authorization","Bearer 18873814ac6e73e16ccd9afddac1545b831b7744cdf16197086a508f2f1b4996")		
             .when()
                .get("/public/v2/users/"+userId)
                  .then().log().all();
	
}

}
