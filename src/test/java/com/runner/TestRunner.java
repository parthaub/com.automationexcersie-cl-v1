package com.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "src/test/resources/features/login.feature", 	// Path to your feature files
		glue = "com.stepdefs", 												// Path to your step definition package
		plugin = { "pretty", 
					"html:target/cucumber-reports/cucumber.html", // Generates test reports
					"json:target/cucumber-reports/cucumber.json" }, 
		tags = "@smoke or @regression", 								// Runs targeted tags

		monochrome = true,			 // monochrome = true removes ANSI color codes from console (cleaner in some terminals)

		publish = false 			// Publish = true uploads results to Cucumber cloud (requires account — can set to false)
)

public class TestRunner extends AbstractTestNGCucumberTests {
	
}