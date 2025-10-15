package day46_TestNg_Listener;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.lift.TestContext;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public abstract class ExtentReportManager implements ITestListener {
	
	public ExtentSparkReporter sparkReporter;  //UI of the Report
	public ExtentReports extent; // populate common info on the Report
	public ExtentTest test;    // Creation Test Case Entries in the Report and update status of the test methods.
	
	String repName;
	public void onStart(ITestContext testContext) {
		
		/*
		SimpleDateFormat df=new SimpleDateFormat("yyyy.mm.dd.HH.MM.SS");
		Date dt=new Date();
		String currentdatetimestamp =df.format(dt);
		*/

		
		//Automation Report Name Change By Run and Save Previous Report History.
        String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date()); // time stamp
        repName="Test-Report-"+timeStamp+".html";        
        sparkReporter=new ExtentSparkReporter(".\\reports\\"+repName); //Specify location of the report
		
		//sparkReporter=new ExtentSparkReporter(System.getProperty("user.dir")+"/reports/MyReport.html");
		
		sparkReporter.config().setDocumentTitle("OrangeHRM Automation Report"); //Title of report
		sparkReporter.config().setReportName("OrangeHRM Functional Testing");//name of report
		sparkReporter.config().setTheme(Theme.STANDARD); //Theme of Report
		
		//Get Information Dynamically
		extent=new ExtentReports();
		extent.attachReporter(sparkReporter);		
		/*
		extent.setSystemInfo("Computer Name", "localhost");
		extent.setSystemInfo("Environment", "QA");
		extent.setSystemInfo("Tester Name", "Dhanaji");
		extent.setSystemInfo("OS", "Windows11");
		extent.setSystemInfo("Browser Name", "Chrome");	
		*/
		
		extent.setSystemInfo("Application", "OrangeHRM");
		extent.setSystemInfo("Module", "Admin");
		extent.setSystemInfo("Sub Module", "Customers");
		extent.setSystemInfo("User Name", System.getProperty("user.name"));
		extent.setSystemInfo("Environment", "QA");
		
		//ITestContext testContext;
		String os = testContext.getCurrentXmlTest().getParameter("os");
		extent.setSystemInfo("Operation System", os);	
		
		String browser = testContext.getCurrentXmlTest().getParameter("browser");
		extent.setSystemInfo("Browser", browser);
		
	  }
	
	public void onTestSuccess(ITestResult result) {
	    test=extent.createTest(result.getName()); //create new entry in report
	    test.log(Status.PASS, "Test case PASSED is :" +result.getName()); //update status p/f/s
	  }
	
	public void onTestFailure(ITestResult result) {
	    test=extent.createTest(result.getName());
	    test.log(Status.FAIL, "Test case FAILLED is :" +result.getName());
	    test.log(Status.FAIL, "Test case FAILLED cause is :" +result.getThrowable());
	    
	  }
	
	public void onTestSkipped(ITestResult result) {
		test=extent.createTest(result.getName());
		test.log(Status.SKIP, "Test case SKIPPED is :" +result.getName());
	  }
	
	public void onFinish(ITestContext context) {
	    extent.flush();
	  }
}
