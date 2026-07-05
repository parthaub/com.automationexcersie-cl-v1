package com.pages;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

	private WebDriver driver;
	private WebDriverWait wait;

// Constructor
	public LoginPage(WebDriver driver, WebDriverWait wait) {
		this.driver = driver;
		this.wait = wait;
		PageFactory.initElements(driver, this);
	}

	
	
	
// WebElements using Page Factory Locators

	@FindBy(xpath = "//*[text()=' Signup / Login']")
	private WebElement signupLoginLink;

	@FindBy(css = "input[data-qa='login-email']")
	private WebElement usernameFiled;

	@FindBy(css = ("input[data-qa='login-password']"))
	private WebElement passwordFiled;

	@FindBy(xpath = "//*[text()='Login']")
	private WebElement loginButton;

	@FindBy(xpath = "//*[normalize-space(.)='Logout']")
	private WebElement logoutButton;

	@FindBy(xpath = "//*[text()='Partha' ]")
	private WebElement welcomeUserText;

	@FindBy(xpath = "//*[text()='Your email or password is incorrect!' ]")
	private WebElement errorText;

	
	
	
//Getter method
	
	
	public WebElement getSsignupLoginLink() {
		return signupLoginLink;
	}

	public WebElement getUsernameFiled() {
		return usernameFiled;
	}

	public WebElement getPasswordFiled() {
		return passwordFiled;
	}

	public WebElement getLoginButton() {
		return loginButton;
	}

	public WebElement getLogoutButton() {
		return logoutButton;
	}

	public WebElement getWelcomeUserText() {
		return welcomeUserText;
	}

	public WebElement getErrorText() {
		return errorText;
	}
	
	
	
}
	
	


	