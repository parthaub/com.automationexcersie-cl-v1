package com.stepdefs;

import org.testng.Assert;

import com.pages.LoginPage;
import com.utils.ConfigReader;
import com.utils.DriverHelper;
import com.utils.WaitHelper;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {


	private LoginPage loginPage;
	private WaitHelper 	waitHelper;


	// --- BACKGROUND STEPS ---

	@Given("user is on the home page")
    public void user_is_on_the_home_page() {
        String url = ConfigReader.getProperty("baseUrl");
        
        // FIX: Fetching the active driver instance directly from the helper manager
        DriverHelper.getDriver().get(url);
        
        // Initialize your PageFactory class on the fly with the active driver session
        loginPage = new LoginPage(DriverHelper.getDriver(), null); 
    }

	@When("user clicks on Signup Login link")
	public void user_clicks_on_signup_login_link() {
	
        waitHelper = new WaitHelper(DriverHelper.getDriver());
		
		waitHelper.waitForElementClickable(loginPage.getSsignupLoginLink(), 10);
		loginPage.getSsignupLoginLink().click();
	}

	// --- WHEN STEPS (CREDENTIALS) ---

	@When("user enters valid email")
	public void user_enters_valid_email() {
		String validEmail = ConfigReader.getProperty("validEmail");
		loginPage.getUsernameFiled().sendKeys(validEmail);
	}

	@When("user enters valid password")
	public void user_enters_valid_password() {
		String validPassword = ConfigReader.getProperty("validPassword");
		loginPage.getPasswordFiled().sendKeys(validPassword);
		
	}
	
	@When("user clicks Login button")
	public void user_clicks_login_button() {
		waitHelper.waitForElementClickable(loginPage.getLoginButton(), 5);
		loginPage.getLoginButton().click();
	}
	
	
	@Then("user should be see welcome text")
	public void user_should_be_see_welcome_text() {
		waitHelper.waitForElementVisible(loginPage.getWelcomeUserText(), 10);
		// TestNG format: Assert.assertTrue(condition, message);
		Assert.assertTrue(loginPage.getWelcomeUserText().isDisplayed(), "Welcome text is not displayed!");
	}
	
	@Then("user see the logout button")
	public void user_see_the_logout_button() {
		waitHelper.waitForElementVisible(loginPage.getLogoutButton(), 5);
		Assert.assertTrue(loginPage.getLogoutButton().isDisplayed(), "Logout button missing!");
	}
	

	@When("user enters invalid password")
	public void user_enters_invalid_password() {
		String inValidPassword = ConfigReader.getProperty("invalidPassword");
		loginPage.getPasswordFiled().sendKeys(inValidPassword);
	}

	
	// --- THEN STEPS (ASSERTIONS WITH TESTNG FORMAT) ---

	
	@Then("user should be see error message Your email or password is incorrect!")
	public void user_should_be_see_error_message() {
		waitHelper.waitForElementVisible(loginPage.getErrorText(), 5);
		Assert.assertTrue(loginPage.getErrorText().isDisplayed(), "Expected error message was not displayed");
	}

}