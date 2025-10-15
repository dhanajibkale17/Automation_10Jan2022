package SeleniumAssignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import java.util.List;

public class AmazonIphone16Count {
	public static void main(String[] args) throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in");
		
		try {
			driver.get("https://www.amazon.in/s?k=iphone+16");

			// Wait for content to load
			Thread.sleep(5000);

			// Get all product elements
			List<WebElement> products = driver.findElements(By.xpath("//div[contains(@class, 's-result-item') and contains(@data-asin, '')]"));

			int count = 0;

			for (WebElement product : products) {
				try {
					WebElement titleElement = product.findElement(By.xpath(".//h2//span"));
					String title = titleElement.getText();

					if (title.toLowerCase().contains("iphone 16")) {
						count++;
						System.out.println("Product: " + title);
					}

				} catch (Exception e) {
					// Skip malformed items
					continue;
				}
			}

			System.out.println("Total 'iPhone 16' listings found: " + count);

		} finally {
			driver.quit();
		}
	}
}
