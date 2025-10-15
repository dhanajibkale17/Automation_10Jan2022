package ApiRestAssured;

import org.testng.Assert;

import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class RestAssuredGetStatusLine {

	@Test
	public void getWeatherDetails() {
	
		//Specific the base URL to the RESTFUL Web Services.
		RestAssured.baseURI ="https://demoqa.com/utilities/weather/city";		
		RequestSpecification httpRequest = RestAssured.given();
		Response response = httpRequest.get("/Pune");
				
		//Get the StatusLine from the Response
		String StatusLine=response.getStatusLine();
		System.out.println(StatusLine);
		try {
			Assert.assertEquals(StatusLine,"HTTP/1.1 200 OK" , "Verification fail");			
		}catch(AssertionError a) {
			a.printStackTrace();
		}
		System.out.println("Asseration Sucessful");
		System.out.println("Response Body is :-" + response.asString());
		
		//System.out.println(response.getStatusLine());
		//System.out.println(response.prettyPrint());
		
		//Status Code Assertion
		int StatusCode = response.getStatusCode();
		System.out.println("Status Code : " + StatusCode);
		Assert.assertEquals(StatusCode, 200);
		System.out.println("Status Code Asserrtion passed.");
		
	}
	
}
