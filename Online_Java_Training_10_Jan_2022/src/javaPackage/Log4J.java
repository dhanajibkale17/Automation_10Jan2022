package javaPackage;

import java.util.concurrent.TimeUnit;

import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Log4J {

	public static void main(String[] args) {

		// We need to create logger instance so we need to pass class name for which we
		// want to create log file
		Logger logger = Logger.getLogger("Log4J");

		// configure log4j.properties file
		PropertyConfigurator.configure("F:\\Testing\\AutomationTesting\\Online_Java_Training_10_Jan_2022\\log4j.properties");

		// Open Chrome Browser Instance
		WebDriverManager.chromedriver().setup();
		//System.setProperty("webdriver.chrome.driver", "D:\\Data\\javaWorkspace\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		logger.info("Chrome Browser Instance Opened");

		// Maximize the window
		driver.manage().window().maximize();
		logger.info("Window Maximized");

		// Set Implicit Wait
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		logger.info("Implicit Wait Given");

		// Open URL
		driver.get("https://www.facebook.com/");
		logger.info("Application Launched");
	}

}
