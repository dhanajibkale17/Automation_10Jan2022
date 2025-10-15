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

public class RestAssuredResponseBody2 {

	@Test
	public void responseMessgeBody3() {
	
		//Specific the base URL to the RESTFUL Web Services.
		RestAssured.baseURI ="https://demoqa.com/utilities/weather/city";		
		RequestSpecification httpRequest = RestAssured.given();
		Response response = httpRequest.get("/Pune");
		
		//Retrieve the body of the response
		ResponseBody body = response.getBody();
		
		String bodyAsString = body.asString();
		Assert.assertEquals(bodyAsString.contains("Pune"), true, "Response Body does Not Contain Pune");
		System.out.println("Assertation Pass");
		System.out.println("Response Body is :-" + body.prettyPrint());
		
	}
	
}
