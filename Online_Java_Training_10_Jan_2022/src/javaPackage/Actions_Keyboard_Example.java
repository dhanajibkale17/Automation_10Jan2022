package javaPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;


public class Actions_Keyboard_Example {

	public static void main(String[] args) throws Throwable {
        // Set up the driver
		
		WebDriverManager.chromedriver().setup();
        //System.setProperty("webdriver.chrome.driver", "path/to/chromedriver");
        WebDriver driver = new ChromeDriver();
        driver.get("https://google.com");

        // Create ActionChains object
        Actions actions = new Actions(driver);

        // Locate an element
        
        
        WebElement element = driver.findElement(By.name("q")); // Locate the element (e.g., search box)
        actions.sendKeys(element, "Selenium WebDriver").perform(); // Send keys to the element
        
        Thread.sleep(1000);
        
        actions.sendKeys(Keys.RETURN).perform(); // Press the 'Enter' key
        
        Thread.sleep(1000);
        //Key Combination
        actions.keyDown(Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL).perform(); // Press Ctrl+C
        
        Thread.sleep(1000);
        actions.keyDown(Keys.SHIFT).sendKeys("selenium").keyUp(Keys.SHIFT).perform(); // Types 'SELENIUM'
        
        //Simulating Special Keys
        actions.sendKeys(Keys.TAB).perform(); // Simulates the 'Tab' key
        
        //Holding Down a Key and Releasing
        
        //actions.clickAndHold(element).sendKeys("abc").release().perform(); // Clicks and holds, types "abc", then releases

        // Perform a series of actions
        actions.sendKeys(element, "Hello").perform();  // Send keys to the element
        actions.sendKeys(Keys.TAB).perform();          // Press Tab
        actions.sendKeys("world").perform();           // Type 'world'
        actions.sendKeys(Keys.ENTER).perform();        // Press Enter

        // Close the driver
        driver.quit();
    }
}
