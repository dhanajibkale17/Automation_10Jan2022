package javaPackage;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Shadow_DomElement_Handels {

	@SuppressWarnings("deprecation")
	public static void main(String[] args) throws Exception {
				
		WebDriverManager.chromedriver().setup();
		//System.setProperty("webdriver.chrome.driver", "F:\\Testing\\AutomationTesting\\Online_Java_Training_10_Jan_2022\\drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver(); // Launching Browser Instance
		driver.manage().window().maximize(); // Maximize the Window
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		//driver.get("https://books-pwakit.appspot.com/"); // Open URL
		
		driver.get("https://shop.polymer-project.org/");
		//
		
		//driver.findElement(By.cssSelector("#input")).sendKeys("Welcome-Shadow-Element-Handel"); //NoSuchElementException Exception occure

		
		//This Element is inside single shadow DOM.
		//String cssSelectorForHost1 = "book-app[apptitle='BOOKS']";
		//Thread.sleep(1000);
//		SearchContext shadow = driver.findElement(By.cssSelector("book-app[apptitle='BOOKS']")).getShadowRoot();
//		Thread.sleep(1000);
//		shadow.findElement(By.cssSelector("#input")).sendKeys("Welcome");

		
		//This Element is inside 2 nested shadow DOM.
	//	String cssSelectorForHost1 = "shop-app[page='home']";
		//String cssSelectorForHost2 = ".iron-selected";
		Thread.sleep(1000);
		SearchContext shadow0 = driver.findElement(By.cssSelector("shop-app[page='home']")).getShadowRoot();
		Thread.sleep(1000);
		SearchContext shadow1 = shadow0.findElement(By.cssSelector(".iron-selected")).getShadowRoot();
		Thread.sleep(1000);
		shadow1.findElement(By.cssSelector("a[aria-label='Men's Outerwear Shop Now']")).click();
		
		
	}

}
