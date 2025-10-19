Feature: STC TV Subscription Package Validation
  As a user
  I want to validate subscription packages across different countries
  So that I can ensure correct pricing and package information is displayed

  Background:
    Given I navigate to STC TV subscription page

  @smoke @saudi
  Scenario: Validate subscription packages for Saudi Arabia
    When I select "Saudi Arabia" as the country
    Then I should see subscription packages available
    And all packages should have valid price
    And all packages should display currency "SAR"

  @smoke @kuwait
  Scenario: Validate subscription packages for Kuwait
    When I select "Kuwait" as the country
    Then I should see subscription packages available
    And all packages should have valid price
    And all packages should display currency "KWD"

  @smoke @bahrain
  Scenario: Validate subscription packages for Bahrain
    When I select "Bahrain" as the country
    Then I should see subscription packages available
    And all packages should have valid price
    And all packages should display currency "BHD"

  @regression
  Scenario Outline: Validate subscription details for <country>
    When I select "<country>" as the country
    Then I should see subscription packages available
    And all packages should display currency "<currency>"

    Examples:
      | country       | currency |
      | Saudi Arabia  | SAR      |
      | Kuwait        | KWD      |
      | Bahrain       | BHD      |

