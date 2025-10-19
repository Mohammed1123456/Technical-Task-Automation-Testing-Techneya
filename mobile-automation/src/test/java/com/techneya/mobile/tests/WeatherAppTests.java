package com.techneya.mobile.tests;

import com.techneya.mobile.driver.DriverManager;
import com.techneya.mobile.screens.HomeScreen;
import com.techneya.mobile.screens.SettingsScreen;
import com.techneya.reporting.ExtentTestListener;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.*;
import static org.assertj.core.api.Assertions.*;

@Listeners(ExtentTestListener.class)
public class WeatherAppTests {
    
    private static final Logger logger = LogManager.getLogger(WeatherAppTests.class);
    private HomeScreen homeScreen;
    
    @BeforeClass
    public void setUp() {
        logger.info("Initializing Weather App Test Suite");
        DriverManager.initializeDriver();
        homeScreen = new HomeScreen(DriverManager.getDriver());
        
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    
    @Test(priority = 1, description = "Verify changing temperature unit from Celsius to Fahrenheit")
    public void testChangeTemperatureUnitCelsiusToFahrenheit() {
        logger.info("Testing temperature unit change from C to F");
        
        SettingsScreen settingsScreen = homeScreen.navigateToSettings();
        
        settingsScreen.changeTemperatureUnitToFahrenheit();
        
        homeScreen = settingsScreen.navigateBack();
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        String temperatureUnit = homeScreen.getTemperatureUnit();
        assertThat(temperatureUnit)
            .as("Temperature unit should be F (Fahrenheit)")
            .isEqualTo("F");
        
        logger.info("Temperature unit successfully changed to Fahrenheit");
    }
    
    @Test(priority = 2, description = "Verify changing temperature unit from Fahrenheit to Celsius")
    public void testChangeTemperatureUnitFahrenheitToCelsius() {
        logger.info("Testing temperature unit change from F to C");
        
        SettingsScreen settingsScreen = homeScreen.navigateToSettings();
        
        settingsScreen.changeTemperatureUnitToCelsius();
        
        homeScreen = settingsScreen.navigateBack();
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        String temperatureUnit = homeScreen.getTemperatureUnit();
        assertThat(temperatureUnit)
            .as("Temperature unit should be C (Celsius)")
            .isEqualTo("C");
        
        logger.info("Temperature unit successfully changed to Celsius");
    }
    
    @Test(priority = 3, description = "Verify changing time format from 24-hour to 12-hour")
    public void testChangeTimeFormat24To12() {
        logger.info("Testing time format change from 24-hour to 12-hour");
        
        SettingsScreen settingsScreen = homeScreen.navigateToSettings();
        
        settingsScreen.changeTimeFormatTo12Hour();
        
        homeScreen = settingsScreen.navigateBack();
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        String timeFormat = homeScreen.getTimeFormat();
        assertThat(timeFormat)
            .as("Time format should be 12-hour")
            .isEqualTo("12");
        
        logger.info("Time format successfully changed to 12-hour");
    }
    
    @Test(priority = 4, description = "Verify changing time format from 12-hour to 24-hour")
    public void testChangeTimeFormat12To24() {
        logger.info("Testing time format change from 12-hour to 24-hour");
        
        SettingsScreen settingsScreen = homeScreen.navigateToSettings();
        
        settingsScreen.changeTimeFormatTo24Hour();
        
        homeScreen = settingsScreen.navigateBack();
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        String timeFormat = homeScreen.getTimeFormat();
        assertThat(timeFormat)
            .as("Time format should be 24-hour")
            .isEqualTo("24");
        
        logger.info("Time format successfully changed to 24-hour");
    }
    
    @Test(priority = 5, description = "Verify chance of rain is displayed for next 6 hours")
    public void testChanceOfRainDisplayedForNext6Hours() {
        logger.info("Testing chance of rain display for next 6 hours");
        
        int hoursToCheck = Math.min(6, homeScreen.getHourlyForecastCount());
        
        for (int i = 0; i < hoursToCheck; i++) {
            boolean isRainChanceDisplayed = homeScreen.isRainChanceDisplayedForHour(i);
            boolean isRainIconDisplayed = homeScreen.isRainIconDisplayedForHour(i);
            
            assertThat(isRainChanceDisplayed || isRainIconDisplayed)
                .as("Rain chance or rain icon should be displayed for hour " + i)
                .isTrue();
            
            logger.info("Hour {}: Rain data displayed", i);
        }
        
        logger.info("Rain data verified for {} hours", hoursToCheck);
    }
    
    @Test(priority = 6, description = "Verify humidity is displayed for next 6 hours")
    public void testHumidityDisplayedForNext6Hours() {
        logger.info("Testing humidity display for next 6 hours");
        
        int hoursToCheck = Math.min(6, homeScreen.getHourlyForecastCount());
        
        for (int i = 0; i < hoursToCheck; i++) {
            boolean isHumidityDisplayed = homeScreen.isHumidityDisplayedForHour(i);
            boolean isHumidityIconDisplayed = homeScreen.isHumidityIconDisplayedForHour(i);
            
            assertThat(isHumidityDisplayed || isHumidityIconDisplayed)
                .as("Humidity or humidity icon should be displayed for hour " + i)
                .isTrue();
            
            logger.info("Hour {}: Humidity data displayed", i);
        }
        
        logger.info("Humidity data verified for {} hours", hoursToCheck);
    }
    
    @Test(priority = 7, description = "Verify both rain and humidity data for next 6 hours")
    public void testBothRainAndHumidityDataForNext6Hours() {
        logger.info("Testing both rain and humidity data for next 6 hours");
        
        boolean allDataDisplayed = homeScreen.verifyNext6HoursDataDisplayed();
        
        assertThat(allDataDisplayed)
            .as("All hourly forecast data (rain & humidity) should be displayed")
            .isTrue();
        
        logger.info("All hourly forecast data verified successfully");
    }
    
    @AfterClass
    public void tearDown() {
        logger.info("Weather App Test Suite completed");
        DriverManager.quitDriver();
    }
}

