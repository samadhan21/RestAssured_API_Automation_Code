package PUTAPIs;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class UpdateUserTest {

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
	
		
//1. Create user request
	Response res=given().log().all()  
		      .contentType(ContentType.JSON)
		          .header("Authorization","Bearer 5eacf1500a6f560ce889fce62cb41c691cb38ed175df154db2310d1663f856e1")		
		             .body(ups) 
                       .when()
                          .post("/public/v2/users/");
	
	res.prettyPrint();
	int userId=res.path("id");
	
	System.out.println("User id is : "+userId);
	
// 2. Update the created user with PUT call :
	
	ups.setName("Arushi Mehta");
	
	
	Response putResponse=given().log().all()  
    .contentType(ContentType.JSON)
        .header("Authorization","Bearer 5eacf1500a6f560ce889fce62cb41c691cb38ed175df154db2310d1663f856e1")		
           .body(ups) 
             .when()
                .patch("/public/v2/users/"+userId);
//                 .then().assertThat().statusCode(200);
           	
	//putResponse.prettyPrint();
	
	//putResponse.then().assertThat()
	
	
	
// 3. Get call for fetching the updated data.
	
	
	given().log().all()  
    .contentType(ContentType.JSON)
        .header("Authorization","Bearer 5eacf1500a6f560ce889fce62cb41c691cb38ed175df154db2310d1663f856e1")		
             .when()
                .get("/public/v2/users/"+userId)
                  .then().log().all();
	
}
}