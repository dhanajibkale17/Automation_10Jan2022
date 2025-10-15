package ApiRestAssured;

import org.testng.Assert;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.RequestSpecification;

public class RestAssuredResponseBody4 {

	@Test
	public void responseMessgeBody3() {
	
		//Specific the base URL to the RESTFUL Web Services.
		RestAssured.baseURI ="https://demoqa.com/utilities/weather/city";		
		RequestSpecification httpRequest = RestAssured.given();
		Response response = httpRequest.get("/Pune");
		
		//Retrieve the body of the response
		ResponseBody body = response.getBody();
		
		//Checking for sub string Presence and get the response body as a string 
		String bodyAsString = body.asString();
		
		//convert the body into lower case and then do a comparison to ignore casing
		Assert.assertEquals(bodyAsString.toLowerCase().contains("pune"), true, "Response Body does Not Contain Pune");
		System.out.println("Assertation Pass");
		System.out.println("Response Body is :-" + body.prettyPrint());
		
	}
	
}
