package ApiRestAssured;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import static org.hamcrest.Matchers.*;
import java.util.Map;
//import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class RestAssuredAuthorization1 {		

	@Test
	public void AuthenticationBasics() 
	{
	
		//Specific the base URL to the RESTFUL Web Services.
		RestAssured.baseURI ="http://demoqa.com/authentication/CheckForAuthentication";			
		RequestSpecification httpRequest = RestAssured.given();
		
		Response response = httpRequest.get();		
		System.out.println("Status Code : " + response.getStatusCode() );
		System.out.println("Status Message :-" + response.body().asString());
		//System.out.print(0);
	}
	
}
