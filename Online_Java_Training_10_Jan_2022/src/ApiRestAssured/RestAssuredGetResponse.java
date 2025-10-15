package ApiRestAssured;

import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class RestAssuredGetResponse {

	@Test
	public void getWeatherDetails() {
	
		//Specific the base URL to the RESTFUL Web Services.
		RestAssured.baseURI ="https://demoqa.com/BookStore/v1/Books";
		
		//Geting the Request Specification of the request that we want to send  to the server.
		//The server is specified by the  BASE URL that we have specified in the above step.
		RequestSpecification httpRequest = RestAssured.given();
		
		//Make the request to the server by the specified the method type and the method URL
		//This will return the Response from the server. Store the response in the variable.
		Response response = httpRequest.request(Method.GET,"");
		
		//Print the body of the message to see what response received from server.
		String responseBody=response.getBody().asString();
		//System.out.println("Response Body is :-" + responseBody);
		
		System.out.println(response.getStatusLine());
		System.out.println("Response Body is :-"+response.prettyPrint());
		
	}
	
}
