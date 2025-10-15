package javaPackage;

import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ObjectRepository {

	public static void main(String[] args) throws Exception {

		// Specify the location of properties file
		File src = new File("F:\\Testing\\AutomationTesting\\Online_Java_Training_10_Jan_2022\\Repository\\Object_Repo.properties");

		// Create FileInputStream class object to load the file
		FileInputStream fis = new FileInputStream(src);

		// Create Properties class object to read properties file
		Properties pro = new Properties();
		pro.load(fis);

		// Setting the property of chrome browser and passing chromedriver path
		System.setProperty("webdriver.chrome.driver", "F:\\Testing\\AutomationTesting\\Online_Java_Training_10_Jan_2022\\drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver(); // Launching Browser Instance
		driver.manage().window().maximize(); // Maximize the Window
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.get(pro.getProperty("URL")); // Open URL

		// getProperty method accept key and it returns value for the same key
		driver.findElement(By.id(pro.getProperty("Email"))).sendKeys(pro.getProperty("EmailTestData"));
		driver.findElement(By.xpath(pro.getProperty("Password"))).sendKeys(pro.getProperty("PasswordTestData"));
		Thread.sleep(2000);
		driver.quit();
	}
}
