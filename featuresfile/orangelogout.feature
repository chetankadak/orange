Feature: Contact Detail
 We need to enter contact details

  Background: Validate the login functionality with username and password
    Given User should be login page
    When user enter valid username "Admin"
    And user enter valid password "admin123"
    And Click on login
    
    Scenario: Validtae the logout functionality
    When user click on logout 