@filter
Feature: Validate the Home page

  @filtercomponent
  Scenario Outline: Verify the filter screeen component for "<city>"
    Given user launches the ios application
    Then user verifies landed "<city>"
    When the user clicks  on "<tile>" on the home screen
    And the user clicks on the filter button
    Then user verifies all component in filter screen

    Examples:
      | city  | tile    |
      | Dubai |Monthly |

  @applyfilter
  Scenario Outline: Verify the car is displayed for applied filter
    Given user launches the ios application
#    Then user verifies landed "<city>"
    When the user clicks  on "<tile>" on the home screen
    And the user clicks on the filter button
    When the user enter price range min "<min>" and max "<max>"
    When the user select the category "<category>"
    When the user select the deposit "<deposit>"
    When the user select the sort "<sort>"
#    And the user enter the brand "Audi"
    And the user selects brand "<brand>" and check it reflects
    And the user clicks on Apply filter button
    Then the user verifies the selected filter "<min>" "<max>" "<category>" "<deposit>" "<sort>" "<brand>" is applied in fleetlist screen
    Then the user validate the filter match "<displaybrand>"
    And the user all remove filter in fleetlist screen

    Examples:
      | city  | min  | max  | tile    | category | deposit      | sort        | brand | displaybrand |
      | Dubai | 1150 | 6500 | Monthly | Luxury   | With Deposit | Low To High | Audi  | Audi Q5      |


  @clearfilter
  Scenario Outline: Verify the applied filter is clearable
    Given user launches the ios application
#    Then user verifies landed "<city>"
    When the user clicks  on "<tile>" on the home screen
    And the user clicks on the filter button
    When the user enter price range min "<min>" and max "<max>"
    When the user select the category "<category>"
    When the user select the deposit "<deposit>"
    When the user select the sort "<sort>"
#    And the user enter the brand "Audi"
    And the user selects brand "<brand>" and check it reflects
    And the user clicks on Clear filter button

    Examples:
      | city  | min  | max  | tile    | category | deposit      | sort        | brand |
      | Dubai | 1150 | 6500 | Monthly | Luxury   | With Deposit | Low To High | Audi  |

  @filterredirection
  Scenario Outline: Verify the user landed in current location
    Given user launches the ios application
#    Then user verifies landed "<city>"
    When the user clicks  on "<tile>" on the home screen
    And the user clicks on the filter button
    When the user clicks on Hamburger on the home screen
    Then the guest user is redirected to the Hamburger screen
    Examples:
      | city  | tile    |
      | Dubai | Monthly |

  @searchcarfleet
  Scenario Outline: Verify the user landed in current location
    Given user launches the ios application
#    Then user verifies landed "<city>"
    When the user clicks  on "<tile>" on the home screen
    And user search the "<car>" and check if it displays car
    Examples:
      | city  | car             | tile    |
      | Dubai | Geely Monjaro _ | Monthly |


    #Feature: Validate the FleetListPage
#  Scenario: Verify the user landed in iOS application
#    Given user launches the ios application
#    When user enters the pickup location "Heathrow Airport"
#    And user enters valid driver age "28"
#    Then user searches available cars
#    And check the user landed in car fleetlist screen
#
#    When the user clicks on the filter button
#    And the user selects brand "<brand>" and check it reflects
#    And the user clicks on Apply filter button
#    Then the fleet list should display "Ford Transit Custom(M)" matching the selected filters
#    Then store the "Ford Transit Custom(M)" car details from fleet list
#
#    When the user clicks on the filter button
#    When the user clicks clear filters
#    Then all filters should be removed
#
#    When the user clicks on the filter button
#    And the user selects brand "<brand>" and check it reflects
#    And the user clicks on Apply filter button
#    Then the fleet list should display "Ford Transit Custom(M)" matching the selected filters
#
#    When the user clicks similar for car "Ford Transit Custom(M)"
#    Then similar fleets should be displayed
#
#    When the user clicks miles for car "Ford Transit Custom(M)"
#    Then the map should appear with car details and book now option
#
#    When the user selects car "Ford Ranger"
#    Then the user should be redirected to the login page