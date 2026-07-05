package com.utils;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitHelper {
	
	protected WebDriver driver;
	protected WebDriverWait wait;
	
	// Constructor 
	public WaitHelper(WebDriver driver) {
		this.driver = driver;
	}
	
	// Implicit Wait
	public void getImpliciteWait() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	// Explicit Wait for element visibility
	public WebElement waitForElementVisible(WebElement element, int timeoutSeconds) {
		wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
		return wait.until(ExpectedConditions.visibilityOf(element));
	}

	// Explicit Wait for element to be clickable
	public WebElement waitForElementClickable(WebElement element, int timeoutSeconds) {
		wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
		return wait.until(ExpectedConditions.elementToBeClickable(element));
	} 
	
} 