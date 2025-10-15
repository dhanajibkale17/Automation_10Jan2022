package SeleniumAssignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DynamicWebElement {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		// Setting the property of chrome browser and passing chromedriver path
		
		// Launching Chrome Browser Instance
		WebDriver driver = new ChromeDriver();
		// manage() method
		driver.manage().window().maximize();
		
		driver.get("https://money.rediff.com/gainers"); // Open URL

		// Create List - All Companies
		List<WebElement> allCompanies = driver.findElements(By.xpath("//table[@class='dataTable']/tbody/tr/td[1]/a"));
		System.out.println("Total Companies :- " + allCompanies.size());

		// Create List - Total Current Price
		List<WebElement> totalCurrentPrice = driver.findElements(By.xpath("//table[@class='dataTable']/tbody/tr/td[4]"));
		System.out.println("Total Current Price :- " + totalCurrentPrice.size());

		//DynamicWebElement Handling
		String expectedCompName = "Matrimony.com Ltd.";

		for (int i = 0; i < allCompanies.size(); i++) {
			if (allCompanies.get(i).getText().equalsIgnoreCase(expectedCompName)) 
			{
				System.out.println(allCompanies.get(i).getText() + " ==== " + totalCurrentPrice.get(i).getText());
				allCompanies.get(i).click();
				break;
			}
		}

	}

}

