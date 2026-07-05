package com.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;



public class DriverHelper {
    // 1. Keep driver strictly private and static
    private static WebDriver driver;
    private static WaitHelper waitHelper;

    
    @Before
    public static void initializeDriver() {
        if (driver == null) {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            
            waitHelper = new WaitHelper(driver);
            waitHelper.getImpliciteWait();
        }
    }

    // 2. Global getter so your steps and pages can grab the active driver instance
    public static WebDriver getDriver() {
        return driver;
    }

    // 3. Global getter for your custom wait helper
    public static WaitHelper getWaitHelper() {
        return waitHelper;
    }

    
    @After
    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null; // Important reset
            waitHelper = null;
        }
    }
}