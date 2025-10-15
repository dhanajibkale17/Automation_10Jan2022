package ApiRestAssured;

import org.json.JSONObject;
import org.testng.Assert;

import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class RestAssuredPutToDeleteModifyRecord {

	@Test
	public void deleteRecord() {
		
		int empid = 15410;
	
		//Specific the base URL to the RESTFUL Web Services.
		RestAssured.baseURI ="https://dummy.restapiexample.com/api/v1	";		
		RequestSpecification httpRequest = RestAssured.given();
		
				
		//JSONObject is a class that represent a simple JSON
		//We add key- Value Pair Using the put method
		JSONObject reqParameter = new JSONObject();
		reqParameter.put("name","shammi");
		reqParameter.put("age","30");
		reqParameter.put("salary","2000");
		
		//Add Request Body in JSON format
		httpRequest.header("Content-Type","application/json");
		httpRequest.body(reqParameter.toString()); //toJSonString
		Response response = httpRequest.delete("/delete/" +empid);
		
		//Validation the response
		
		int statusCode = response.getStatusCode();
		System.out.println(response.asString());
		Assert.assertEquals(statusCode, 200);
		
		String jsonString = response.asString();
		Assert.assertEquals(jsonString.contains("Error! Not able to delete record"), true);
	}
	
}
