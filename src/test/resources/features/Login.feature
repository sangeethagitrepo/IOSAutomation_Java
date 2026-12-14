@login
Feature: Validate the Login

  @logincomponents @positive
  Scenario: Verify Login screen components
    Given user launches the ios application
    When the user clicks on Hamburger on the home screen
    Then the guest user is redirected to the Hamburger screen
    And the user clicks on the Login button from the hamburger menu
    Then the user clicks on the Login button on the register screen
    Then user verifies all component in Login screen

  @loginredirections @positive
  Scenario: Verify Login screen navigation
    Given user launches the ios application
    When the user clicks on Hamburger on the home screen
    Then the guest user is redirected to the Hamburger screen
    And the user clicks on the Login button from the hamburger menu
    Then the user clicks on the Login button on the register screen
    And the user clicks on the back button
    Then the guest user is redirected to the Hamburger screen
    And the user clicks on the Login button from the hamburger menu
    And the user clicks on the back button

  @loginuservaliddata @positive
  Scenario Outline: Verify login with valid mobile number
    Given user launches the ios application
    When the user clicks on Hamburger on the home screen
    Then the guest user is redirected to the Hamburger screen
    And the user clicks on the Login button from the hamburger menu
    Then the user clicks on the Login button on the register screen
    When the user enter value in login screen "<code>" "<mobile>"
    And the user clicks on the SMS for OTP
    Then the user click on Next button
    Then the OTP screen is displayed for the registered number
    Examples:
      | code | mobile    |
      | 971  | 541422391 |
#  503405231

  @loginuserinvaliddata @negative
  Scenario Outline: Verify login validation message
    Given user launches the ios application
    When the user clicks on Hamburger on the home screen
    Then the guest user is redirected to the Hamburger screen
    And the user clicks on the Login button from the hamburger menu
    Then the user clicks on the Login button on the register screen
    When the user enter value in login screen "<code>" "<mobile>"
    And the user clicks on the SMS for OTP
    Then the user click on Next button
    Then the user sees the error message "<expectedError>"
    Examples:
      | code | mobile     | expectedError              |
      |      |            | Please Enter Country Code. |
      |      | 8889994576 | Please Enter Country Code. |
      | 971  |            | Enter Valid mobile number  |
      | 971  | 8889       | Enter Valid mobile number  |

  @loginuserexistinguserotpscreen @positive
  Scenario Outline: Verify OTP screen for existing user
    Given user launches the ios application
    When the user clicks on Hamburger on the home screen
    Then the guest user is redirected to the Hamburger screen
    And the user clicks on the Login button from the hamburger menu
    Then the user clicks on the Login button on the register screen
    When the user enter value in login screen "<code>" "<mobile>"
    And the user clicks on the SMS for OTP
    Then the user click on Next button
    Then the OTP screen is displayed for the registered number
    Examples:
      | code | mobile    |
      | 971  | 541422391 |

  @loginuserexistinguserotpclose @positive
  Scenario Outline: Verify mobile number after closing OTP screen
    Given user launches the ios application
    When the user clicks on Hamburger on the home screen
    Then the guest user is redirected to the Hamburger screen
    And the user clicks on the Login button from the hamburger menu
    Then the user clicks on the Login button on the register screen
    When the user enter value in login screen "<code>" "<mobile>"
    And the user clicks on the SMS for OTP
    Then the user click on Next button
    Then the OTP screen is displayed for the registered number
    And the user verifies the OTP timer is running and closes the popup
    Examples:
      | code | mobile    |
      | 971  | 541422391 |

   @loginusersamenumberregister @positive
  Scenario Outline: Verify mobile number when switching to New User
    Given user launches the ios application
    When the user clicks on Hamburger on the home screen
    Then the guest user is redirected to the Hamburger screen
    And the user clicks on the Login button from the hamburger menu
    Then the user clicks on the Login button on the register screen
    When the user enter value in login screen "<code>" "<mobile>"
    And the user clicks on the SMS for OTP
     Then the user click on Next button
    And the user verifies the OTP timer is running and closes the popup
    And the user clicks on the New User button
     Then the user should see the same number on the login screen

    Examples:
      | code | mobile    |
      | 971  | 541422391 |

  @loginexistingusermaxattempterrmsg @positive
  Scenario Outline: Verify maximum OTP attempt error
    Given user launches the ios application
    When the user clicks on Hamburger on the home screen
    Then the guest user is redirected to the Hamburger screen
    And the user clicks on the Login button from the hamburger menu
    Then the user clicks on the Login button on the register screen
    When the user enter value in login screen "<code>" "<mobile>"
    And the user clicks on the SMS for OTP
    Then the user click on Next button
    Then the user sees the error message "<expectedError>"

    Examples:
      | code | mobile    | expectedError                                    |
      | 971  | 541422391 | Maximum attempt reached! Please try the next day |