package day46_TestNg_Listener;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class OrangeHRM {
	
WebDriver driver;
	
	@BeforeClass
	void setup()throws InterruptedException
	{
		
		WebDriverManager.chromedriver().setup();
		driver= new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(30,TimeUnit.SECONDS);	
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(3000);
	}
	
	@Test(priority=1)	
	void testLogo() 
	{
	   boolean status=driver.findElement(By.xpath("//img[@alt='company-branding']")).isDisplayed();
	   Assert.assertEquals(status, true);
	}
	
	@Test(priority=2)
	void testAppUrl() 
	{
	  
	   Assert.assertEquals(driver.getCurrentUrl(),"https://opensource-demo.orangehrmlive.com");
	}
	
	@Test(priority=3,dependsOnMethods={"testAppUrl"})
	void testHomePageTitle() 
	{	  
	   Assert.assertEquals(driver.getTitle(),"OrangeHRM");
	}
	
	@AfterClass()
	void tearDown()
	{
		driver.quit();
	}	
	
	public String captureScreen(String tname) throws IOException
	{
		
		String timeStamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
		
		TakesScreenshot takesscreenshot=(TakesScreenshot)driver;
		File sourceFile=takesscreenshot.getScreenshotAs(OutputType.FILE);
		
		String targetFilePath=System.getProperty("user.dir")+ "\\screenshot\\"+tname+"_"+timeStamp+".png";
		File targetFile=new File(targetFilePath);
		
		sourceFile.renameTo(targetFile);		
		
		return targetFilePath;
	}

}
