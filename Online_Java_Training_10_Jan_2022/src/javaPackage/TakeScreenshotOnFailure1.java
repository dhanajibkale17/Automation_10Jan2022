package javaPackage;

import java.io.File;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;

public class TakeScreenshotOnFailure1 {

	WebDriver driver;

	public void captureScreenshot(ITestResult result) throws Exception {

		if (ITestResult.FAILURE == result.getStatus()) {

			// Create Reference of TakesScreenshot Interface and Type Casting
			TakesScreenshot ts = (TakesScreenshot) driver; // Type Casting of 2 interfaces

			// Use getScreenshotAs() method to capture screenshot in File Format
			// getScreenshotAs() method return type is File
			File source = ts.getScreenshotAs(OutputType.FILE);

			// Copy File to specific location
			FileUtils.copyFile(source, new File("./Screenshots/" + result.getName() + ".png"));
			System.out.println(result.getName() + "method() screenshot captured");
		}
	}

}
