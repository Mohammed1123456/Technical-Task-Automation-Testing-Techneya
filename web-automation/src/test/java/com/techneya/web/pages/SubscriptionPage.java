package com.techneya.web.pages;

import com.techneya.config.ConfigFactory;
import com.techneya.web.models.SubscriptionPackage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class SubscriptionPage extends BasePage {
    
    @FindBy(xpath = "//a[contains(@href, '/sa') or contains(@href, '/saudi') or contains(@href, 'country=sa')]")
    private WebElement saudiArabiaLink;
    
    @FindBy(xpath = "//a[contains(@href, '/kw') or contains(@href, '/kuwait') or contains(@href, 'country=kw')]")
    private WebElement kuwaitLink;
    
    @FindBy(xpath = "//a[contains(@href, '/bh') or contains(@href, '/bahrain') or contains(@href, 'country=bh')]")
    private WebElement bahrainLink;
    
    @FindBy(css = "div[class*='plan'], div[class*='package'], div[class*='card']")
    private List<WebElement> allPackageCards;
    
    public SubscriptionPage(WebDriver driver) {
        super(driver);
    }
    
    public SubscriptionPage navigateToSubscriptionPage() {
        navigateTo(ConfigFactory.getConfig().webBaseUrl());
        return this;
    }
    
    public SubscriptionPage selectCountry(String country) {
        try {
            Thread.sleep(1000);
            
            WebElement countrySelectorButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id=\"wrapper\"]/header/div/div[2]/button")
            ));
            countrySelectorButton.click();
            
            Thread.sleep(1000);
            
            String countryLower = country.toLowerCase();
            WebElement countryOption = null;
            
            if (countryLower.contains("bahrain") || countryLower.contains("bh")) {
                countryOption = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//*[@id=\"bh-country-flag\"]/img")
                ));
            } else if (countryLower.contains("kuwait") || countryLower.contains("kw")) {
                countryOption = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//*[@id=\"kw-country-flag\"]")
                ));
            } else if (countryLower.contains("saudi") || countryLower.contains("sa") || countryLower.contains("ksa")) {
                countryOption = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//*[starts-with(@id, 'radix-')]/div/div/div[2]/div/div[3]")
                ));
            }
            
            if (countryOption != null) {
                countryOption.click();
                Thread.sleep(1000);
            }
            
        } catch (Exception e) {
            throw new RuntimeException("Error selecting country: " + e.getMessage(), e);
        }
        
        return this;
    }
    
    public List<SubscriptionPackage> getAllSubscriptionPackages() {
        List<SubscriptionPackage> packages = new ArrayList<>();
        
        try {
            WebDriverWait quickWait = new WebDriverWait(driver, Duration.ofSeconds(3));
            
            quickWait.until(driver -> {
                try {
                    List<WebElement> priceElements = driver.findElements(By.cssSelector("div[data-test-id='tier-price'] b"));
                    if (priceElements.isEmpty()) return false;
                    
                    for (WebElement priceEl : priceElements) {
                        String text = priceEl.getText();
                        if (text != null && !text.trim().isEmpty() && text.matches(".*\\d+.*")) {
                            return true;
                        }
                    }
                    return false;
                } catch (Exception e) {
                    return false;
                }
            });
            
            Thread.sleep(500);
            
            List<WebElement> packageElements = driver.findElements(By.cssSelector("div[class*='tier_tier']"));
            
            for (WebElement packageElement : packageElements) {
                try {
                    SubscriptionPackage pkg = extractPackageInfo(packageElement);
                    if (pkg != null) {
                        packages.add(pkg);
                    }
                } catch (Exception ignored) {
                }
            }
        } catch (Exception ignored) {
        }
        
        return packages;
    }
    
    private SubscriptionPackage extractPackageInfo(WebElement packageElement) {
        try {
            String packageName = extractPackageName(packageElement);
            String packageType = extractPackageType(packageElement);
            String price = extractPrice(packageElement);
            String currency = extractCurrency(price);
            
            return SubscriptionPackage.builder()
                .name(packageName)
                .type(packageType)
                .price(price)
                .currency(currency)
                .build();

        } catch (Exception e) {
            return null;
        }
    }
    
    private String extractPackageName(WebElement packageElement) {
        try {
            List<WebElement> titleElements = packageElement.findElements(By.tagName("strong"));
            if (!titleElements.isEmpty()) {
                String name = titleElements.get(0).getAttribute("textContent");
                if (name != null && !name.trim().isEmpty()) {
                    return name.trim();
                }
            }
        } catch (Exception ignored) {}
        return "Package";
    }
    
    private String extractPackageType(WebElement packageElement) {
        return "Standard";
    }
    
    private String extractPrice(WebElement packageElement) {
        try {
            List<WebElement> priceContainers = packageElement.findElements(
                By.cssSelector("div[data-test-id='tier-price']")
            );
            
            if (!priceContainers.isEmpty()) {
                WebElement priceContainer = priceContainers.get(0);
                
                List<WebElement> priceElements = priceContainer.findElements(By.tagName("b"));
                if (!priceElements.isEmpty()) {
                    String price = priceElements.get(0).getText().trim();
                    
                    List<WebElement> currencyElements = priceContainer.findElements(By.tagName("i"));
                    if (!currencyElements.isEmpty()) {
                        String currency = currencyElements.get(0).getText().trim();
                        return price + " " + currency;
                    }
                    
                    return price;
                }
            }
        } catch (Exception ignored) {
        }
        return "0.00";
    }
    
    private String extractCurrency(String price) {
        if (price.contains("ريال سعودي") || price.contains("SAR") || price.contains("ر.س")) {
            return "SAR";
        } else if (price.contains("دينار كويتي") || price.contains("KWD") || price.contains("د.ك")) {
            return "KWD";
        } else if (price.contains("دينار بحريني") || price.contains("BHD") || price.contains("د.ب")) {
            return "BHD";
        }
        
        try {
            String url = driver.getCurrentUrl();
            if (url.contains("/kw-")) return "KWD";
            if (url.contains("/bh-")) return "BHD";
            if (url.contains("/sa-")) return "SAR";
        } catch (Exception ignored) {}
        
        return "SAR";
    }
}
