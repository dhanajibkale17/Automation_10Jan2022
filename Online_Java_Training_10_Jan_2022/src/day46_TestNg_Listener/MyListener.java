package day46_TestNg_Listener;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public abstract class MyListener implements ITestListener
{
	
	public void onStart(ITestContext context) {
	    System.out.println("Test exceution is Start.........."); // only 1 time executed
	  }
	public void onTestStart(ITestResult result) {            //Before Starting every Test1,Test2,Test3.....
		System.out.println("Test Started...");
	  }
	
	public void onTestSuccess(ITestResult result) {        // Test methods Sucess Time 
		System.out.println("Test Passed...");
	  }
	
	public void onTestFailure(ITestResult result) {        // Test Fail Time 
		System.out.println("Test Failed...");
	  }
	
	public void onTestSkipped(ITestResult result) {
		System.out.println("Test Skipped...");
	  }

	public void onFinish(ITestContext context) {
		System.out.println("Test execution is completed......"); // only 1 time executed
	  }
	
	

}
