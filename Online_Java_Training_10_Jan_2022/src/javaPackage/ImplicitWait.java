package javaPackage;

import java.util.List;
import java.util.concurrent.TimeUnit;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ImplicitWait {

	public static void main(String[] args) throws InterruptedException {

		WebDriverManager.chromedriver().setup();
		// Setting the property of chrome browser and passing chromedriver path
		//System.setProperty("webdriver.chrome.driver","F:\\Testing\\AutomationTesting\\Online_Java_Training_10_Jan_2022\\drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver(); // Launching Browser Instance
		driver.manage().window().maximize(); // Maximize the Window

		// Implicit Wait
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30)); // Selenium 4 Version
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS); // Selenium 3 Version
		
		driver.get("https://www.google.com/"); // Open URL
		driver.findElement(By.xpath("//input[@name='q']")).sendKeys("How Stuff Works");
		// Thread.sleep(30);

		// Handling Auto Suggestion
		List<WebElement> AllSuggestions = driver.findElements(By.xpath("//ul[@role='listbox']/li"));
		System.out.println("Total Auto Suggestions :- " + AllSuggestions.size());

		for (int i = 0; i < AllSuggestions.size(); i++) {

			String ExpectedResult = "how stuff works quiz";

			if (AllSuggestions.get(i).getText().equalsIgnoreCase(ExpectedResult)) {
				AllSuggestions.get(i).click();
				System.out.println(ExpectedResult + " clicked");
				break;
			}
		}
	}
}
