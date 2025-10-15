package javaPackage;

import java.io.File;
import java.util.concurrent.TimeUnit;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

public class TakeScreenshotMultipal2 {

	@Test()
	public void ScreenshotsMultipal() throws Exception {	

		System.setProperty("webdriver.chrome.driver", "D:\\AutomationTesting\\Online_Java_Training_10_Jan_2022\\com.facebook.drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.get("https://www.google.com/");
		//Capture ScreenShot
		TakeScreenshotMultipal1.captureScreenshot(driver,"BrowserStrarted");

		driver.findElement(By.name("q")).sendKeys("selenium");
		//Capture ScreenShot
		TakeScreenshotMultipal1.captureScreenshot(driver,"Search");

		driver.findElement(By.name("btnK")).click();
		//Capture ScreenShot
		TakeScreenshotMultipal1.captureScreenshot(driver,"SearchList");

	}

}
