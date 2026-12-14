@Offer
Feature: Validate the Offer page

  @offer
  Scenario Outline: Verify the user landed in current location
    Given user launches the ios application
    Then user verifies landed "<city>"
    Examples:
      | city  |
      | Dubai |