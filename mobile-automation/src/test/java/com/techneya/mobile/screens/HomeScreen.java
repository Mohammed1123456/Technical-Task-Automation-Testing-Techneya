package com.techneya.mobile.screens;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;
import java.util.List;

public class HomeScreen extends BaseScreen {
    
    @AndroidFindBy(id = "com.info.weather.forecast:id/temperature")
    private WebElement temperatureText;
    
    @AndroidFindBy(id = "com.info.weather.forecast:id/temperature_unit")
    private WebElement temperatureUnit;

    @AndroidFindBy(id = "com.info.weather.forecast:id/menu_button")
    private WebElement menuButton;
    
    @AndroidFindBy(id = "com.info.weather.forecast:id/settings_button")
    private WebElement settingsButton;
    
    @AndroidFindBy(accessibility = "Settings")
    private WebElement settingsAccessibility;
    
    @AndroidFindBy(id = "com.info.weather.forecast:id/time")
    private WebElement timeDisplay;
    
    @AndroidFindBy(id = "com.info.weather.forecast:id/hourly_forecast_item")
    private List<WebElement> hourlyForecastItems;
    
    @AndroidFindBy(id = "com.info.weather.forecast:id/hour_time")
    private List<WebElement> hourlyTimes;
    
    @AndroidFindBy(id = "com.info.weather.forecast:id/rain_chance")
    private List<WebElement> rainChanceValues;
    
    @AndroidFindBy(id = "com.info.weather.forecast:id/humidity")
    private List<WebElement> humidityValues;
    
    @AndroidFindBy(id = "com.info.weather.forecast:id/rain_icon")
    private List<WebElement> rainIcons;
    
    @AndroidFindBy(id = "com.info.weather.forecast:id/humidity_icon")
    private List<WebElement> humidityIcons;
    
    @AndroidFindBy(xpath = "//*[contains(@resource-id, 'temperature')]")
    private WebElement temperatureGeneric;
    
    @AndroidFindBy(xpath = "//*[contains(@text, '°')]")
    private WebElement temperatureWithSymbol;
    
    public HomeScreen(AppiumDriver driver) {
        super(driver);
        logger.info("Home Screen initialized");
    }

    public String getCurrentTemperature() {
        logger.info("Getting current temperature");
        return getElementText(temperatureText);
    }

    public String getTemperatureUnit() {
        logger.info("Getting temperature unit");
        String text = getElementText(temperatureWithSymbol);
        if (text.contains("°C")) return "C";
        if (text.contains("°F")) return "F";
        return text;
    }

    public SettingsScreen navigateToSettings() {
        logger.info("Navigating to settings");
        try {
            if (isElementDisplayed(settingsButton)) {
                clickElement(settingsButton);
            } else if (isElementDisplayed(menuButton)) {
                clickElement(menuButton);
            } else {
                clickElement(settingsAccessibility);
            }
        } catch (Exception e) {
            logger.warn("Using generic approach to find settings");
        }
        return new SettingsScreen(driver);
    }

    public String getTimeFormat() {
        logger.info("Getting time format");
        String time = getElementText(timeDisplay);
        if (time.contains("AM") || time.contains("PM")) {
            return "12";
        }
        return "24";
    }

    public int getHourlyForecastCount() {
        logger.info("Getting hourly forecast count");
        return hourlyForecastItems.size();
    }

    public boolean isRainChanceDisplayedForHour(int hourIndex) {
        logger.info("Checking rain chance for hour index: {}", hourIndex);
        if (hourIndex < rainChanceValues.size()) {
            return isElementDisplayed(rainChanceValues.get(hourIndex));
        }
        return false;
    }

    public boolean isHumidityDisplayedForHour(int hourIndex) {
        logger.info("Checking humidity for hour index: {}", hourIndex);
        if (hourIndex < humidityValues.size()) {
            return isElementDisplayed(humidityValues.get(hourIndex));
        }
        return false;
    }

    public String getRainChanceForHour(int hourIndex) {
        logger.info("Getting rain chance for hour index: {}", hourIndex);
        if (hourIndex < rainChanceValues.size()) {
            return getElementText(rainChanceValues.get(hourIndex));
        }
        return null;
    }

    public String getHumidityForHour(int hourIndex) {
        logger.info("Getting humidity for hour index: {}", hourIndex);
        if (hourIndex < humidityValues.size()) {
            return getElementText(humidityValues.get(hourIndex));
        }
        return null;
    }

    public boolean isRainIconDisplayedForHour(int hourIndex) {
        logger.info("Checking rain icon for hour index: {}", hourIndex);
        if (hourIndex < rainIcons.size()) {
            return isElementDisplayed(rainIcons.get(hourIndex));
        }
        return false;
    }

    public boolean isHumidityIconDisplayedForHour(int hourIndex) {
        logger.info("Checking humidity icon for hour index: {}", hourIndex);
        if (hourIndex < humidityIcons.size()) {
            return isElementDisplayed(humidityIcons.get(hourIndex));
        }
        return false;
    }

    public boolean verifyNext6HoursDataDisplayed() {
        logger.info("Verifying next 6 hours data");
        int hoursToCheck = Math.min(6, hourlyForecastItems.size());
        
        for (int i = 0; i < hoursToCheck; i++) {
            boolean hasRainData = isRainChanceDisplayedForHour(i) || isRainIconDisplayedForHour(i);
            boolean hasHumidityData = isHumidityDisplayedForHour(i) || isHumidityIconDisplayedForHour(i);
            
            if (!hasRainData || !hasHumidityData) {
                logger.warn("Missing data for hour index: {}", i);
                return false;
            }
        }
        
        return true;
    }
}

