package javaPackage;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Alert {

	public static void main(String[] args) throws InterruptedException {

		// Setting the property of chrome browser and passing chromedriver path
		//System.setProperty("webdriver.chrome.driver", "F:\\Testing\\AutomationTesting\\Online_Java_Training_10_Jan_2022\\drivers\\chromedriver.exe");
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver(); // Launching Browser Instance
		
		
		driver.manage().window().maximize(); // Maximize the Window
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		//driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.get("https://demoqa.com/alerts"); // Open URL
		Thread.sleep(2000);
		driver.findElement(By.id("confirmButton")).click();
		Thread.sleep(2000);

		// Verify Alert Text
		System.out.println(driver.switchTo().alert().getText());
		String expectedResult = "Do you confirm action?";
		Assert.assertEquals(driver.switchTo().alert().getText(), expectedResult);
		System.out.println("Alert Text Verified");

		// Accept the alert
		Thread.sleep(2000);
		driver.switchTo().alert().accept();
		System.out.println("Accept Worked");

		// Dismiss the Alert
		Thread.sleep(2000);
		driver.findElement(By.id("confirmButton")).click();
		Thread.sleep(2000);
		driver.switchTo().alert().dismiss();
		System.out.println("Dismiss Worked");
		driver.close();

	}

}
