package ApiRestAssured;

import org.testng.Assert;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.http.Method;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.RequestSpecification;

public class RestAssuredResponseBody3 {

	@Test
	public void extractJsonPathNode() {
	
		//Specific the base URL to the RESTFUL Web Services.
		RestAssured.baseURI ="https://demoqa.com/utilities/weather/city";		
		RequestSpecification httpRequest = RestAssured.given();
		Response response = httpRequest.get("/Pune");
		
		//First get the JsonPath object instance from the Response interface
		JsonPath jsonPathEvaluator = response.jsonPath();
		
		//the simple Query the JsonPath object to get a string  value of the node
		//Specified by	JsonPath
		String cityNode =jsonPathEvaluator.getString("City");
		
		//Print the city node Variable 
		System.out.println("City Recived from Response : "+cityNode);
		
		
		//Validation of CityNode
		Assert.assertEquals(cityNode,("Pune"), "Correct City Name does not received in the Response");
		System.out.println(cityNode);
		System.out.println("Assertation Pass");		
		
	}
	
}
