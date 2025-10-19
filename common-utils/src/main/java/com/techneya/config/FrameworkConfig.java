package com.techneya.config;

import org.aeonbits.owner.Config;

@Config.LoadPolicy(Config.LoadType.MERGE)
@Config.Sources({
    "system:properties",
    "system:env",
    "file:${user.dir}/config.properties"
})
public interface FrameworkConfig extends Config {
    
    @Key("base.url.api")
    @DefaultValue("https://api.zippopotam.us")
    String apiBaseUrl();
    
    @Key("base.url.web")
    @DefaultValue("https://subscribe.stctv.com/")
    String webBaseUrl();
    
    @Key("browser")
    @DefaultValue("chrome")
    String browser();
    
    @Key("headless")
    @DefaultValue("false")
    boolean headless();
    
    @Key("implicit.wait")
    @DefaultValue("10")
    int implicitWait();
    
    @Key("explicit.wait")
    @DefaultValue("15")
    int explicitWait();
    
    @Key("retry.count")
    @DefaultValue("1")
    int retryCount();
    
    @Key("screenshot.on.failure")
    @DefaultValue("true")
    boolean screenshotOnFailure();
    
    @Key("appium.server.url")
    @DefaultValue("http://127.0.0.1:4723")
    String appiumServerUrl();
    
    @Key("platform.name")
    @DefaultValue("Android")
    String platformName();
    
    @Key("device.name")
    @DefaultValue("emulator-5554")
    String deviceName();
    
    @Key("app.package")
    @DefaultValue("com.info.weather.forecast")
    String appPackage();
    
    @Key("app.activity")
    @DefaultValue("com.info.weather.forecast.MainActivity")
    String appActivity();
    
    @Key("automation.name")
    @DefaultValue("UiAutomator2")
    String automationName();
}

