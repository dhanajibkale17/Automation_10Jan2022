package com.facebook.genericPage;

import java.io.FileInputStream;
import java.util.List;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class MasterPage {

	public static WebDriver driver;
	public Properties prop;
	public Properties or;

	// Constructor
	public MasterPage() throws Exception {

		// Configuration Properties File
		FileInputStream ip = new FileInputStream(
				System.getProperty("user.dir") + "\\src\\com\\facebook\\repository\\configuration.properties");
		prop = new Properties();
		prop.load(ip);

		// locators Properties File
		FileInputStream fs = new FileInputStream(
				System.getProperty("user.dir") + "\\src\\com\\facebook\\repository\\locators.properties");
		or = new Properties();
		or.load(fs);

		if (prop.getProperty("browser").equalsIgnoreCase("chrome")) {
			System.setProperty("webdriver.chrome.driver",
					"F:\\Testing\\AutomationTesting\\Online_Java_Training_10_Jan_2022\\drivers\\chromedriver.exe");
			driver = new ChromeDriver();
		} else if (prop.getProperty("browser").equalsIgnoreCase("firefox")) {
			System.setProperty("webdriver.gecko.driver", ("user.dir" + "com.facebook.drivers\\geckodriver.exe"));
			driver = new FirefoxDriver();
		} else {
			System.out.println("Open IE Browser");
		}

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		// driver.get("https://www.facebook.com/");
		driver.get(prop.getProperty("UrlOpen"));

	}

	public void impwait() {
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
	}

	public void click(String xpathKey) {
		driver.findElement(By.xpath(or.getProperty(xpathKey))).click();
	}

	public void enterData(String xpathKey, String testData) {
		driver.findElement(By.xpath(or.getProperty(xpathKey))).sendKeys(or.getProperty(testData));
	}

	public void clearData(String xpathKey) {
		driver.findElement(By.xpath(or.getProperty(xpathKey))).clear();
	}

	public void moveToElement(String xpathKey) {
		Actions act = new Actions(driver);
		act.moveToElement(driver.findElement(By.xpath(or.getProperty(xpathKey)))).build().perform();
	}

	public void clickListElement(String xpathKey, String testData) {

		List<WebElement> radios = driver.findElements(By.xpath(or.getProperty(xpathKey)));
		for (int i = 0; i < radios.size(); i++) {
			if (radios.get(i).getText().equalsIgnoreCase(or.getProperty(testData))) {

				//radios.get(i).isEnabled();
				radios.get(i).click();
			}
		}
	}

}
