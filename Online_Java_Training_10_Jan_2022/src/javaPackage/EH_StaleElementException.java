package javaPackage;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class EH_StaleElementException {

	public static void main(String[] args) throws Exception {

		// Setting the property of chrome browser and passing chromedriver path
		WebDriverManager.chromedriver().setup();
		// System.setProperty("webdriver.chrome.driver",
		// "F:\\Testing\\AutomationTesting\\Online_Java_Training_10_Jan_2022\\drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver(); // Launching Browser Instance
		// driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.get("https://ui.cogmento.com/?lang=en"); // Open URL
		driver.manage().window().maximize(); // Maximize the Window
		Thread.sleep(3000);
		
		WebElement linkuser = driver.findElement(By.xpath("//input[@placeholder='Email']"));
		linkuser.sendKeys("username");
		Thread.sleep(3000);

		WebElement linkpass = driver.findElement(By.xpath("//input[@placeholder='Password']"));
		linkpass.sendKeys("password");
		Thread.sleep(3000);

		// driver.navigate().back();
		driver.navigate().refresh();

		try {
			linkuser.sendKeys("username");
		} catch (StaleElementReferenceException e) {

			linkuser = driver.findElement(By.xpath("//input[@placeholder='Email']"));
			linkuser.sendKeys("dhanajikale");

		}
		// Exception in thread "main"
		// org.openqa.selenium.StaleElementReferenceException: stale element reference:
		// stale element not found
		// (Session info: chrome=134.0.6998.178)

	}
}
