package javaPackage;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BrokenLink2 {

	public static void main(String[] args) {

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver(); // Launching Browser Instance
		driver.manage().window().maximize(); // Maximize the Window
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.get("https://www.naukri.com/"); // Open URL	

		HttpURLConnection huc = null;

		List allHyperlinksList = driver.findElements(By.tagName("a"));
		System.out.println("No of Links are : " + allHyperlinksList.size());

		for (Object hyperLink : allHyperlinksList) {
			String url = ((WebElement) hyperLink).getAttribute("href");
			try {
				URL actualUrl = new URL(url);
				huc = (HttpURLConnection) actualUrl.openConnection();
				huc.setRequestMethod("HEAD");
				huc.connect();

				int respCode = huc.getResponseCode();

				if (respCode == 400) {
					System.out.println(url + " : is a BROKEN link");
					System.err.println("Response Code : " + respCode);
				} else {
					System.out.println(url + " : is a VALID link");
					System.err.println("Response Code : " + respCode);
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		driver.quit();
	}

}
