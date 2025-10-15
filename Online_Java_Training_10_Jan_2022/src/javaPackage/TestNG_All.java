package javaPackage;

import org.testng.annotations.*;


public class TestNG_All {
	
	@BeforeSuite
    public void beforeSuite() {
        System.out.println("Before Suite: Setting up test suite configurations.");
    }

    @AfterSuite
    public void afterSuite() {
        System.out.println("After Suite: Cleaning up test suite configurations.");
    }

    @BeforeTest
    public void beforeTest() {
        System.out.println("Before Test: Initializing resources required for tests.");
    }

    @AfterTest
    public void afterTest() {
        System.out.println("After Test: Releasing resources used by tests.");
    }

    @BeforeClass
    public void beforeClass() {
        System.out.println("Before Class: Setting up preconditions for the class.");
    }

    @AfterClass
    public void afterClass() {
        System.out.println("After Class: Cleaning up postconditions for the class.");
    }

    @BeforeMethod
    public void beforeMethod() {
        System.out.println("Before Method: Setting up preconditions for each test method.");
    }

    @AfterMethod
    public void afterMethod() {
        System.out.println("After Method: Cleaning up postconditions for each test method.");
    }

    @BeforeGroups("group1")
    public void beforeGroups() {
        System.out.println("Before Groups: Setting up for group1.");
    }

    @AfterGroups("group1")
    public void afterGroups() {
        System.out.println("After Groups: Cleaning up after group1.");
    }

    @Test(groups = "group1", priority = 1)
    public void testMethod1() {
        System.out.println("Test Method 1: This is a test method in group1 with priority 1.");
    }

    @Test(groups = "group1", priority = 2)
    public void testMethod2() {
        System.out.println("Test Method 2: This is a test method in group1 with priority 2.");
    }

    @Test(priority = 3)
    public void testMethod3() {
        System.out.println("Test Method 3: This is a general test method with priority 3.");
    }

    @DataProvider(name = "dataProvider")
    public Object[][] dataProviderMethod() {
        return new Object[][] { {"Data1"}, {"Data2"}, {"Data3"} };
    }

    @Test(dataProvider = "dataProvider", priority = 4)
    public void testDataProvider(String data) {
        System.out.println("Test with Data Provider: Data received is " + data);
    }

    @Parameters({"parameter1"})
    @Test(priority = 5)
    public void testWithParameters(String parameter1) {
        System.out.println("Test with Parameters: Parameter value is " + parameter1);
    }


}
