# Mobile Automation - Weather App Testing

## Prerequisites

### 1. Install Android SDK
- Download and install [Android Studio](https://developer.android.com/studio)
- Install Android SDK Platform-Tools
- Add to PATH: `ANDROID_HOME` environment variable

### 2. Install Appium
```bash
npm install -g appium
npm install -g appium-doctor
appium driver install uiautomator2
```

### 3. Verify Setup
```bash
appium-doctor --android
```

### 4. Setup Device/Emulator
- **Real Device**: Enable USB Debugging in Developer Options
- **Emulator**: Create an Android Virtual Device (AVD) in Android Studio

### 5. Install Weather App
Download and install the Weather app from Google Play Store:
https://play.google.com/store/apps/details?id=com.info.weather.forecast

Or install APK manually:
```bash
adb install weather-app.apk
```

## Configuration

Update `config.properties` in the project root:

```properties
appium.server.url=http://127.0.0.1:4723
platform.name=Android
device.name=emulator-5554
app.package=com.info.weather.forecast
app.activity=com.info.weather.forecast.MainActivity
automation.name=UiAutomator2
```

## Running Tests

### 1. Start Appium Server
```bash
appium
```

### 2. Verify Device Connection
```bash
adb devices
```

### 3. Run Tests
```bash
cd mobile-automation
mvn clean test
```

## Test Scenarios

1. **Temperature Unit Change (C to F)**
   - Navigate to Settings
   - Change from Celsius to Fahrenheit
   - Verify main screen reflects change

2. **Temperature Unit Change (F to C)**
   - Change from Fahrenheit to Celsius
   - Verify main screen reflects change

3. **Time Format Change (24 to 12)**
   - Change from 24-hour to 12-hour format
   - Verify time display includes AM/PM

4. **Time Format Change (12 to 24)**
   - Change from 12-hour to 24-hour format
   - Verify time display format

5. **Hourly Forecast - Rain Data**
   - Verify rain chance/icon displayed for next 6 hours

6. **Hourly Forecast - Humidity Data**
   - Verify humidity/waterdrop icon displayed for next 6 hours

## Reports

Test execution reports are generated in: `test-reports/`

## Troubleshooting

### Issue: Appium server not starting
- Verify Node.js is installed
- Check if port 4723 is available

### Issue: Device not detected
- Check `adb devices` output
- Restart adb: `adb kill-server && adb start-server`

### Issue: App not launching
- Verify app package and activity names
- Check app is installed: `adb shell pm list packages | grep weather`

### Issue: Elements not found
- Element IDs may vary by app version
- Use Appium Inspector to identify correct locators
- Update locators in Screen Objects

