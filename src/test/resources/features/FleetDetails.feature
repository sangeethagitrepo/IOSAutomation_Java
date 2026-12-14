@fleetdetail
Feature: Fleet list car search

  @Monthlycomponent
  Scenario Outline: Verify the user can search a car in fleet list
    Given user launches the ios application
    When the user clicks  on "<tile>" on the home screen
    Then user verifies all component in monthly fleetlist screen
    Examples:
      | city  | tile    |
      | Dubai | Monthly |