package javaPackage;

import org.openqa.selenium.Platform;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URL;

public class RemoteWebDriverTest {

	public static void main(String[] args) throws MalformedURLException {

		// Define the URL of the Selenium Grid hub or cloud service
		URL gridUrl = new URL("http://<your-selenium-grid-hub>:4444/wd/hub");

		// Define desired capabilities (e.g., browser type, version, platform)
		DesiredCapabilities capabilities = new DesiredCapabilities();
		capabilities.setBrowserName("chrome");
		capabilities.setVersion("latest");
		capabilities.setPlatform(Platform.WINDOWS); // Set platform if necessary

		// Initialize the remote WebDriver with the hub URL and capabilities
		WebDriver driver = new RemoteWebDriver(gridUrl, capabilities);

		// Example test - open a website
		driver.get("https://www.example.com");

		// Perform actions and assertions here
		System.out.println("Title: " + driver.getTitle());

		// Quit the driver
		driver.quit();
	}
}
