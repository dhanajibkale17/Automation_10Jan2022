package ApiRestAssured;

import org.json.JSONObject;
import org.testng.Assert;

import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class RestAssuredPostRequest1 {

	@Test
	public void postMethod() {

		//Specific the base URL to the RESTFUL Web Services.
		RestAssured.baseURI ="http://restapi.demoqa.com/customer	";		
		RequestSpecification httpRequest = RestAssured.given();

		//JSONObject is a class that represent a simple JSON
		//We add key- Value Pair Using the put method
		JSONObject reqParameter = new JSONObject();
		reqParameter.put("FirstName","shammi");
		reqParameter.put("LastName","Jha");
		reqParameter.put("UserName","shammiUser_1");
		reqParameter.put("Password","12345_1");
		reqParameter.put("Email","shammiJha@email.com");

		//Fetching HashMap value for key FirstName
		System.out.println(reqParameter.get("FirstName"));

		//Add Request Body in JSON format
		httpRequest.header("Content-Type","application/json");

		//Add the JSON to the Body of the request
		httpRequest.body(reqParameter.toString());//JSonString

		//Post the request add we can check the response
		Response response = httpRequest.post("/register");

		//Validation the response

		int statusCode = response.getStatusCode();		
		Assert.assertEquals(statusCode, 201);
		String sucessCode =response.jsonPath().get("SucessCode");	
		//String jsonString = response.asString();
		Assert.assertEquals(sucessCode,"OPERATION_SUCESS","Post Request Failure");
		System.out.println("Post Request Create Sucessfully.");
	}

}
