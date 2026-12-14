@monthlyfleetlist
Feature: Fleet list car search

  @Personalcomponent
  Scenario Outline: Verify the user can search a car in fleet list
    Given user launches the ios application
    When the user clicks  on "<tile>" on the home screen
    Then user verifies all component in "<tile>" fleetlist screen
    Examples:
      | city  | tile    |
      | Dubai | Personal |

  @Monthlycarsearch
  Scenario Outline: Verify the user can search a car in fleet list
    Given user launches the ios application
    When the user clicks  on "<tile>" on the home screen
    And user search the "<car>" and check if it displays car
    Examples:
      | city  | tile    | car             |
      | Dubai | Personal | Geely Monjaro _ |

  @Monthlysearchcarcomponents
  Scenario Outline: Verify the user can search a car in fleet list
    Given user launches the ios application
    When the user clicks  on "<tile>" on the home screen
    And user search the "<car>" and check if it displays car
    Then user verifies all component in "<tile>" fleetlist screen

    Examples:
      | city  | tile    | car             |
      | Dubai | Personal | Geely Monjaro _ |

  @Monthlysearchcarsimilar
  Scenario Outline: Verify the user can search a car in fleet list
    Given user launches the ios application
    When the user clicks  on "<tile>" on the home screen
    And user search the "<car>" and check if it displays car
    Then user verifies all component in "<tile>" fleetlist screen
    And the user clicks on the similar button
    Then the user verifies the similar fleet details pop up is displayed

    Examples:
      | city  | tile    | car             |
      | Dubai | Personal | Geely Monjaro _ |

  @fleetdetailbyregister @positive
  Scenario Outline: Verify the user can search a car in fleet list
    Given user launches the ios application
    When the user clicks  on "<tile>" on the home screen
    And user search the "<car>" and check if it displays car
    And the user click on select button
    When the user enter value in register screen "<first>" "<last>" "<gender>" "<code>" "<email>" "<dob>"
    And the user click on TC checkbox
    Then the user click on Next button
    Then verifies the user lands on fleet details screen "<car>"

    Examples:
      | city  | tile    | car             | first | last | gender | code | email                           | dob        |
      | Dubai | Personal | Geely Monjaro _ | Test  | book | Female | 971  | testbookautomationuae@gmail.com | 20/10/2000 |

  @fleetdetailbylogin @positive
  Scenario Outline: Verify the Login page
    Given user launches the ios application
    When the user clicks  on "<tile>" on the home screen
    And user search the "<car>" and check if it displays car
    And the user click on select button
    Then the user clicks on the Login button on the register screen
    When the user enter value in login screen "<code>" "<mobile>"
    And the user clicks on the SMS for OTP
    Then the user click on Next button
    Then the OTP screen is displayed for the registered number
    And the user enter otp "<otp>" in login screen
    Examples:
      | car             | tile    |  | code | mobile      | otp |
      | Geely Monjaro _ | Personal |  | 000  | 12345678900 |     |