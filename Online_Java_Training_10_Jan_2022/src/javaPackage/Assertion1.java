package javaPackage;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Assertion1 {

	WebDriver driver;

	@Test
	public void testCase1() throws Exception {

		String expectedMessage = "Sorry, we don't recognize this email.";

		System.setProperty("webdriver.chrome.driver", "F:\\Testing\\AutomationTesting\\Online_Java_Training_10_Jan_2022\\drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver(); // Launching Browser Instance
		driver.manage().window().maximize(); // Maximize the Window
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.get("https://login.yahoo.com/"); // Open URL
		Thread.sleep(2000);
		driver.findElement(By.id("login-signin")).click();

		Thread.sleep(2000);
		String actualMessage = driver.findElement(By.id("username-error")).getText();

		Assert.assertEquals(actualMessage, expectedMessage);
		System.out.println("Equal Assertion Successful");

		Thread.sleep(2000);
		Assert.assertFalse(driver.findElement(By.id("username-error")).isSelected());
		System.out.println("False Assertion Successful");
		
		Thread.sleep(2000);
		Assert.assertTrue(driver.findElement(By.id("username-error")).isDisplayed());
		System.out.println("True Assertion Successful");

	}

}
