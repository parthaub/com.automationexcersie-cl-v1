package com.stepdefs;

import io.cucumber.java.After;
import io.cucumber.java.Before;

import org.openqa.selenium.WebDriver;

import com.utils.DriverHelper;

public class Hooks {


    @Before
    public void setUp() {
        // Automatically spins up Chrome before your feature scenarios begin
        DriverHelper.initializeDriver();
    }

    @After
    public void tearDown() {
        // Automatically kills Chrome when your scenarios finish
        DriverHelper.quitDriver();
    }
}