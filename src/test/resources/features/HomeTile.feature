@Home
Feature: Validate the Home page

  @countryandcitycheck @switch
  Scenario Outline: Verify the user landed in current location
    Given user launches the ios application
    Then user verifies landed "<city>"
    Examples:
      | city  |
      | Dubai |

  @countryswitchforUK @switch
  Scenario Outline: Verify the user switch the all <country> from change country screen and related <city>
    Given user launches the ios application
    When user verifies the landing screen city "<city>" for this "<country>"
    Then user verifies landed "<city>"
    Examples:
      | city       | country        |
      | London     | United Kingdom |
      | Birmingham | United Kingdom |
      | Manchester | United Kingdom |
      | Edinburgh  | United Kingdom |
      | Glasgow    | United Kingdom |
      | Leicester  | United Kingdom |
      | Liverpool  | United Kingdom |
      | Bristol    | United Kingdom |

  @countryswitchforUAE @switch
  Scenario Outline: Verify the user switch the all <country> from change country screen and related <city>
    Given user launches the ios application
    When user verifies the landing screen city "<city>" for this "<country>"
    Then user verifies landed "<city>"
    Examples:
      | city           | country              |
      | Dubai          | United Arab Emirates |
      | Abu Dhabi      | United Arab Emirates |
      | Sharjah        | United Arab Emirates |
      | Ras Al-Khaimah | United Arab Emirates |
      | Al Ain         | United Arab Emirates |
      | Fujairah       | United Arab Emirates |
      | Ajman          | United Arab Emirates |

  @countryswitchforKSA @switch
  Scenario Outline: Verify the user switch the all <country> from change country screen and related <city>
    Given user launches the ios application
    When user verifies the landing screen city "<city>" for this "<country>"
    Then user verifies landed "<city>"
    Examples:
      | city      | country                 |
      | Jeddah    | Kingdom of Saudi Arabia |
      | Riyadh    | Kingdom of Saudi Arabia |
      | Makkah    | Kingdom of Saudi Arabia |
      | Madinah   | Kingdom of Saudi Arabia |
      | Abha      | Kingdom of Saudi Arabia |
      | Dammam    | Kingdom of Saudi Arabia |
      | Alkhobar  | Kingdom of Saudi Arabia |
      | AL ahsa   | Kingdom of Saudi Arabia |
      | Hail      | Kingdom of Saudi Arabia |
      | Al Qassim | Kingdom of Saudi Arabia |
      | Tabuk     | Kingdom of Saudi Arabia |
      | Yanbu     | Kingdom of Saudi Arabia |
#      | Khamis Mushait | Kingdom of Saudi Arabia |
#      | Jubail         | Kingdom of Saudi Arabia |

  @countryswitchforGCC @switch
  Scenario Outline: Verify the user switch the all <country> from change country screen and related <city>
    Given user launches the ios application
    When user verifies the landing screen city "<city>" for this "<country>"
    Then user verifies landed "<city>"
    Examples:
      | city    | country                 |
      | Jeddah  | Kingdom of Saudi Arabia |
      | Doha    | Qatar                   |
      | Kuwait  | Kuwait                  |
      | Muscat  | Oman                    |
      | Salalah | Oman                    |
      | Sohar   | Oman                    |
      | Manama  | Bahrain                 |
      | Seef    | Bahrain                 |
      | Riffa   | Bahrain                 |

  @countryswitchforspecific @switch
  Scenario Outline: Verify the user switch the all <country> from change country screen and related <city>
    Given user launches the ios application
    When user verifies the landing screen city "<city>" for this "<country>"
    Then user verifies landed "<city>"
    Examples:
      | city   | country                 |
      | Jeddah | Kingdom of Saudi Arabia |

  @countryswitchhome @switch
  Scenario Outline: Verify the user switch the all <city> from home screen <country>
    Given user launches the ios application
    When user verifies the landing screen city "<city>" for this "<country>"
    Then user switch the "<homecity>" from home screen
    #Khamis Mushait,Jubail
    Examples:
      | city      | country                 | homecity                                                                             |
      | Abu Dhabi | United Arab Emirates    | Dubai,Sharjah,Ras Al-Khaimah,Al Ain,Fujairah,Ajman,Dubai,Abu Dhabi                   |
      | Jeddah    | Kingdom of Saudi Arabia | Riyadh,Makkah,Madinah,Abha,Dammam,Alkhobar,AL ahsa,Hail,Al Qassim,Tabuk,Yanbu,Jeddah |
      | Muscat    | Oman                    | Muscat,Salalah,Sohar                                                                 |
      | Manama    | Bahrain                 | Riffa,Manama,Seef                                                                    |
      | London    | United Kingdom          | Birmingham,Manchester,Edinburgh,Glasgow,Leicester,Liverpool,Bristol                  |

  @countryswitchchangeoption @switch
  Scenario Outline: Verify the user switch the all <city> from menu changecountry for related <country>
    Given user launches the ios application
    When user clicks on change country from menu option
    And user verifies the landing screen city "<city>" for this "<country>"
    Examples:
      | city   | country                 |
      | Jeddah | Kingdom of Saudi Arabia |

  @homecomponentcheck
  Scenario Outline: Verify the user switch the all <city> from home screen for related <country>
    Given user launches the ios application
    When user verifies the landing screen city "<city>" for this "<country>"
    Then user verifies landed "<city>"
    Then the user verifies all components in home screen for "<city>"
    Examples:
      | city           | country              |
      | Abu Dhabi      | United Arab Emirates |
      | Sharjah        | United Arab Emirates |
      | Ras Al-Khaimah | United Arab Emirates |
      | Al Ain         | United Arab Emirates |
      | Fujairah       | United Arab Emirates |
      | Ajman          | United Arab Emirates |
      | Dubai          | United Arab Emirates |

  @homebasicredirection
  Scenario Outline: Verify the user switch the all <city> from home screen for related <country>
    Given user launches the ios application
    When user verifies the landing screen city "<city>" for this "<country>"
    Then user verifies landed "<city>"
    When the user clicks on MyAccount on the home screen
    Then the guest user is redirected to the MyAccount screen
    And the user clicks on the back button
    When the user clicks on Notification on the home screen
    Then the user is redirected to the Notification screen
    And the user clicks on the back button
    When the user clicks on Hamburger on the home screen
    Then the guest user is redirected to the Hamburger screen
    Examples:
      | city           | country              |
      | Dubai          | United Arab Emirates |
      | Abu Dhabi      | United Arab Emirates |
      | Sharjah        | United Arab Emirates |
      | Ras Al-Khaimah | United Arab Emirates |
      | Al Ain         | United Arab Emirates |
      | Fujairah       | United Arab Emirates |
      | Ajman          | United Arab Emirates |

  @hometileredirection
  Scenario Outline: Verify the user switch the all <city> from home screen for related <country>
    Given user launches the ios application
    When user verifies the landing screen city "<city>" for this "<country>"
    Then user verifies landed "<city>"
    Then the user verifies "<city>" all available home "<tile>" redirect to fleet screen
    Examples:
      | city           | country              | tile                                                                    |
      | Dubai          | United Arab Emirates | Personal, Monthly,DailyWeekly,EliteExotic,Back to School,Airport,JETOUR |
      | Abu Dhabi      | United Arab Emirates | Personal, Monthly,DailyWeekly,EliteExotic,Back to School,Airport        |
      | Sharjah        | United Arab Emirates | Personal, Monthly,DailyWeekly,EliteExotic,Back to School,Airport        |
      | Ras Al-Khaimah | United Arab Emirates | Personal, Monthly,DailyWeekly,EliteExotic,Back to School,Airport        |
      | Al Ain         | United Arab Emirates | Personal, Monthly,DailyWeekly,EliteExotic,Back to School,Airport        |
      | Fujairah       | United Arab Emirates | Personal, Monthly,DailyWeekly,EliteExotic,Back to School,Airport        |
      | Ajman          | United Arab Emirates | Personal, Monthly,DailyWeekly,EliteExotic,Back to School,JETOUR         |

  @countryswitchhome
  Scenario Outline: Verify the recent <city> on home screen from same <country>
    Given user launches the ios application
    When user verifies the landing screen city "<city>" for this "<country>"
    Then user switch the "<homecity>" from home screen
    #Khamis Mushait,Jubail
    Examples:
      | city      | country                 | homecity                                                                             |
      | Abu Dhabi | United Arab Emirates    | Dubai,Sharjah,Ras Al-Khaimah,Al Ain,Fujairah,Ajman,Dubai,Abu Dhabi                   |
      | Jeddah    | Kingdom of Saudi Arabia | Riyadh,Makkah,Madinah,Abha,Dammam,Alkhobar,AL ahsa,Hail,Al Qassim,Tabuk,Yanbu,Jeddah |
      | Muscat    | Oman                    | Muscat,Salalah,Sohar                                                                 |
      | Manama    | Bahrain                 | Riffa,Manama,Seef                                                                    |
      | London    | United Kingdom          | Birmingham,Manchester,Edinburgh,Glasgow,Leicester,Liverpool,Bristol                  |