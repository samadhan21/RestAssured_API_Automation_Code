package xmlAPIs;

import static io.restassured.RestAssured.given;

import java.util.List;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.xml.XmlPath;
import io.restassured.response.Response;

public class GetUserAPITest {
	
	
	@Test
	public void getAllUserAPITest()
	{
		
		RestAssured.baseURI="https://gorest.co.in";
		
		Response res=given().log().all()
		.contentType(ContentType.JSON)
        .header("Authorization","Bearer 18873814ac6e73e16ccd9afddac1545b831b7744cdf16197086a508f2f1b4996")		
            
             .when()
                .get("/public/v2/users.xml");
		
		res.prettyPrint();
		
		
		XmlPath xml=new XmlPath(res.body().asString());
			
		List<Integer> listId = xml.getList("objects.object.id");
		
		System.out.println("Total size is : "+listId.size());
		
		System.out.println("All Ids are : "+listId);
		
		List<String> listEmail = xml.getList("objects.object.email");
		
		System.out.println("Total size of emails are :"+listEmail.size());

		
		System.out.println("All emails are : "+listEmail);
		
	}

}
