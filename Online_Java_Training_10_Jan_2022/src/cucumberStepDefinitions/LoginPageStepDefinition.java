package cucumberStepDefinitions;

import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import cucumberPage.LoginPage;

public class LoginPageStepDefinition {
	LoginPage lp = new LoginPage();

	@Given("^I am the user of facebook application$")
	public void i_am_the_user_of_facebook_application() throws Throwable {
		lp.openURL();
	}

	@When("^I enter valid username$")
	public void i_enter_valid_username() throws Throwable {
		lp.enterUsername();
	}

	@When("^I enter valid password$")
	public void i_enter_valid_password() throws Throwable {
		lp.enterPassword();
	}

	@When("^I click on login button$")
	public void i_click_on_login_button() throws Throwable {
		lp.clickLoginButton();
	}

	@Then("^I should be able to login successfully\\.$")
	public void i_should_be_able_to_login_successfully() throws Throwable {
		lp.verifyLogin();
	}

	@When("^I enter invalid username$")
	public void i_enter_invalid_username() throws Throwable {
		lp.enterUsername();
	}

	@When("^I enter invalid password$")
	public void i_enter_invalid_password() throws Throwable {
		lp.enterPassword();
	}

	@Then("^I should not be able to login successfully$")
	public void i_should_not_be_able_to_login_successfully() throws Throwable {
		lp.clickLoginButton();
	}

	@Then("^Error message should display$")
	public void error_message_should_display() throws Throwable {
		lp.verifyLogin();
	}
}