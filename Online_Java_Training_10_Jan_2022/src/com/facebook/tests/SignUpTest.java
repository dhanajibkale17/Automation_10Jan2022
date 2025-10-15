package com.facebook.tests;

import org.junit.AfterClass;
import org.junit.Test;

import com.facebook.genericPage.MasterPage;
import com.facebook.pages.SignUpPage;

public class SignUpTest {
	
	@Test
	public void signUpTest() throws Exception {
		
		SignUpPage sp = new SignUpPage();
		
		sp.clickOnSignUpButton();	
		
		sp.clickFirstName();
		sp.enterFirstName();
		sp.clickLastName();
		sp.enterLastName();
		sp.clickMobileEMail();
		sp.enterMobileEMail();
		sp.clickNewPass();
		sp.enterNewPass();		
		
		sp.clickDay();
		sp.selectDay();		
		
		sp.clickmonth();
		sp.selectmonth();		
		
		sp.clickYear();
		sp.selectYear();
		
		
		sp.clickGender();
		//sp.impwait();
				
	}
	
	@AfterClass
	public static void closeLoginPage() {
		//MasterPage.driver.close();
	}

}
