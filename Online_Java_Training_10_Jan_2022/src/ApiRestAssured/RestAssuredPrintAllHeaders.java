package ApiRestAssured;

import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class RestAssuredPrintAllHeaders {

	@Test
	public void getWeatherDetails() {
	
		//Specific the base URL to the RESTFUL Web Services.
		RestAssured.baseURI ="https://demoqa.com/utilities/weather/city";		
		RequestSpecification httpRequest = RestAssured.given();
		Response response = httpRequest.get("/Pune");
		
		Headers allHeaders =response.headers();
		
		for (Header header : allHeaders) 		
		{
			System.out.println("Key: " + header.getName() + "    &Value: " + header.getValue());
		}		
	}
	
}
