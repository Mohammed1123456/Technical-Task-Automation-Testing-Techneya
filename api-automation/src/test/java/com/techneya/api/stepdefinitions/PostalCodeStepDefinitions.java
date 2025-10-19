package com.techneya.api.stepdefinitions;

import com.techneya.api.models.ZipCodeResponse;
import com.techneya.api.services.PostalCodeService;
import io.cucumber.java.en.*;
import io.restassured.response.Response;

import static org.assertj.core.api.Assertions.*;
import static org.hamcrest.Matchers.*;

/**
 * Step Definitions for Postal Code API Feature
 * Implements BDD steps with Service Object Pattern
 */
public class PostalCodeStepDefinitions {
    
    private PostalCodeService postalCodeService;
    private Response response;
    private ZipCodeResponse zipCodeResponse;
    
    public PostalCodeStepDefinitions() {
        this.postalCodeService = new PostalCodeService();
    }
    
    @Given("the Zippopotam API is available")
    public void theZippopotamAPIIsAvailable() {
        assertThat(postalCodeService).isNotNull();
    }
    
    @When("I request postal code information for country {string} and postal code {string}")
    public void iRequestPostalCodeInformation(String country, String postalCode) {
        response = postalCodeService.getPostalCodeInfo(country, postalCode);
        if (response.getStatusCode() == 200) {
            zipCodeResponse = response.as(ZipCodeResponse.class);
        }
    }
    
    @Then("the response status code should be {int}")
    public void theResponseStatusCodeShouldBe(int expectedStatusCode) {
        assertThat(response.getStatusCode())
            .as("Response status code")
            .isEqualTo(expectedStatusCode);
    }
    
    @Then("the response should contain country {string}")
    public void theResponseShouldContainCountry(String expectedCountry) {
        assertThat(zipCodeResponse.getCountry())
            .as("Country name")
            .isEqualTo(expectedCountry);
    }
    
    @Then("the response should contain country abbreviation {string}")
    public void theResponseShouldContainCountryAbbreviation(String expectedAbbreviation) {
        assertThat(zipCodeResponse).isNotNull();
        assertThat(zipCodeResponse.getCountryAbbreviation())
            .as("Country abbreviation")
            .isEqualTo(expectedAbbreviation);
    }
    
    @Then("the response should contain postal code {string}")
    public void theResponseShouldContainPostalCode(String expectedPostalCode) {
        assertThat(zipCodeResponse).isNotNull();
        assertThat(zipCodeResponse.getPostCode())
            .as("Postal code")
            .isEqualTo(expectedPostalCode);
    }
    
    @Then("the response should contain place name {string}")
    public void theResponseShouldContainPlaceName(String expectedPlaceName) {
        assertThat(zipCodeResponse).isNotNull();
        assertThat(zipCodeResponse.getPlaces())
            .as("Places list")
            .isNotEmpty();
        
        assertThat(zipCodeResponse.getPlaces().get(0).getPlaceName())
            .as("First place name")
            .isEqualTo(expectedPlaceName);
    }
    
    @Then("the response should have at least {int} places")
    public void theResponseShouldHaveAtLeastPlaces(int minPlaces) {
        assertThat(zipCodeResponse).isNotNull();
        assertThat(zipCodeResponse.getPlaces())
            .as("Number of places")
            .hasSizeGreaterThanOrEqualTo(minPlaces);
    }
    
    @Then("the response should contain field {string}")
    public void theResponseShouldContainField(String fieldName) {
        response.then().body("$", hasKey(fieldName));
    }
    
    @Then("the response places should contain field {string}")
    public void theResponsePlacesShouldContainField(String fieldName) {
        response.then().body("places[0]", hasKey(fieldName));
    }
    
    @Then("the response time should be less than {long} milliseconds")
    public void theResponseTimeShouldBeLessThanMilliseconds(long maxTime) {
        long responseTime = response.getTime();
        assertThat(responseTime)
            .as("Response time")
            .isLessThan(maxTime);
    }
    
    @Then("the response content type should be {string}")
    public void theResponseContentTypeShouldBe(String expectedContentType) {
        String actualContentType = response.getContentType();
        assertThat(actualContentType)
            .as("Content type")
            .containsIgnoringCase(expectedContentType);
    }
    
    @Then("the response should contain country {string} if status is {int}")
    public void theResponseShouldContainCountryIfStatusIs(String expectedCountry, int statusCode) {
        if (response.getStatusCode() == statusCode) {
            assertThat(zipCodeResponse.getCountry()).isEqualTo(expectedCountry);
    }
    }
    
    @Then("all places should have valid latitude")
    public void allPlacesShouldHaveValidLatitude() {
        assertThat(zipCodeResponse).isNotNull();
        assertThat(zipCodeResponse.getPlaces()).isNotEmpty();
        
        zipCodeResponse.getPlaces().forEach(place -> {
            assertThat(place.getLatitude())
                .as("Latitude for " + place.getPlaceName())
                .isNotNull()
                .isNotEmpty();
        });
    }
    
    @Then("all places should have valid longitude")
    public void allPlacesShouldHaveValidLongitude() {
        assertThat(zipCodeResponse).isNotNull();
        assertThat(zipCodeResponse.getPlaces()).isNotEmpty();
        zipCodeResponse.getPlaces().forEach(place -> {
            assertThat(place.getLongitude())
                .as("Longitude for " + place.getPlaceName())
                .isNotNull()
                .isNotEmpty();
        });
    }
    
    @Then("all places should have place name")
    public void allPlacesShouldHavePlaceName() {
        assertThat(zipCodeResponse).isNotNull();
        assertThat(zipCodeResponse.getPlaces()).isNotEmpty();
        
        zipCodeResponse.getPlaces().forEach(place -> {
            assertThat(place.getPlaceName())
                .as("Place name")
                .isNotNull()
                .isNotEmpty();
        });
    }
}

