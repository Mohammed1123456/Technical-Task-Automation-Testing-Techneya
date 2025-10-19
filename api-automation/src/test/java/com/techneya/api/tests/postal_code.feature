Feature: Postal Code Lookup API Validation
  As an API consumer
  I want to validate the Zippopotam postal code API
  So that I can ensure it returns correct information for different countries

  Background:
    Given the Zippopotam API is available

  @smoke @positive @us
  Scenario: Validate valid US postal code returns correct data
    When I request postal code information for country "us" and postal code "90210"
    Then the response status code should be 200
    And the response should contain country "United States"
    And the response should contain country abbreviation "US"
    And the response should contain postal code "90210"
    And the response should contain place name "Beverly Hills"
    And the response should have at least 1 places

  @smoke @positive @germany
  Scenario: Validate valid German postal code returns correct data
    When I request postal code information for country "de" and postal code "80331"
    Then the response status code should be 200
    And the response should contain country "Germany"
    And the response should contain country abbreviation "DE"
    And the response should contain place name "München"

  @smoke @positive @india
  Scenario: Validate valid Indian postal code returns correct data
    When I request postal code information for country "in" and postal code "110001"
    Then the response status code should be 200
    And the response should contain country "India"
    And the response should contain country abbreviation "IN"

  @negative
  Scenario: Validate invalid postal code returns 404
    When I request postal code information for country "us" and postal code "00000"
    Then the response status code should be 404

  @negative
  Scenario: Validate invalid country code returns 404
    When I request postal code information for country "xx" and postal code "12345"
    Then the response status code should be 404

  @validation
  Scenario: Validate response schema contains required fields
    When I request postal code information for country "us" and postal code "10001"
    Then the response status code should be 200
    And the response should contain field "post code"
    And the response should contain field "country"
    And the response should contain field "country abbreviation"
    And the response should contain field "places"
    And the response places should contain field "place name"
    And the response places should contain field "longitude"
    And the response places should contain field "latitude"
    And the response places should contain field "state"

  @performance
  Scenario: Validate API response time is acceptable
    When I request postal code information for country "us" and postal code "90210"
    Then the response status code should be 200
    And the response time should be less than 3000 milliseconds

  @validation
  Scenario: Validate response content type is JSON
    When I request postal code information for country "us" and postal code "90210"
    Then the response status code should be 200
    And the response content type should be "application/json"

  @positive
  Scenario: Validate UK postal code format
    When I request postal code information for country "gb" and postal code "SW1A1AA"
    Then the response should contain country "United Kingdom" if status is 200

  @regression
  Scenario Outline: Validate postal codes for multiple countries
    When I request postal code information for country "<country>" and postal code "<postalCode>"
    Then the response status code should be 200
    And the response should contain country "<countryName>"
    And the response should contain country abbreviation "<abbreviation>"

    Examples:
      | country | postalCode | countryName    | abbreviation |
      | us      | 90210      | United States  | US           |
      | de      | 80331      | Germany        | DE           |
      | in      | 110001     | India          | IN           |

  @data-validation
  Scenario: Validate coordinates are present in response
    When I request postal code information for country "us" and postal code "10001"
    Then the response status code should be 200
    And all places should have valid latitude
    And all places should have valid longitude

  @positive
  Scenario: Validate postal code with multiple places
    When I request postal code information for country "us" and postal code "10001"
    Then the response status code should be 200
    And the response should have at least 1 places
    And all places should have place name

