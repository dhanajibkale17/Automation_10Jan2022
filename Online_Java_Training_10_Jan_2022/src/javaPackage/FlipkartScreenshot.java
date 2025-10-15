package javaPackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.io.IOException;
import org.apache.commons.io.FileUtils;

public class FlipkartScreenshot {
    public static void main(String[] args) {
        // 1. Set ChromeDriver path (update path as needed)
    	WebDriverManager.chromedriver().setup();        

        // 2. Create WebDriver instance
        WebDriver driver = new ChromeDriver();

        try {
            // 3. Maximize window (optional)
            driver.manage().window().maximize();

            // 4. Navigate to Flipkart
            driver.get("https://www.flipkart.com/");

            // Optional: wait for any popups to load/close or elements to appear
            Thread.sleep(3000);  // simple pause; better to use explicit waits

            // 5. Take screenshot
            TakesScreenshot ts = (TakesScreenshot) driver;
            File srcFile = ts.getScreenshotAs(OutputType.FILE);

            // 6. Save the screenshot to a desired location
            String destPath = "flipkart_homepage.png";
            FileUtils.copyFile(srcFile, new File(destPath));

            System.out.println("Screenshot saved to: " + destPath);
        } catch (InterruptedException | IOException e) {
            e.printStackTrace();
        } finally {
            // 7. Clean up
            driver.quit();
        }
    }
}
