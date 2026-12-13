Feature: User Login
  @smoke
  Scenario: Login with valid credentials
    Given the user is on the login page
    When the user enters valid username and password
    And clicks the login button
    Then the user should navigate to the home page
    
  @regression
  Scenario: Login with invalid password
    Given the user is on the login page
    When the user enters valid username and invalid password
    And clicks the login button
    Then an error message should be displayed

  @regression
  Scenario: Login with empty credentials
    Given the user is on the login page
    When the user leaves the username and password empty
    And clicks the login button
    Then a validation message should be displayed