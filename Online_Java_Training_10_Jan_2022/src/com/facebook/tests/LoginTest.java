package com.facebook.tests;

import org.junit.AfterClass;
import org.testng.annotations.Test;

import com.facebook.genericPage.MasterPage;
import com.facebook.pages.LoginPage;

public class LoginTest {

	@Test
	public void loginTest() throws Exception {

		LoginPage lp = new LoginPage();	        
		
		lp.clickEmailOrPhone();
		lp.enterUsername();
		lp.clickPassword();
		lp.enterPassword();
		lp.clickLoginBuuton();
	}

	@AfterClass
	public static void closeLoginPage() {
		MasterPage.driver.close();
	}

}
