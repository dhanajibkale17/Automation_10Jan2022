package ApiRestAssured;

import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.RequestSpecification;

public class RestAssuredResponseBody1 {

	@Test
	public void responseMessgeBody1() {
	
		//Specific the base URL to the RESTFUL Web Services.
		RestAssured.baseURI ="https://demoqa.com/utilities/weather/city";		
		RequestSpecification httpRequest = RestAssured.given();
		Response response = httpRequest.get("/Pune");
		
		//Retrieve the body of the response
		ResponseBody body = response.getBody();
		
		//by using ResponseBody.asString() method, 
		//we can convert the body into the String Representation
		System.out.println("Response Body is :-" + body.asString());
		//System.out.println("Response Body is :-" + body.prettyPrint());
	}
	
}
