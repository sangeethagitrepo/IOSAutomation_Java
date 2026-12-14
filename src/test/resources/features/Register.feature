@Register
Feature: Registration screen

  @regsitercomponents @positive @test
  Scenario Outline: Verify registration screen components
    Given user launches the ios application
    When the user clicks on Monthly on the home screen
    And user search the "<car>" and check if it displays car
    And the user click on select button
    Then user verifies all component in register screen

    Examples:
      | city  | car   |
      | Dubai | MG 3_ |

  @regsiterredirections @positive
  Scenario Outline: Verify registration screen navigation
    Given user launches the ios application
    When the user clicks on Monthly on the home screen
    And user search the "<car>" and check if it displays car
    And the user click on select button
    When the user clicks on the Login button on the register screen
    Then the user is redirected to the Login screen
    And the user clicks on the New User button
    When the user clicks on Hamburger on the home screen
    Then the guest user is redirected to the Hamburger screen

    Examples:
      | city  | car   |
      | Dubai | MG 3_ |

  @registernewuserinvaliddata @negative
  Scenario Outline: Verify registration validation message "<expectedError>"
    Given user launches the ios application
    When the user clicks on Monthly on the home screen
#    And user search the "<car>" and check if it displays car
    And the user click on select button
    When the user enter value in register screen "<first>" "<last>" "<gender>" "<code>" "<mobile>" "<email>" "<dob>"
    And the user click on TC checkbox
    Then the user click on Next button
    Then the user sees the error message "<expectedError>"

    Examples:
      | car   | first | last | gender | code | mobile     | email                           | dob        | expectedError                     |
      | MG 3_ |       | book | Female | 971  | 9090909877 | testbookautomationuae@gmail.com | 20/10/2000 | Enter First Name                  |
      | MG 3_ | test  |      | Female | 971  | 9090909877 | testbookautomationuae@gmail.com | 20/10/2000 | Enter Last Name                   |
      | MG 3_ | Test  | book | Female |      | 9090909877 | testbookautomationuae@gmail.com | 20/10/2000 | Enter Country code                |
      | MG 3_ | Test  | book | Female | 971  |            | testbookautomationuae@gmail.com | 20/10/2000 | Enter Mobile Number               |
      | MG 3_ | Test  | book | Female | 971  | 9090909877 |                                 | 20/10/2000 | Enter Valid Email Id              |
      | MG 3_ | Test  | book | Female | 971  | 9090909877 | testbookautomationuae@gmail.com |            | Please Enter Valid Date of Birth. |
      | MG 3_ | Test  | book | Female | 971  | 9090909877 | test$2@gmail.com                | 20/10/2000 | Enter Valid Email Id              |
      | MG 3_ | Test  | book | Female | 971  | 9090909877 | testbookautomationuae@gmail.com | 20/10/2020 | Please Enter Valid Date of Birth. |
      | MG 3_ | Test  | book | Female | 971  | 9090909877 | testbookautomationuae@gmail.com | 20/10/1950 | Please Enter Valid Date of Birth. |
      | MG 3_ | Test  | book | Female | 971  | 9090909877 | testbookautomationuae@gmail.com | 20/13/2000 | Please Enter Valid Date of Birth. |
      | MG 3_ | Test  | book | Female | 971  | 9090909877 | testbookautomationuae@gmail.com | 36/10/2000 | Please Enter Valid Date of Birth. |
      | MG 3_ | Test  | book | Female | 971  | 9090909877 | testbook@g.com                  | 20/10/2000 | Invalid Email ID                  |
      | MG 3_ | Test  | book | Female | 971  | 97972      | testbookautomationuae@gmail.com | 20/10/2000 | Enter Valid Mobile Number         |


  @registernewuserTCerror @negative
  Scenario Outline: Verify the user get to see valid error message for Terms and Conditions
    Given user launches the ios application
    When the user clicks on Monthly on the home screen
    And user search the "<car>" and check if it displays car
    And the user click on select button
    When the user enter value in register screen "<first>" "<last>" "<gender>" "<code>" "<mobile>" "<email>" "<dob>"
    Then the user click on Next button
    Then the user sees the error message "<expectedError>"
    Examples:
      | city  | car   | first | last | gender | code | mobile     | email                           | dob        | expectedError                                           |
      | Dubai | MG 3_ | Test  | book | Female | 971  | 9090909877 | testbookautomationuae@gmail.com | 20/10/2000 | Please complete all required fields and agree to terms. |


  @registerexistingusersamenumberLogin @positive
  Scenario Outline: Verify navigation for an existing user registration
    Given user launches the ios application
    When the user clicks on Monthly on the home screen
    And user search the "<car>" and check if it displays car
    And the user click on select button
    When the user enter value in register screen "<first>" "<last>" "<gender>" "<code>" "<email>" "<dob>"
    And the user click on TC checkbox
    Then the user clicks on the Login button on the register screen
    Then the user should see the same registered number on the login screen

    Examples:
      | city  | car   | first | last | gender | code | email                           | dob        |
      | Dubai | MG 3_ | Test  | book | Female | 971  | testbookautomationuae@gmail.com | 20/10/2000 |


  @registerexistinguserotpscreen @positive
  Scenario Outline: Verify OTP screen for an existing user registration
    Given user launches the ios application
    When the user clicks on Monthly on the home screen
    And user search the "<car>" and check if it displays car
    And the user click on select button
    When the user enter value in register screen "<first>" "<last>" "<gender>" "<code>" "<mobile>" "<email>" "<dob>"
    And the user click on TC checkbox
    Then the user click on Next button
    Then the OTP screen is displayed for the registered number

    Examples:
      | city  | car   | first | last | gender | code | mobile    | email                           | dob        |
      | Dubai | MG 3_ | Test  | book | Female | 971  | 541422391 | testbookautomationuae@gmail.com | 20/10/2000 |


  @registerexistingusererrmsg @positive
  Scenario Outline:Verify user already existing validation message
    Given user launches the ios application
    When the user clicks on Monthly on the home screen
    And user search the "<car>" and check if it displays car
    And the user click on select button
    When the user enter value in register screen "<first>" "<last>" "<gender>" "<code>" "<mobile>" "<email>" "<dob>"
    And the user click on TC checkbox
    Then the user click on Next button
    Then the user sees the error message "<expectedError>"

    Examples:
      | city  | car   | first | last | gender | code | mobile    | email                           | dob        | expectedError              |
      | Dubai | MG 3_ | Test  | book | Female | 971  | 541422391 | testbookautomationuae@gmail.com | 20/10/2000 | Your account already exist |

  @registerexistinguserotpcloseandregister @positive
  Scenario Outline: Verify registration screen after closing OTP screen
    Given user launches the ios application
    When the user clicks on Monthly on the home screen
    And user search the "<car>" and check if it displays car
    And the user click on select button
    When the user enter value in register screen "<first>" "<last>" "<gender>" "<code>" "<mobile>" "<email>" "<dob>"
    And the user click on TC checkbox
    Then the user click on Next button
    Then the OTP screen is displayed for the registered number
    And the user verifies the OTP timer is running and closes the popup
    Then the user should see the same number on the register screen

    Examples:
      | city  | car   | first | last | gender | code | mobile    | email                           | dob        |
      | Dubai | MG 3_ | Test  | book | Female | 971  | 541422391 | testbookautomationuae@gmail.com | 20/10/2000 |

  @registernewuservaliddata @positive
  Scenario Outline: Verify registration with valid user details
    Given user launches the ios application
    When the user clicks on Monthly on the home screen
    And user search the "<car>" and check if it displays car
    And the user click on select button
    When the user enter value in register screen "<first>" "<last>" "<gender>" "<code>" "<email>" "<dob>"
    And the user click on TC button and close that
    And the user click on TC checkbox
    Then the user click on Next button

    Examples:
      | city  | car   | first | last | gender | code | email                           | dob        |
      | Dubai | MG 3_ | Test  | book | Female | 971  | testbookautomationuae@gmail.com | 20/10/2000 |

  @registeruserlogout @positive
  Scenario Outline: Verify logout for registered user
    Given user launches the ios application
    When the user clicks on Monthly on the home screen
    And user search the "<car>" and check if it displays car
    And the user click on select button
    When the user enter value in register screen "<first>" "<last>" "<gender>" "<code>" "<email>" "<dob>"
    And the user click on TC button and close that
    And the user click on TC checkbox
    Then the user click on Next button

    Examples:
      | city  | car   | first | last | gender | code | email                           | dob        |
      | Dubai | MG 3_ | Test  | book | Female | 971  | testbookautomationuae@gmail.com | 20/10/2000 |

  @registerexistingusermaxattempterrmsg @positive
  Scenario Outline: Verify maximum OTP attempt error
    Given user launches the ios application
    When the user clicks on Monthly on the home screen
    And user search the "<car>" and check if it displays car
    And the user click on select button
    When the user enter value in register screen "<first>" "<last>" "<gender>" "<code>" "<mobile>" "<email>" "<dob>"
    And the user click on TC checkbox
    Then the user click on Next button
    Then the OTP screen is displayed for the registered number
    Then the user clicks on the Login button on the register screen
    Then the user sees the error message "<expectedError>"

    Examples:
      | city  | car   | first | last | gender | code | mobile    | email                           | dob        | expectedError                                    |
      | Dubai | MG 3_ | Test  | book | Female | 971  | 541422391 | testbookautomationuae@gmail.com | 20/10/2000 | Maximum attempt reached! Please try the next day |