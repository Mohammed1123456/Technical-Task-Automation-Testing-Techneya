package com.techneya.mobile.screens;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;

public class SettingsScreen extends BaseScreen {
    
    @AndroidFindBy(id = "com.info.weather.forecast:id/temperature_unit_toggle")
    private WebElement temperatureUnitToggle;
    
    @AndroidFindBy(xpath = "//*[contains(@text, 'Temperature Unit')]")
    private WebElement temperatureUnitOption;
    
    @AndroidFindBy(xpath = "//*[contains(@text, 'Celsius')]")
    private WebElement celsiusOption;
    
    @AndroidFindBy(xpath = "//*[contains(@text, 'Fahrenheit')]")
    private WebElement fahrenheitOption;
    
    @AndroidFindBy(id = "com.info.weather.forecast:id/time_format_toggle")
    private WebElement timeFormatToggle;
    
    @AndroidFindBy(xpath = "//*[contains(@text, 'Time Format')]")
    private WebElement timeFormatOption;
    
    @AndroidFindBy(xpath = "//*[contains(@text, '24')]")
    private WebElement format24Option;
    
    @AndroidFindBy(xpath = "//*[contains(@text, '12')]")
    private WebElement format12Option;
    
    @AndroidFindBy(id = "com.info.weather.forecast:id/back_button")
    private WebElement backButton;
    
    @AndroidFindBy(accessibility = "Navigate up")
    private WebElement backAccessibility;
    
    public SettingsScreen(AppiumDriver driver) {
        super(driver);
    }

    public SettingsScreen changeTemperatureUnitToCelsius() {
        try {
            if (isElementDisplayed(temperatureUnitOption)) {
                clickElement(temperatureUnitOption);
            }
            clickElement(celsiusOption);
        } catch (Exception e) {
            clickElement(temperatureUnitToggle);
        }
        return this;
    }

    public SettingsScreen changeTemperatureUnitToFahrenheit() {
        try {
            if (isElementDisplayed(temperatureUnitOption)) {
                clickElement(temperatureUnitOption);
            }
            clickElement(fahrenheitOption);
        } catch (Exception e) {
            clickElement(temperatureUnitToggle);
        }
        return this;
    }

    public SettingsScreen changeTimeFormatTo24Hour() {
        try {
            if (isElementDisplayed(timeFormatOption)) {
                clickElement(timeFormatOption);
            }
            clickElement(format24Option);
        } catch (Exception e) {
            clickElement(timeFormatToggle);
        }
        return this;
    }

    public SettingsScreen changeTimeFormatTo12Hour() {
        try {
            if (isElementDisplayed(timeFormatOption)) {
                clickElement(timeFormatOption);
            }
            clickElement(format12Option);
        } catch (Exception e) {
            clickElement(timeFormatToggle);
        }
        return this;
    }

    public HomeScreen navigateBack() {
        logger.info("Navigating back to home screen");
        try {
            if (isElementDisplayed(backButton)) {
                clickElement(backButton);
            } else {
                clickElement(backAccessibility);
            }
        } catch (Exception e) {
            logger.warn("Using back button press");
            driver.navigate().back();
        }
        return new HomeScreen(driver);
    }
}

