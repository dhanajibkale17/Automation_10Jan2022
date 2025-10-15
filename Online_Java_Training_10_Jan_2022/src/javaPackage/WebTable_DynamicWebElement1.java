package javaPackage;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WebTable_DynamicWebElement1 {

	public static void main(String[] args) {


		// Setting the property of chrome browser and passing chromedriver path

		WebDriverManager.chromedriver().setup();
		// System.setProperty("webdriver.chrome.driver",
		// "F:\\Testing\\AutomationTesting\\Online_Java_Training_10_Jan_2022\\drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver(); // Launching Browser Instance
		driver.manage().window().maximize(); // Maximize the Window
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.get("https://money.rediff.com/gainers"); // Open URL

		// Create List of All Companies
		List<WebElement> allCompanies = driver.findElements(By.xpath("//table[@class='dataTable']/tbody/tr/td[1]/a"));
		System.out.println("Total number of companies :- " + allCompanies.size());

		// Create List of All Current Price
		List<WebElement> allCurrentPrice = driver.findElements(By.xpath("//table[@class='dataTable']/tbody/tr/td[4]"));
		System.out.println("Total number of Current Price :- " + allCurrentPrice.size());

		String expectedCompanyName = "MTNL"; //KPIT Technologies Ltd ..//MTNL //

		for (int i = 0; i < allCompanies.size(); i++) {
			if (allCompanies.get(i).getText().equalsIgnoreCase(expectedCompanyName)) {
				System.out.println(allCompanies.get(i).getText() + " ==== " + allCurrentPrice.get(i).getText());
				allCompanies.get(i).click();
				break;
			}
		}

	}

}


//INFO: Detected dialect: W3C
//Total number of companies :- 2485
//Total number of Current Price :- 2485
//MTNL ==== 44.62