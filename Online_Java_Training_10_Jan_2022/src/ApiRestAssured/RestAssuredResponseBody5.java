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

public class RestAssuredResponseBody5 {

	@Test
	public void extractJsonPathNode1() {

		//Specific the base URL to the RESTFUL Web Services.
		RestAssured.baseURI ="https://demoqa.com/utilities/weather/city";		
		RequestSpecification httpRequest = RestAssured.given();
		Response response = httpRequest.get("/Pune");

		//First get the JsonPath object instance from the Response interface
		JsonPath jsonPathEvaluator = response.jsonPath();
		
		//Print All Node from Json
		System.out.println(jsonPathEvaluator.getString("City"));
		System.out.println(jsonPathEvaluator.getString("Temperature"));
		System.out.println(jsonPathEvaluator.getString("Humidity"));
		System.out.println(jsonPathEvaluator.getString("WeatherDescription"));
		System.out.println(jsonPathEvaluator.getString("WindSpeed"));		
		System.out.println(jsonPathEvaluator.getString("WindDiretionDegree"));
	}

}
