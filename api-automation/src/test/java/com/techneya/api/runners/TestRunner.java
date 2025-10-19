package com.techneya.api.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

/**
 * Cucumber TestNG Runner for API Tests
 * Integrates Cucumber BDD with TestNG
 */
@CucumberOptions(
    features = "src/test/resources/features/com/techneya/api",
    glue = {"com.techneya.api.stepdefinitions"},
    plugin = {
        "pretty",
        "html:test-reports/cucumber-reports/api-cucumber.html",
        "json:test-reports/cucumber-reports/api-cucumber.json",
        "junit:test-reports/cucumber-reports/api-cucumber.xml"
    },
    monochrome = true,
    dryRun = false,
    tags = "@smoke or @regression"
)
public class TestRunner extends AbstractTestNGCucumberTests {
    
    @Override
    @DataProvider(parallel = false)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}

