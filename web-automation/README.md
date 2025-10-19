# Web Automation - STC TV Subscription Testing

## Overview

This module contains web UI automation tests for the STC TV subscription page using Selenium WebDriver, Cucumber BDD, and TestNG.

## Application Under Test

**URL**: https://subscribe.stctv.com/

**Purpose**: Validate subscription packages across different countries

## Test Scenarios

### Countries Tested
- 🇸🇦 Saudi Arabia (SAR)
- 🇰🇼 Kuwait (KWD)
- 🇧🇭 Bahrain (BHD)

### Validation Points
1. ✅ Package availability
2. ✅ Package names
3. ✅ Package types
4. ✅ Pricing information
5. ✅ Currency display
6. ✅ Price values > 0

## BDD Feature File

```gherkin
Feature: STC TV Subscription Package Validation

  Scenario: Validate subscription packages for Saudi Arabia
    Given I navigate to STC TV subscription page
    When I select "Saudi Arabia" as the country
    Then I should see subscription packages available
    And all packages should have valid name
    And all packages should have valid type
    And all packages should have valid price
    And all packages should display currency "SAR"
```

## Running Tests

### Run All Web Tests
```bash
cd web-automation
mvn clean test
```

### Run by Tags

#### Smoke Tests Only
```bash
mvn test -Dcucumber.filter.tags="@smoke"
```

#### Specific Country
```bash
mvn test -Dcucumber.filter.tags="@saudi"
mvn test -Dcucumber.filter.tags="@kuwait"
mvn test -Dcucumber.filter.tags="@bahrain"
```

#### Regression Tests
```bash
mvn test -Dcucumber.filter.tags="@regression"
```

### Run with Different Browsers

```bash
# Chrome (default)
mvn test -Dbrowser=chrome

# Firefox
mvn test -Dbrowser=firefox

# Edge
mvn test -Dbrowser=edge

# Headless mode
mvn test -Dheadless=true
```

## Project Structure

```
web-automation/
├── src/test/java/com/techneya/web/
│   ├── driver/
│   │   └── DriverFactory.java          # WebDriver management
│   ├── pages/
│   │   ├── BasePage.java               # Base page with common methods
│   │   └── SubscriptionPage.java      # Page object for subscription page
│   ├── models/
│   │   └── SubscriptionPackage.java   # Data model
│   ├── stepdefinitions/
│   │   ├── SubscriptionStepDefinitions.java
│   │   └── Hooks.java                  # Before/After hooks
│   └── runners/
│       └── TestRunner.java             # Cucumber + TestNG runner
└── src/test/resources/features/
    └── subscription.feature            # BDD scenarios
```

## Test Reports

Multiple report formats are generated:

### 1. Cucumber HTML Report
- **Location**: `test-reports/cucumber-reports/cucumber.html`
- Beautiful HTML report with scenario details

### 2. Cucumber JSON Report
- **Location**: `test-reports/cucumber-reports/cucumber.json`
- For CI/CD integration

### 3. Extent Reports
- **Location**: `test-reports/Web_Test_Report_<timestamp>.html`
- Rich HTML reports with screenshots

### 4. Screenshots
- Automatically captured on test failure
- Attached to Cucumber reports

## Configuration

Edit `config.properties` in project root:

```properties
base.url.web=https://subscribe.stctv.com/
browser=chrome
headless=false
implicit.wait=10
explicit.wait=15
screenshot.on.failure=true
```

## Page Object Model

```java
public class SubscriptionPage extends BasePage {
    
    @FindBy(css = ".subscription-package")
    private List<WebElement> subscriptionPackages;
    
    public List<SubscriptionPackage> getAllSubscriptionPackages() {
        // Extract package information
        return packages;
    }
    
    public SubscriptionPage selectCountry(String country) {
        // Select country logic
        return this;
    }
}
```

## Design Patterns

1. **Page Object Model**: Maintainable page classes
2. **Factory Pattern**: Driver initialization
3. **Builder Pattern**: Model construction
4. **BDD**: Cucumber for business-readable tests
5. **Hooks**: Setup/teardown with screenshots

## Dependencies

- Selenium WebDriver 4.15.0
- Cucumber Java 7.14.0
- Cucumber TestNG 7.14.0
- WebDriverManager 5.6.2
- TestNG 7.8.0

## Best Practices

1. ✅ **Page Object Model**: Clean separation of test logic and page structure
2. ✅ **BDD Approach**: Business-readable scenarios
3. ✅ **Waits**: Explicit waits for stability
4. ✅ **ThreadLocal Driver**: Thread-safe for parallel execution
5. ✅ **Screenshot on Failure**: Automatic debugging aid
6. ✅ **Multiple Locator Strategies**: Flexible element location
7. ✅ **WebDriverManager**: No manual driver setup

## Troubleshooting

### Issue: Browser not launching
**Solution**: Install Chrome/Firefox or update browser in config

### Issue: Elements not found
**Solution**: Website structure may have changed, update locators in SubscriptionPage.java

### Issue: Tests are slow
**Solution**: Enable headless mode: `-Dheadless=true`

### Issue: Flaky tests
**Solution**: Increase explicit wait timeout in config.properties

## Example Step Definition

```java
@When("I select {string} as the country")
public void iSelectAsTheCountry(String country) {
    subscriptionPage.selectCountry(country);
}

@Then("all packages should have valid name")
public void allPackagesShouldHaveValidName() {
    subscriptionPackages.forEach(pkg -> {
        assertThat(pkg.getName())
            .isNotNull()
            .isNotEmpty();
    });
}
```

## CI/CD Integration

### Maven Command
```bash
mvn clean test -Dbrowser=chrome -Dheadless=true
```

### Jenkins Pipeline
```groovy
stage('Web Tests') {
    steps {
        sh 'mvn clean test -pl web-automation -Dheadless=true'
    }
}
```

## Future Enhancements

- [ ] Add more countries
- [ ] Validate package details page
- [ ] Add payment flow tests
- [ ] Cross-browser parallel execution
- [ ] Visual regression testing

