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

public class BrokenLink_parallelStream {

	public static void main(String[] args) {

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver(); // Launching Browser Instance
		driver.manage().window().maximize(); // Maximize the Window
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.get("http://www.amezone.com/"); // Open URL

		List<WebElement> links = driver.findElements(By.tagName("a"));
		System.out.println("No of Links are : " + links.size());

		List<String> urlList = new ArrayList<String>();
		for (WebElement e : links) {
			String url = e.getAttribute("href");
			urlList.add(url);
			// CheckBrokenLink(url);
		}

		// Time to Use
		// parallel--Total Taken Time :- 21621 21.6 secs //21527
		// parallelStream()

		// stream() Sequences -->Total Taken Time :- 261220 261.2 secs
		long stTime = System.currentTimeMillis();
		urlList.parallelStream().forEach(e -> CheckBrokenLink(e));
		long enTime = System.currentTimeMillis();
		System.out.println("Total Taken Time :- " + (enTime - stTime));

		driver.quit();
	}

	// CheckBrokenLink() Method

	public static void CheckBrokenLink(String linkurl) {

		try {
			URL url = new URL(linkurl);
			HttpURLConnection httpUrlConnection = (HttpURLConnection) url.openConnection();
			httpUrlConnection.setConnectTimeout(5000);
			httpUrlConnection.connect();

			if (httpUrlConnection.getResponseCode() >= 400) {
				System.out.println(linkurl + "--> " + httpUrlConnection.getResponseMessage() + " is a Broken Link");
			} else {
				System.out.println(linkurl + "--> " + httpUrlConnection.getResponseMessage());
			}
		} catch (Exception e) {

		}

	}

}
