package javaPackage;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class iframe_NestedIframeHandling {
    public static void main(String[] args) throws InterruptedException {
        //System.setProperty("webdriver.chrome.driver", "/path/to/chromedriver");

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        try {
            driver.get("https://demo.automationtesting.in/Frames.html");
            Thread.sleep(2000);

            // Click the nested iframe tab
            driver.findElement(By.xpath("//a[text()='Iframe with in an Iframe']")).click();
            Thread.sleep(1000);

            // Switch to the outer iframe first
            WebElement outerIframe = driver.findElement(By.xpath("//iframe[@src='MultipleFrames.html']"));
            driver.switchTo().frame(outerIframe);

            // Switch to the inner iframe inside the outer iframe
            WebElement innerIframe = driver.findElement(By.xpath("//iframe[@src='SingleFrame.html']"));
            driver.switchTo().frame(innerIframe);

            // Interact with the input field
            WebElement input = driver.findElement(By.xpath("//input[@type='text']"));
            input.sendKeys("This is a nested iframe!");

            // Switch back to main page
            driver.switchTo().defaultContent();

        } finally {
            Thread.sleep(2000);
            driver.quit();
        }
    }
}
