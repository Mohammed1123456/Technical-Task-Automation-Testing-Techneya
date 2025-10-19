package com.techneya.mobile.driver;

import com.techneya.config.ConfigFactory;
import com.techneya.config.FrameworkConfig;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;


public class DriverManager {
    
    private static final Logger logger = LogManager.getLogger(DriverManager.class);
    private static final ThreadLocal<AppiumDriver> driver = new ThreadLocal<>();
    private static final FrameworkConfig config = ConfigFactory.getConfig();
    
    private DriverManager() {
        // Private constructor
    }

    /**
     * Initialize Appium driver for Android
     */
    public static void initializeDriver() {
        logger.info("Initializing Appium driver");
        
        try {
            UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName(config.platformName())
                .setDeviceName(config.deviceName())
                .setAppPackage(config.appPackage())
                .setAppActivity(config.appActivity())
                .setAutomationName(config.automationName())
                .setNoReset(true)  // Don't reset app state
                .setFullReset(false); // Don't uninstall app
            
            URL serverUrl = new URL(config.appiumServerUrl());
            AndroidDriver androidDriver = new AndroidDriver(serverUrl, options);
            driver.set(androidDriver);

        } catch (MalformedURLException e) {
            logger.error("Invalid Appium server URL: {}", config.appiumServerUrl(), e);
            throw new RuntimeException("Failed to initialize Appium driver", e);
        }
    }

    /**
     * Get current driver instance
     */
    public static AppiumDriver getDriver() {
        if (driver.get() == null) {
            throw new IllegalStateException("Driver is not initialized. Call initializeDriver() first.");
        }
        return driver.get();
    }

    /**
     * Quit driver and clean up
     */
    public static void quitDriver() {
        if (driver.get() != null) {
            logger.info("Quitting Appium driver");
            driver.get().quit();
            driver.remove();
        }
    }
}

