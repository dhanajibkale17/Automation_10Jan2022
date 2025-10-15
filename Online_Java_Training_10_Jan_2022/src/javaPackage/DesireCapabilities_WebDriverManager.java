package javaPackage;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.DesiredCapabilities;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DesireCapabilities_WebDriverManager {

	public static void main(String[] args) {
		// Setting the property of chrome browser and passing chromedriver path

		// System.setProperty("webdriver.chrome.driver",
		// "F:\\Testing\\AutomationTesting\\Online_Java_Training_10_Jan_2022\\drivers\\chromedriver.exe");
		WebDriverManager.chromedriver().setup();

		DesiredCapabilities cap = new DesiredCapabilities();
		cap.setAcceptInsecureCerts(true);

		ChromeOptions options = new ChromeOptions();
		options.addArguments("incognito");
		options.addArguments("--start-maximized");
		options.merge(cap);

		WebDriver driver = new ChromeDriver(options); // Launching Browser Instance
		// driver.manage().window().maximize(); // Maximize the Window
		// driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.get("http://www.cacert.com/"); // Open URL
	}

}
