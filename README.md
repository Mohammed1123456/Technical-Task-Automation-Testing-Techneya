# Technical Task - Automation Testing Framework

A comprehensive multi-module automation testing framework covering **API**, **Mobile**, and **Web** testing using Java, TestNG, REST Assured, Appium, Selenium, and Cucumber BDD.

## 📋 Table of Contents
- [Overview](#overview)
- [Architecture](#architecture)
- [Technologies Used](#technologies-used)
- [Project Structure](#project-structure)
- [Prerequisites](#prerequisites)
- [Setup Instructions](#setup-instructions)
- [Running Tests](#running-tests)
- [Test Reports](#test-reports)
- [Configuration](#configuration)
- [Best Practices Implemented](#best-practices-implemented)

---

## 🎯 Overview

This framework implements automation tests for three different sections:

### **Section 1: API Testing**
- **Application**: Zippopotam.us ZIP code lookup API
- **Framework**: REST Assured + TestNG
- **Test Cases**: 
  - Valid postal codes (US, Germany, India, UK, Canada)
  - Invalid postal codes (404 scenarios)
  - Schema validation
  - Response time validation
  - Edge cases and special characters

### **Section 2: Mobile Testing**
- **Application**: Weather Mobile App (Android)
- **Framework**: Appium + TestNG
- **Test Cases**:
  - Temperature unit conversion (Celsius ↔ Fahrenheit)
  - Time format switching (12-hour ↔ 24-hour)
  - Hourly forecast data validation (rain & humidity for next 6 hours)

### **Section 3: Web Testing**
- **Application**: STC TV Subscription Page
- **Framework**: Selenium + Cucumber BDD + TestNG
- **Test Cases**:
  - Validate subscription packages for Saudi Arabia, Kuwait, and Bahrain
  - Verify package types, prices, and currencies
  - Data-driven testing across countries

---

## 🏗️ Architecture

This is a **multi-module Maven project** with the following structure:

```
technical-task-automation/
├── common-utils/          # Shared utilities (reporting, config, helpers)
├── api-automation/        # REST API tests (Section 1)
├── mobile-automation/     # Mobile app tests (Section 2)
├── web-automation/        # Web UI tests (Section 3)
├── config.properties      # Global configuration
├── testng.xml            # Master test suite
└── README.md
```

### Design Patterns Used:
- ✅ **Page Object Model (POM)** - Web automation
- ✅ **Screen Object Model** - Mobile automation
- ✅ **Builder Pattern** - Test data creation
- ✅ **Singleton Pattern** - Driver management
- ✅ **Factory Pattern** - Driver initialization
- ✅ **BDD (Cucumber)** - Web testing with Gherkin syntax

---

## 🛠️ Technologies Used

| Technology | Version | Purpose |
|------------|---------|---------|
| Java | 11 | Programming Language |
| Maven | 3.8+ | Build Tool |
| TestNG | 7.8.0 | Test Framework |
| REST Assured | 5.4.0 | API Testing |
| Selenium WebDriver | 4.15.0 | Web Automation |
| Appium | 9.0.0 | Mobile Automation |
| Cucumber | 7.14.0 | BDD Framework |
| Extent Reports | 5.1.1 | Reporting |
| Log4j2 | 2.21.1 | Logging |
| AssertJ | 3.24.2 | Fluent Assertions |
| Lombok | 1.18.30 | Reduce Boilerplate |
| WebDriverManager | 5.6.2 | Driver Management |
| Owner API | 1.0.12 | Configuration Management |

---

## 📁 Project Structure

```
technical-task-automation/
│
├── common-utils/
│   └── src/main/java/com/techneya/
│       ├── config/              # Configuration management
│       ├── reporting/           # Extent Reports integration
│       └── utils/               # Retry analyzer, helpers
│
├── api-automation/
│   └── src/test/java/com/techneya/api/
│       ├── client/              # API client classes
│       ├── models/              # POJO classes
│       └── tests/               # Test classes
│
├── mobile-automation/
│   └── src/test/java/com/techneya/mobile/
│       ├── driver/              # Appium driver manager
│       ├── screens/             # Screen objects (POM for mobile)
│       └── tests/               # Test classes
│
├── web-automation/
│   ├── src/test/java/com/techneya/web/
│   │   ├── driver/              # Selenium driver factory
│   │   ├── pages/               # Page objects
│   │   ├── models/              # Data models
│   │   ├── stepdefinitions/     # Cucumber step definitions
│   │   └── runners/             # TestNG + Cucumber runner
│   └── src/test/resources/features/  # BDD feature files
│
├── test-reports/                # Generated test reports
├── logs/                        # Log files
├── config.properties            # Configuration file
├── testng.xml                   # Master test suite
└── pom.xml                      # Parent POM
```

---

## 📦 Prerequisites

### 1. Software Requirements
- **Java JDK**: 11 or higher
- **Maven**: 3.8 or higher
- **IDE**: IntelliJ IDEA / Eclipse (with Lombok plugin)
- **Git**: For version control

### 2. For API Testing (Section 1)
- No additional setup required ✅

### 3. For Web Testing (Section 3)
- Chrome/Firefox/Edge browser installed
- WebDriverManager handles driver binaries automatically ✅

### 4. For Mobile Testing (Section 2)
- **Android SDK** and **Android Studio**
- **Appium Server**: `npm install -g appium`
- **Appium Drivers**: `appium driver install uiautomator2`
- **Android Emulator** or **Real Device**
- **Weather App** installed on device
- Set `ANDROID_HOME` environment variable

---

## 🚀 Setup Instructions

### Step 1: Clone the Repository
```bash
git clone <repository-url>
cd "Technical Task Techneya"
```

### Step 2: Install Dependencies
```bash
mvn clean install -DskipTests
```

### Step 3: Configure Settings
Edit `config.properties` in the project root:

```properties
# API Configuration
base.url.api=https://api.zippopotam.us

# Web Configuration
base.url.web=https://subscribe.stctv.com/
browser=chrome
headless=false

# Mobile Configuration (if running mobile tests)
appium.server.url=http://127.0.0.1:4723
device.name=emulator-5554
app.package=com.info.weather.forecast
```

### Step 4: For Mobile Testing (Optional)
1. Start Appium Server:
   ```bash
   appium
   ```

2. Verify device connection:
   ```bash
   adb devices
   ```

3. Install Weather App:
   ```bash
   adb install weather-app.apk
   ```

---

## ▶️ Running Tests

### Run All Tests (API + Web)
```bash
mvn clean test
```

### Run Specific Module Tests

#### API Tests Only (Section 1)
```bash
cd api-automation
mvn clean test
```

#### Mobile Tests Only (Section 2)
```bash
cd mobile-automation
mvn clean test
```
**Note**: Requires Appium server running and device connected.

#### Web Tests Only (Section 3)
```bash
cd web-automation
mvn clean test
```

### Run by Tags (Cucumber)
```bash
# Run smoke tests only
mvn test -Dcucumber.filter.tags="@smoke"

# Run specific country tests
mvn test -Dcucumber.filter.tags="@saudi"
mvn test -Dcucumber.filter.tags="@kuwait"
mvn test -Dcucumber.filter.tags="@bahrain"
```

### Run with Different Browsers
```bash
mvn test -Dbrowser=chrome
mvn test -Dbrowser=firefox
mvn test -Dbrowser=edge
```

### Run in Headless Mode
```bash
mvn test -Dheadless=true
```

---

## 📊 Test Reports

After test execution, reports are generated in multiple formats:

### 1. Extent Reports (HTML)
- **Location**: `test-reports/`
- **Format**: Beautiful HTML reports with charts, screenshots, and logs
- Open the HTML file in a browser to view

### 2. Cucumber Reports (for Web tests)
- **Location**: `web-automation/test-reports/cucumber-reports/`
- **Formats**:
  - `cucumber.html` - HTML report
  - `cucumber.json` - JSON format
  - `cucumber.xml` - JUnit XML format

### 3. TestNG Reports
- **Location**: `test-output/`
- **Files**: `index.html`, `emailable-report.html`

### 4. Logs
- **Location**: `logs/automation.log`
- **Format**: Detailed execution logs with timestamps

---

## ⚙️ Configuration

### Global Configuration (`config.properties`)
```properties
# API Settings
base.url.api=https://api.zippopotam.us

# Web Settings
base.url.web=https://subscribe.stctv.com/
browser=chrome              # chrome, firefox, edge
headless=false              # true for headless mode

# Timeouts
implicit.wait=10
explicit.wait=15

# Retry
retry.count=1

# Reporting
screenshot.on.failure=true

# Mobile Settings
appium.server.url=http://127.0.0.1:4723
platform.name=Android
device.name=emulator-5554
app.package=com.info.weather.forecast
app.activity=com.info.weather.forecast.MainActivity
automation.name=UiAutomator2
```

### Override via Command Line
```bash
mvn test -Dbrowser=firefox -Dheadless=true
```

---

## ✨ Best Practices Implemented

### Code Quality
- ✅ **Clean Code**: Meaningful names, single responsibility principle
- ✅ **DRY Principle**: Reusable components in common-utils
- ✅ **Separation of Concerns**: Modular architecture
- ✅ **Lombok**: Reduced boilerplate code

### Framework Features
- ✅ **Parallel Execution**: TestNG parallel test execution
- ✅ **Data-Driven Testing**: Cucumber scenarios with examples
- ✅ **Configuration Management**: Externalized properties with Owner API
- ✅ **Logging**: Comprehensive Log4j2 logging
- ✅ **Reporting**: Extent Reports with screenshots
- ✅ **Retry Mechanism**: Automatic retry for flaky tests
- ✅ **Screenshot on Failure**: Automatic capture for debugging

### Test Design
- ✅ **Page Object Model**: Maintainable web tests
- ✅ **Screen Object Model**: Structured mobile tests
- ✅ **BDD Approach**: Business-readable scenarios (Cucumber)
- ✅ **Fluent Assertions**: AssertJ for readable validations
- ✅ **Thread-Safe**: ThreadLocal driver management

### DevOps Ready
- ✅ **CI/CD Compatible**: Maven commands for Jenkins/GitHub Actions
- ✅ **Docker Ready**: Can be containerized
- ✅ **Cross-Browser Support**: Chrome, Firefox, Edge
- ✅ **Headless Execution**: For CI/CD pipelines

---

## 📝 Test Cases Summary

### Section 1: API Tests (12 test cases)
1. Valid US postal code
2. Valid German postal code
3. Valid Indian postal code
4. Invalid postal code (404)
5. Invalid country code (404)
6. Response schema validation
7. Response time validation
8. Content type validation
9. Special characters handling
10. Multiple places validation
11. UK postal code
12. Canadian postal code

### Section 2: Mobile Tests (7 test cases)
1. Change temperature C → F
2. Change temperature F → C
3. Change time format 24 → 12
4. Change time format 12 → 24
5. Verify rain data for 6 hours
6. Verify humidity data for 6 hours
7. Verify both rain & humidity

### Section 3: Web Tests (6 scenarios)
1. Validate Saudi Arabia packages
2. Validate Kuwait packages
3. Validate Bahrain packages
4. Parametrized validation for all countries
5. Price validation
6. Currency validation

---

## 🐛 Troubleshooting

### Issue: Tests fail to start
**Solution**: Run `mvn clean install -DskipTests` to rebuild

### Issue: Web tests can't find browser
**Solution**: Install Chrome/Firefox or update `browser` in config

### Issue: Mobile tests fail
**Solution**: 
- Check Appium server is running: `appium`
- Verify device: `adb devices`
- Update device name in config

### Issue: API tests timeout
**Solution**: Check internet connection and API availability

### Issue: Reports not generated
**Solution**: Check `test-reports/` directory permissions

---

## 📧 Support

For questions or issues, please refer to the individual module READMEs:
- API: `api-automation/README.md`
- Mobile: `mobile-automation/README.md`
- Web: `web-automation/README.md`

---

## 📄 License

This project is created for technical assessment purposes.

---

## 👨‍💻 Author

**Technical Assessment Submission**

---

### 🎉 Quick Start Command

```bash
# Clone, setup, and run all tests in one go
git clone <repo-url> && cd "Technical Task Techneya" && mvn clean test
```

**Happy Testing! 🚀**

