package multiPartBody;

import static io.restassured.RestAssured.given;

import java.io.File;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class DifferentBodyData {
	
	
	@BeforeTest
	public void generateAllureReport()
	{
		RestAssured.filters(new AllureRestAssured());
	}
	
	@Test
	public void bodywithTextData()
	{
		
		RestAssured.baseURI="https://httpbin.org/";
		
		String text="Welcome to API Automation Trainings";
		
		Response res=given().log().all()
		  .contentType(ContentType.TEXT)
		    .body(text)
		       .when()
		         .post("/post");
		
		res.prettyPrint();
		
		
	}
	
	@Test
	public void bodywithJavascriptData()
	{
		
		RestAssured.baseURI="https://httpbin.org/";
		
		String text="function login() {\r\n"
				+ "    let x = 10;\r\n"
				+ "    let = 20;\r\n"
				+ "    console.log(x + y);\r\n"
				+ "}";
		
		Response res=given().log().all()
		  .header("Content-Type","application/javascript")
		    .body(text)
		       .when()
		         .post("/post");
		
		res.prettyPrint();
		
		
	}
	
	
	@Test
	public void bodywithHTMLData()
	{
		
		RestAssured.baseURI="https://httpbin.org/";
		
		String text="<html>\r\n"
				+ "<body>\r\n"
				+ "\r\n"
				+ "    <h1>Welcome to My Simple Page</h1>\r\n"
				+ "    <p>My First Paragraph</p>\r\n"
				+ "    \r\n"
				+ "</body>\r\n"
				+ "</html>";
		
		Response res=given().log().all()
	   .contentType(ContentType.HTML)
		    .body(text)
		       .when()
		         .post("/post");
		
		res.prettyPrint();
		
		
	}
	
	
	@Test
	public void bodywithXMLData()
	{
		
		RestAssured.baseURI="https://httpbin.org/";
		
		String text="<?xml version=\"1.0\" encoding=\"UTF-8\"?>\r\n"
				+ "<bookstore>\r\n"
				+ "  <book category=\"fiction\">\r\n"
				+ "    <title lang=\"en\">The Lord of the Rings</title>\r\n"
				+ "    <author>J.R.R. Tolkien</author>\r\n"
				+ "    <year>1954</year>\r\n"
				+ "    <price>22.99</price>\r\n"
				+ "  </book>\r\n"
				+ "  <book category=\"programming\">\r\n"
				+ "    <title lang=\"en\">Clean Code</title>\r\n"
				+ "    <author>Robert C. Martin</author>\r\n"
				+ "    <year>2008</year>\r\n"
				+ "    <price>45.00</price>\r\n"
				+ "  </book>\r\n"
				+ "</bookstore>";
		
		Response res=given().log().all()
	   .contentType(ContentType.XML)
		    .body(text)
		       .when()
		         .post("/post");
		
		res.prettyPrint();
		
		
	}

	@Test
	public void bodywith_MultiPartForm_Data()
	{
		
		RestAssured.baseURI="https://httpbin.org/";
		
		File file=new File("src/test/resources/data/addUser.json");
		
		Response res=given().log().all()
	   .contentType(ContentType.MULTIPART)
		    .multiPart(file)
		      .multiPart("name","Nishant")
		       .when()
		         .post("/post");
		
		res.prettyPrint();
		
		
	}
	
	@Test
	public void bodywith_Binary_Data()
	{
		
		RestAssured.baseURI="https://httpbin.org/";
		
		File file=new File("src/test/resources/data/addUser.json");
		
		Response res=given().log().all()
	   .contentType(ContentType.BINARY)
		    .body(file)
		       .when()
		         .post("/post");
		
		res.prettyPrint();
		
		
	}

	
}
