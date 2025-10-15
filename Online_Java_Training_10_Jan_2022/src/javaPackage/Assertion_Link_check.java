package javaPackage;

import java.util.concurrent.TimeUnit;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Assertion_Link_check {

	public static void main(String[] args) throws Exception {

		System.setProperty("webdriver.chrome.driver", "D:\\TestData\\FirstTestCase\\ChromeDriver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();

		driver.get("https://www.amazon.in/");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.manage().window().maximize();

		driver.findElement(By.xpath("//select[@name='url']")).click();

		driver.findElement(By.xpath("//*[contains(text(),'Computers & Accessories')]")).click();

		/// Web Link-1
		Thread.sleep(2000);
		driver.findElement(By.xpath("//i[@class='hm-icon nav-sprite']")).click();

		// Web Link Validate it is Present or Not WebPage.
		Thread.sleep(2000);
		Assert.assertTrue(driver.findElement(By.xpath("//div[contains(text(),'Audible Audiobooks')]")).isDisplayed());
		System.out.println("True Assertion WebElement Link Successfully Validated.");

		/// Web Link-2
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[contains(text(),'Audible Audiobooks')]")).click();

		// Web Link Validate it is Present or Not WebPage.
		Thread.sleep(2000);
		Assert.assertTrue(driver.findElement(By.xpath("//a[contains(text(),'Hindi Audiobooks')]")).isDisplayed());
		System.out.println("True Assertion WebElement Link Successfully Validated.");

		/// Web Link-3
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//div[@class='nav-sprite hmenu-close-icon'])[1]")).click();

		//// ====================mouse Simulation----over---------
		// Create Web Element Reference
		WebElement Login = driver.findElement(By.xpath("(//span[@class='nav-line-2 '])[1]"));

		// Mouse Simulation using Actions class
		Actions act = new Actions(driver);

		// Mouse Hover to Electronics Web Element
		Thread.sleep(2000);
		act.moveToElement(Login).build().perform();
		// ===========================

		/// Web Button
		Thread.sleep(2000);
		Assert.assertTrue(driver.findElement(By.xpath("(//span[@class='nav-action-inner'])[1]")).isDisplayed());
		System.out.println("True Assertion WebElement Login Button Successfully Validated.");

	}

}
