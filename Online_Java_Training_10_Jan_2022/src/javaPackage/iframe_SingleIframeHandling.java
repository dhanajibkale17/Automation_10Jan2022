package javaPackage;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class iframe_SingleIframeHandling {
    public static void main(String[] args) throws InterruptedException {
        //System.setProperty("webdriver.chrome.driver", "/path/to/chromedriver");

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        try {
            driver.get("https://demo.automationtesting.in/Frames.html");
            Thread.sleep(2000);

            // Switch to single iframe tab (it's selected by default)
            // Locate the iframe and switch to it
            WebElement iframe = driver.findElement(By.id("singleframe"));
            driver.switchTo().frame(iframe);

            // Find the input box inside the iframe and type something
            WebElement input = driver.findElement(By.xpath("//input[@type='text']"));
            input.sendKeys("This is a single iframe!");

            // Switch back to the main content
            driver.switchTo().defaultContent();

        } finally {
            Thread.sleep(2000);
            driver.quit();
        }
    }
}

