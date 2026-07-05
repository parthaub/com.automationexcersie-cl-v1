package com.automationexcersie;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Check {
    static WebDriver driver;
    static WebDriverWait wait;

    @BeforeTest
    public void openBrowser() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://automationexercise.com/");

    }

    @Test( priority=  1)
    public void LoginWithValid() {
        System.out.println("====signupLoginLink======");
        driver.findElement(By.xpath("//*[text()=' Signup / Login']")).click();

        System.out.println("====email======");
        driver.findElement(By.cssSelector("input[data-qa='login-email']")).sendKeys("parthadebnathm@gmail.com");

        System.out.println("====password======");
        driver.findElement(By.cssSelector("input[data-qa='login-password']")).sendKeys("12345");

        System.out.println("====LoginButton======");
        driver.findElement(By.xpath("//*[text()='Login']")).click();

        System.out.println("====welcomeUserText======");
        WebElement getWelcomeText= driver.findElement(By.xpath("//*[text()='Partha' ]"));
        System.out.println(getWelcomeText.getText());
;

        System.out.println("====LogoutButton======");
        WebElement LogoutText= driver.findElement(By.xpath("//*[text()=' Logout']"));
        System.out.println(LogoutText.getText());
        LogoutText.click();

    }

    @Test( priority=  2)
    public void LoginWithInvalid() {
        System.out.println("====signupLoginLink======");
        driver.findElement(By.xpath("//*[text()=' Signup / Login']")).click();

        System.out.println("====email======");
        driver.findElement(By.cssSelector("input[data-qa='login-email']")).sendKeys("parthadebnathm@gmail.com");

        System.out.println("====password======");
        driver.findElement(By.cssSelector("input[data-qa='login-password']")).sendKeys("1234");

        System.out.println("====LoginButton======");
        driver.findElement(By.xpath("//*[text()='Login']")).click();

        System.out.println("====ErrorText======");
        WebElement ErrorText= driver.findElement(By.xpath("//*[text()='Your email or password is incorrect!' ]"));
        System.out.println(ErrorText.getText());

    }

    @AfterTest
    public void CloseBrowser() {

        driver.quit();

    }
}
