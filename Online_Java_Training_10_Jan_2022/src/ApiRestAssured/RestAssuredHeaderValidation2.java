package ApiRestAssured;

import org.testng.Assert;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class RestAssuredHeaderValidation2 {

	@Test
	public void restAssuredHeaderValidation2() {

		//Specific the base URL to the RESTFUL Web Services.
		RestAssured.baseURI ="https://demoqa.com/utilities/weather/city";		
		RequestSpecification httpRequest = RestAssured.given();
		Response response = httpRequest.get("/Pune");		
		System.out.println(response.prettyPrint());

		//Header Name Content-Type
		String contentType = response.header("Content-Type");
		Assert.assertEquals(contentType, "application/json");
		System.out.println("Content-Type Value is : " + contentType);

		//Header Name Server
		String serverType = response.header("Server");
		Assert.assertEquals(serverType, "nginx");
		System.out.println("Server Value is : " + serverType);

		//Header Name Content-Encoding
		String accetLanguage = response.header("Content-Encoding");
		Assert.assertEquals(accetLanguage, "gzip");
		System.out.println("Content-Encoding Value is : " + accetLanguage);


	}

}
