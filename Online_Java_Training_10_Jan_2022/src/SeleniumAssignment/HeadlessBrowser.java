package SeleniumAssignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import io.github.bonigarcia.wdm.WebDriverManager;

public class HeadlessBrowser {

	public static void main(String[] args) throws Exception {
		
		WebDriverManager.chromedriver().setup();
		ChromeOptions options = new ChromeOptions();	
		
		options.addArguments("--headless");// Same USe //options.setHeadless(true);
		WebDriver driver = new ChromeDriver(options); // Launching Browser Instance		
		
		driver.get("http://www.google.com/"); // Open URL
		System.out.println("Title Of The Page:- " +driver.getTitle());
		
		Thread.sleep(1000);		
		driver.findElement(By.name("q")).sendKeys("How Stuff Works");
		Thread.sleep(1000);
		driver.findElement(By.name("btnK")).click();
		System.out.println("Title Of The Page:- " +driver.getTitle());
		Thread.sleep(1000);
		driver.close();
		System.out.println("Browser Close");
		
		            
	}

	
}
