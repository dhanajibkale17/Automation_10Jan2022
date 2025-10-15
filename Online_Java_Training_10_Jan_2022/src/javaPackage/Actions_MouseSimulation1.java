package javaPackage;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Actions_MouseSimulation1 {
	public static void main(String[] args) throws InterruptedException {

		// Setting the property of chrome browser and passing chromedriver path
		WebDriverManager.chromedriver().setup();
		
		//System.setProperty("webdriver.chrome.driver","F:\\Testing\\AutomationTesting\\Online_Java_Training_10_Jan_2022\\drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver(); // Launching Browser Instance
		driver.manage().window().maximize(); // Maximize the Window
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.get("https://www.flipkart.com/"); // Open URL
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[@role='button']")).click();
		Thread.sleep(2000);

		// Create Web Element Reference
		WebElement Electronics = driver.findElement(By.xpath("//*[text()='Electronics']"));
		
			// Mouse Simulation using Actions class
		Actions act = new Actions(driver);
		// Mouse Hover to Electronics Web Element
		Thread.sleep(2000);
		act.moveToElement(Electronics).build().perform();
		
		// Mouse Hover to doubleClick Electronics Web Element
		Thread.sleep(2000);
		//act.doubleClick(Electronics).build().perform();
		// Right Click on Web Element
		Thread.sleep(2000);
		act.contextClick(Electronics).build().perform();
		// Release Control from Web Element
		Thread.sleep(2000);
		act.release(Electronics).build().perform();
		// Perform Key Events
		Thread.sleep(2000);
		act.sendKeys(Keys.ENTER).build().perform();
		// Press Enter Keys to Home Web Element
		Thread.sleep(2000);
		driver.navigate().refresh();
		Thread.sleep(2000);
		WebElement Home = driver.findElement(By.xpath("//*[text()='Home']"));
		Thread.sleep(2000);
		act.sendKeys(Home, Keys.ENTER).build().perform();
		System.out.println("Home Menu Clicked");
	}
}
