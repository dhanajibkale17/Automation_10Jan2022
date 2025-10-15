package javaPackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class OpenURL {
	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		// Setting the property of chrome browser and passing chromedriver path
		// System.setProperty("webdriver.chrome.driver",
		// "F:\\Testing\\AutomationTesting\\Online_Java_Training_10_Jan_2022\\drivers\\chromedriver.exe");
		// Launching Chrome Browser Instance
		
		WebDriver driver = new ChromeDriver();
		
		// manage() method
		driver.manage().window().maximize();
		// Open Application URL using get() and navigate() method
		driver.get("https://www.facebook.com/");
		Thread.sleep(3000);
		driver.navigate().to("https://www.google.co.in/");
		
		// Refresh the Page
		Thread.sleep(3000);
		driver.navigate().refresh();
		
		// Navigate to back
		Thread.sleep(3000);
		driver.navigate().back();
		
		// Navigate to forward
		Thread.sleep(3000);
		driver.navigate().forward();
		
		// Navigate to back
		Thread.sleep(3000);
		driver.navigate().back();
		
		// Fetch Current URL
		Thread.sleep(3000);
		String currentUrl = driver.getCurrentUrl();
		System.out.println(currentUrl);
		
		// Get Title of the web page
		Thread.sleep(3000);
		System.out.println(driver.getTitle());
		
		// Close the current browser instance
		Thread.sleep(3000);
		driver.close();
		
		// Close all browser instance
		Thread.sleep(3000);
		driver.quit();
	}
}
