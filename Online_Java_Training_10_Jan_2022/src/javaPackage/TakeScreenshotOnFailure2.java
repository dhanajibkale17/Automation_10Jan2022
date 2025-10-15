package javaPackage;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

public class TakeScreenshotOnFailure2 {

	TakeScreenshotOnFailure1 t1 = new TakeScreenshotOnFailure1();

	@Test
	public void doLogin() throws Exception {
		System.setProperty("webdriver.chrome.driver", "D:\\AutomationTesting\\Online_Java_Training_10_Jan_2022\\com.facebook.drivers\\chromedriver.exe");
		t1.driver = new ChromeDriver();
		t1.driver.manage().window().maximize();
		t1.driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		t1.driver.get("https://www.facebook.com/");
		Thread.sleep(3000);
		t1.driver.findElement(By.id("email")).sendKeys("abc@gmail.com");
		t1.driver.findElement(By.id("pass")).sendKeys("12345");

		// Passing wrong id so that our test case will fail
		t1.driver.findElement(By.id("login_button_Wrong_Id")).click();
	}

	@AfterMethod
	public void takeScreenshotOnFailure(ITestResult result2) throws Exception {
		t1.captureScreenshot(result2);
	}

}
