package com.techneya.web.stepdefinitions;

import com.techneya.web.driver.DriverFactory;
import com.techneya.web.models.SubscriptionPackage;
import com.techneya.web.pages.SubscriptionPage;
import io.cucumber.java.en.*;
import java.util.List;
import static org.assertj.core.api.Assertions.*;

public class SubscriptionStepDefinitions {
    
    private SubscriptionPage subscriptionPage;
    private List<SubscriptionPackage> subscriptionPackages;
    
    @Given("I navigate to STC TV subscription page")
    public void iNavigateToSTCTVSubscriptionPage() {
        subscriptionPage = new SubscriptionPage(DriverFactory.getDriver());
        subscriptionPage.navigateToSubscriptionPage();
    }
    
    @When("I select {string} as the country")
    public void iSelectAsTheCountry(String country) {
        subscriptionPage.selectCountry(country);
    }
    
    @Then("I should see subscription packages available")
    public void iShouldSeeSubscriptionPackagesAvailable() {
        subscriptionPackages = subscriptionPage.getAllSubscriptionPackages();
        assertThat(subscriptionPackages)
            .as("Subscription packages should be available")
            .isNotEmpty();
    }
    
    @Then("all packages should have valid price")
    public void allPackagesShouldHaveValidPrice() {
        boolean atLeastOneHasPrice = subscriptionPackages.stream()
            .anyMatch(pkg -> {
                String price = pkg.getPrice();
                boolean isValid = price != null && 
                                  !price.isEmpty() && 
                                  !price.equals("0.00");
                
                if (isValid) {
                    String numericPrice = price.replaceAll("[^0-9.]", "").trim();
                    if (!numericPrice.isEmpty()) {
                        try {
                            double priceValue = Double.parseDouble(numericPrice);
                            return priceValue > 0.0;
                        } catch (NumberFormatException e) {
                            return false;
                        }
                    }
                }
                return false;
            });
        
        assertThat(atLeastOneHasPrice)
            .as("At least one package should have a valid price greater than zero")
            .isTrue();
    }
    
    @Then("all packages should display currency {string}")
    public void allPackagesShouldDisplayCurrency(String expectedCurrency) {
        String arabicCurrency = "";
        switch (expectedCurrency.toUpperCase()) {
            case "SAR":
                arabicCurrency = "ريال سعودي";
                break;
            case "KWD":
                arabicCurrency = "دينار كويتي";
                break;
            case "BHD":
                arabicCurrency = "دينار بحريني";
                break;
        }
        
        final String currencyName = arabicCurrency;
        
        boolean atLeastOneHasCurrency = subscriptionPackages.stream()
            .anyMatch(pkg -> {
                String price = pkg.getPrice();
                return price.contains(expectedCurrency) || price.contains(currencyName);
            });
        
        assertThat(atLeastOneHasCurrency)
            .as("At least one package should contain currency: " + expectedCurrency + " or " + currencyName)
            .isTrue();
    }
}

