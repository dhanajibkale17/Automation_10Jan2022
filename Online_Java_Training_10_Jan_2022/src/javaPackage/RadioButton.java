package javaPackage;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class RadioButton {
	public static void main(String[] args) throws InterruptedException {
		// Setting the property of chrome browser and passing chromedriver path
		//System.setProperty("webdriver.chrome.driver",
			//	"F:\\Testing\\AutomationTesting\\Online_Java_Training_10_Jan_2022\\drivers\\chromedriver.exe");
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//*[@data-testid='open-registration-form-button']")).click();
		// 1st Way - It is not a good approach to handle with multiple web elements
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@value='1']")).click(); // Female Radio Button
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@value='2']")).click(); // Male Radio Button
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@value='-1']")).click(); // Custom Radio Button
		// 2nd Way - By creating List of all radio buttons - Not Appropriate
		List<WebElement> radios = driver.findElements(By.xpath("//input[@type='radio']"));
		System.out.println("Total Radio Buttons :- " + radios.size());
		System.out.println(radios.get(1).isEnabled()); // Male radio button is enabled or not
		System.out.println(radios.get(0).isDisplayed()); // Female radio button is displayed or not
		System.out.println(radios.get(2).isSelected()); // Custom radio button is selected or not
		Thread.sleep(3000);
		radios.get(1).click(); // Male clicked
		Thread.sleep(3000);
		System.out.println(radios.get(2).isSelected()); // Custom radio button is selected or not
		// 3rd Way - Correct Way
		List<WebElement> radios1 = driver.findElements(By.xpath("//label[contains(@class,'l')]"));
		String ExpectedResult = "Female";
		for (int i = 0; i < radios1.size(); i++) {
			if (radios1.get(i).getText().equalsIgnoreCase(ExpectedResult)) {
				radios1.get(i).click();
				System.out.println(ExpectedResult + " Clicked");
				break;
			}
		}
	}
}
