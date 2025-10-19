# Test Execution Guide

This guide provides step-by-step instructions for executing all test suites in this automation framework.

## 📋 Quick Reference

| Section | Technology | Command | Time |
|---------|-----------|---------|------|
| Section 1 (API) | REST Assured | `mvn test -pl api-automation` | ~2 min |
| Section 2 (Mobile) | Appium | `mvn test -pl mobile-automation` | ~5 min |
| Section 3 (Web) | Selenium + Cucumber | `mvn test -pl web-automation` | ~3 min |
| All Sections | Combined | `mvn clean test` | ~10 min |

---

## 🚀 Section 1: API Testing (Zippopotam)

### Prerequisites
✅ Internet connection  
✅ Maven installed  
✅ Java 11+  

### Execution Steps

1. **Navigate to project directory**
   ```bash
   cd "/Users/mohamedmedhat/IdeaProjects/Technical Task Techneya"
   ```

2. **Run API tests**
   ```bash
   mvn clean test -pl api-automation
   ```

3. **View results**
   - Open: `test-reports/API_Test_Report_<timestamp>.html`
   - Console output shows: 12 test cases executed

### Expected Results
```
Tests run: 12
Failures: 0
Errors: 0
Skipped: 0
```

### Test Coverage
- ✅ Valid postal codes (US, DE, IN, UK, CA)
- ✅ Invalid postal codes (404 scenarios)
- ✅ Schema validation
- ✅ Response time < 3s
- ✅ Edge cases

---

## 📱 Section 2: Mobile Testing (Weather App)

### Prerequisites
✅ Android Studio & SDK installed  
✅ Appium installed: `npm install -g appium`  
✅ Appium driver: `appium driver install uiautomator2`  
✅ Android device/emulator running  
✅ Weather app installed  

### Setup Steps

1. **Set ANDROID_HOME**
   ```bash
   export ANDROID_HOME=$HOME/Library/Android/sdk
   export PATH=$PATH:$ANDROID_HOME/platform-tools
   ```

2. **Start Appium server** (in separate terminal)
   ```bash
   appium
   ```
   Keep this running!

3. **Verify device connection**
   ```bash
   adb devices
   ```
   Should show:
   ```
   List of devices attached
   emulator-5554   device
   ```

4. **Install Weather App**
   - Download from: https://play.google.com/store/apps/details?id=com.info.weather.forecast
   - Or: `adb install weather-app.apk`

5. **Update config** (if needed)
   Edit `config.properties`:
   ```properties
   device.name=emulator-5554  # Your device name from adb devices
   app.package=com.info.weather.forecast
   ```

### Execution Steps

1. **Ensure Appium is running** ✅

2. **Run mobile tests**
   ```bash
   cd mobile-automation
   mvn clean test
   ```

3. **View results**
   - Open: `test-reports/Mobile_Test_Report_<timestamp>.html`

### Expected Results
```
Tests run: 7
Failures: 0
Errors: 0
Skipped: 0
```

### Test Coverage
- ✅ Temperature unit change (C ↔ F)
- ✅ Time format change (12 ↔ 24)
- ✅ Hourly forecast: rain data (6 hours)
- ✅ Hourly forecast: humidity data (6 hours)

### Troubleshooting

**Issue**: `Could not start a new session`
```bash
# Solution: Restart Appium
appium kill
appium
```

**Issue**: `App not found`
```bash
# Solution: Verify app is installed
adb shell pm list packages | grep weather
```

**Issue**: `Device not found`
```bash
# Solution: Restart adb
adb kill-server
adb start-server
adb devices
```

---

## 🌐 Section 3: Web Testing (STC TV)

### Prerequisites
✅ Chrome/Firefox/Edge browser  
✅ Internet connection  
✅ Maven installed  

### Execution Steps

1. **Run all web tests**
   ```bash
   cd web-automation
   mvn clean test
   ```

2. **Run by tags**
   ```bash
   # Smoke tests only
   mvn test -Dcucumber.filter.tags="@smoke"
   
   # Specific country
   mvn test -Dcucumber.filter.tags="@saudi"
   mvn test -Dcucumber.filter.tags="@kuwait"
   mvn test -Dcucumber.filter.tags="@bahrain"
   ```

3. **Run with specific browser**
   ```bash
   mvn test -Dbrowser=chrome
   mvn test -Dbrowser=firefox
   mvn test -Dbrowser=edge
   ```

4. **Run in headless mode**
   ```bash
   mvn test -Dheadless=true
   ```

5. **View results**
   - Cucumber Report: `test-reports/cucumber-reports/cucumber.html`
   - Extent Report: `test-reports/Web_Test_Report_<timestamp>.html`

### Expected Results
```
Scenarios: 6
Steps: 24
Passed: 24
Failed: 0
```

### Test Coverage
- ✅ Saudi Arabia packages (SAR)
- ✅ Kuwait packages (KWD)
- ✅ Bahrain packages (BHD)
- ✅ Package name validation
- ✅ Package type validation
- ✅ Price validation

---

## 🎯 Run All Tests Together

### Option 1: From Project Root
```bash
cd "/Users/mohamedmedhat/IdeaProjects/Technical Task Techneya"
mvn clean test
```

**Note**: Mobile tests are commented out by default in `testng.xml`. Uncomment if you have Appium setup ready.

### Option 2: Sequential Execution
```bash
# API Tests
mvn clean test -pl api-automation

# Web Tests  
mvn clean test -pl web-automation

# Mobile Tests (if setup is ready)
mvn clean test -pl mobile-automation
```

### Option 3: Parallel Execution
```bash
mvn clean test -T 2  # 2 threads
```

---

## 📊 Viewing Reports

### 1. Extent Reports (All modules)
```bash
# Open latest report
open test-reports/*.html
```

### 2. Cucumber Reports (Web only)
```bash
open web-automation/test-reports/cucumber-reports/cucumber.html
```

### 3. TestNG Reports
```bash
open api-automation/target/surefire-reports/index.html
```

### 4. Console Logs
```bash
cat logs/automation.log
```

---

## 🔧 Configuration Override

### Runtime Configuration
```bash
# Change API base URL
mvn test -Dbase.url.api=https://custom-api.com

# Change browser
mvn test -Dbrowser=firefox

# Change headless mode
mvn test -Dheadless=true

# Change timeout
mvn test -Dimplicit.wait=20

# Multiple overrides
mvn test -Dbrowser=chrome -Dheadless=true -pl web-automation
```

---

## ✅ Verification Checklist

### Before Running Tests

- [ ] Java 11+ installed: `java -version`
- [ ] Maven installed: `mvn -version`
- [ ] Internet connection active
- [ ] For Mobile: Appium server running
- [ ] For Mobile: Device connected
- [ ] For Web: Browser installed

### After Running Tests

- [ ] All tests passed
- [ ] Reports generated in `test-reports/`
- [ ] Logs available in `logs/automation.log`
- [ ] No error messages in console
- [ ] Screenshots captured (if any failures)

---

## 📈 Expected Execution Time

| Module | Test Count | Avg. Time | Notes |
|--------|-----------|-----------|-------|
| API | 12 tests | ~2 min | Fast, no UI |
| Web | 6 scenarios (24 steps) | ~3 min | Browser automation |
| Mobile | 7 tests | ~5 min | Requires device |
| **Total** | **25 tests** | **~10 min** | Sequential execution |

---

## 🐛 Common Issues & Solutions

### Maven Issues

**Issue**: `mvn: command not found`
```bash
# Solution: Install Maven
brew install maven  # macOS
```

**Issue**: Build fails with dependency errors
```bash
# Solution: Clean and rebuild
mvn clean install -DskipTests
```

### API Test Issues

**Issue**: Connection timeout
```bash
# Solution: Check internet and API status
curl https://api.zippopotam.us/us/90210
```

### Web Test Issues

**Issue**: Browser driver not found
```bash
# Solution: WebDriverManager handles this automatically
# If issue persists, check browser version compatibility
```

### Mobile Test Issues

**Issue**: Appium connection refused
```bash
# Solution: Start Appium server
appium
```

**Issue**: Element not found
```bash
# Solution: App UI may have changed
# Update element locators in HomeScreen.java or SettingsScreen.java
```

---

## 🎓 Best Practices for Execution

1. **Clean Before Run**: Always use `mvn clean test`
2. **Check Prerequisites**: Verify setup before running tests
3. **Run in Order**: API → Web → Mobile (increasing complexity)
4. **Review Logs**: Check `logs/automation.log` for details
5. **Keep Reports**: Archive reports with timestamps
6. **Isolate Failures**: Run failed tests individually for debugging
7. **Use Tags**: Run specific test groups with Cucumber tags

---

## 📞 Getting Help

If tests fail:
1. Check console output for error messages
2. Review `logs/automation.log`
3. Check screenshots in test reports
4. Verify prerequisites are met
5. Consult module-specific READMEs:
   - `api-automation/README.md`
   - `mobile-automation/README.md`
   - `web-automation/README.md`

---

**Happy Testing! 🚀**

