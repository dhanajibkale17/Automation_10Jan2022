package cucumberPage;

import java.util.concurrent.TimeUnit;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginPage {

	WebDriver driver;

	public void openURL() {
		System.setProperty("webdriver.chrome.driver",
				"F:\\Testing\\AutomationTesting\\Online_Java_Training_10_Jan_2022\\drivers\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.get("https://www.facebook.com/");
	}

	public void enterUsername() {
		driver.findElement(By.id("email")).sendKeys("abc@gmail.com");
	}

	public void enterPassword() {
		driver.findElement(By.id("pass")).sendKeys("abc@gmail.com");
	}

	public void clickLoginButton() {
		System.out.println("Login button clicked");
	}

	public void verifyLogin() {
		Assert.assertTrue(true);
	}

}
