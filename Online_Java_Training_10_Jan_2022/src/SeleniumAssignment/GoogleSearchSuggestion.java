package SeleniumAssignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;
import java.util.List;

public class GoogleSearchSuggestion {

	public static void main(String[] args) {

		// Setup ChromeDriver using WebDriverManager (compatible with latest
		// ChromeDriver)
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();

		try {
			// 1. Open Google
			driver.get("https://www.google.com");

			// 2. Accept cookies (if present)
			try {
				
				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
				WebElement acceptButton = wait.until(
						ExpectedConditions.elementToBeClickable(By.xpath("//div[contains(text(),'Accept all')]")));
				acceptButton.click();
			} catch (Exception e) {
				System.out.println("No cookie popup found.");
			}

			// 3. Find the search box and type "infosys"
			WebElement searchBox = driver.findElement(By.name("q"));
			searchBox.sendKeys("infosys");

			// 4. Wait for suggestions to appear
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			List<WebElement> suggestions = wait.until(
					ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector("ul[role='listbox'] li span")));

			// 5. Loop through suggestions and click on the exact match
			boolean found = false;
			for (WebElement suggestion : suggestions) {
				String text = suggestion.getText().toLowerCase().trim();
				System.out.println("Suggestion: " + text);

				if (text.equals("infosys share price")) {
					suggestion.click();
					found = true;
					System.out.println("Clicked on: " + text);
					break;
				}
			}

			if (!found) {
				System.out.println("'infosys share price' not found in suggestions.");
			}

			// 6. Wait to observe result
			Thread.sleep(5000);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			// 7. Close the browser
			driver.quit();
		}
	}
}
