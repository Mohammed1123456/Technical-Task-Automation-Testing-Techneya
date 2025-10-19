package com.techneya.web.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(
    features = "src/test/resources/features",
    glue = {"com.techneya.web.stepdefinitions"},
    plugin = {
        "pretty",
        "html:test-reports/cucumber-reports/cucumber.html",
        "json:test-reports/cucumber-reports/cucumber.json",
        "junit:test-reports/cucumber-reports/cucumber.xml"
    },
    monochrome = true,
    dryRun = false,
    tags = "@smoke"
)
public class TestRunner extends AbstractTestNGCucumberTests {
    
    @Override
    @DataProvider(parallel = false)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}

