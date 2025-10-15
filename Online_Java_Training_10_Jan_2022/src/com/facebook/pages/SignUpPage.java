package com.facebook.pages;

import org.openqa.selenium.By;

import com.facebook.genericPage.MasterPage;

import cucumber.api.cli.Main;

public class SignUpPage extends MasterPage {

	public SignUpPage() throws Exception {
		super();
	}

	// Click ClickOnSignUpButton
	public void clickOnSignUpButton() {
		click("SignUpButton");
	}

	// Click FirstName
	public void clickFirstName() {
		click("FirstName");
	}

	// Enter FirstName
	public void enterFirstName() {
		enterData("FirstName", "testDataFN");
	}

	// Click LastName
	public void clickLastName() {
		click("LastName");
	}

	// Enter LastName
	public void enterLastName() {
		enterData("LastName", "testDataLN");
	}

	// Click MobileEMail
	public void clickMobileEMail() {
		click("MobEMail");
	}

	// Enter LastName
	public void enterMobileEMail() {
		enterData("MobEMail", "testDataME");
	}

	// Click NewPass
	public void clickNewPass() {
		click("NewPass");
	}

	// Enter LastName
	public void enterNewPass() {
		enterData("NewPass", "testDataNP");
	}
	
	

	// Click Day
	public void clickDay() {
		click("Day");
		
	}
	// Enter Day
	public void selectDay() {
		clickListElement("Day","testDataD");
	}

	// Click month
	public void clickmonth() {
		click("month");
	}

	// Enter month
	public void selectmonth() {
		clickListElement("month","testDataM");
	}

	// Click Year
	public void clickYear() {
		click("Year");
	}

	// Enter Year
	public void selectYear() {
		clickListElement("Year","testDataY");
	}

	// Click Gender
	public void clickGender() {
		click("GenderMale");
	}

	// Enter Gender
	public void selectGender() {
		// clickListElement("Gender","testData4");
		// driver.findElement(By.xpath("//input[@value='2']")).click();

	}

}
