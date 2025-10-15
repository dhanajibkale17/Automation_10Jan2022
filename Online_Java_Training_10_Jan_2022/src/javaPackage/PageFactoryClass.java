package javaPackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PageFactoryClass {

	static WebDriver driver;

	@FindBy(xpath = "//*[@id='email']")
	WebElement Email;

	@FindBy(xpath = "//*[@id='pass']")
	WebElement Password;

	public PageFactoryClass(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public static void main(String[] args) {
		PageFactoryClass pfc = new PageFactoryClass(driver);
		WebDriver driver;
		System.setProperty("webdriver.chrome.driver", "ChromeDriver Path");
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("Application URL");
		pfc.enterEmail();
		pfc.enterPassword();
	}

	public void enterEmail() {
		Email.sendKeys("abc@gmail.com");
	}

	public void enterPassword() {
		Password.sendKeys("12345");
	}

}
