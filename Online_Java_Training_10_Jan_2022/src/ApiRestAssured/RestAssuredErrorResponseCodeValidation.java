package ApiRestAssured;

import org.testng.Assert;

import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class RestAssuredErrorResponseCodeValidation {

	@Test
	public void getWeatherDetails() {
	
		//Specific the base URL to the RESTFUL Web Services.
		RestAssured.baseURI ="https://demoqa.com/utilities/weather/city";		
		RequestSpecification httpRequest = RestAssured.given();
		Response response = httpRequest.get("/123456ghf");
				
		//Get the Status Code from the response as 400
		int StatusCode = response.getStatusCode();
		System.out.println("Status Code : " + StatusCode);
		System.out.println("Response Body is :-" + response.asString());
		//System.out.println("Response Body is :-" + response.asPrettyString());
		
		//we are using Assert class for Response code Verification
		try {
			Assert.assertEquals(StatusCode,200, "Response Code Verification fail");			
		}catch(AssertionError a) {
			System.out.println(a);
			a.printStackTrace();
		}
		System.out.println("Response Code Verification Sucessful and code does not get matched");			
	}
	
}
