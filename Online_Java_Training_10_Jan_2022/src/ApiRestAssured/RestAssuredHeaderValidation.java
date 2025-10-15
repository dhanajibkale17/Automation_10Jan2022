package ApiRestAssured;

import org.testng.Assert;

import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class RestAssuredHeaderValidation {

	@Test
	public void restAssuredHeaderValidation() {

		//Specific the base URL to the RESTFUL Web Services.
		RestAssured.baseURI ="http://demoqa.com/utilities/weather/city";		
		RequestSpecification httpRequest = RestAssured.given();
		Response response = httpRequest.get("/Pune");
		System.out.println(response.prettyPrint());

		//Header Name Content-Type
		String contentType = response.header("Content-Type");
		System.out.println("Content-Type Value is : " + contentType);

		//Header Name Server
		String serverType = response.header("Server");
		System.out.println("Server Value is : " + serverType);

		//Header Name Content-Encoding
		String accetLanguage = response.header("Content-Encoding");
		System.out.println("Content-Encoding Value is : " + accetLanguage);


	}

}
