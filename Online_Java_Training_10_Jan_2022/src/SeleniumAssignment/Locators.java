package SeleniumAssignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Locators {

	public static void main(String[] args) throws Exception {
		
		WebDriverManager.chromedriver().setup();
		// Setting the property of chrome browser and passing chromedriver path
		
		// Launching Chrome Browser Instance
		WebDriver driver = new ChromeDriver();
		// manage() method
		driver.manage().window().maximize();
		// Open Application URL using get() method
		driver.get("https://www.facebook.com/");
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//a[@data-testid='open-registration-form-button']")).click();	    
		Thread.sleep(3000);
		
		driver.findElement(By.name("firstname")).sendKeys("Test1");
		//Thread.sleep(2000);
		driver.findElement(By.name("lastname")).sendKeys("Test2");
		Thread.sleep(2000);
		
		driver.findElement(By.name("reg_email__")).sendKeys("abc@Xyz.com");
		Thread.sleep(2000);
		driver.findElement(By.name("reg_email_confirmation__")).sendKeys("abc@Xyz.com");
		
		driver.findElement(By.id("password_step_input")).sendKeys("password");
		
		
		//1st Way
	    
	    Thread.sleep(3000);
	    driver.findElement(By.xpath("//input[@value='1']")).click();
	    Thread.sleep(3000);
	    driver.findElement(By.xpath("//input[@value='2']")).click();
	    Thread.sleep(3000);
	    driver.findElement(By.xpath("//input[@value='-1']")).click();

	}

}
