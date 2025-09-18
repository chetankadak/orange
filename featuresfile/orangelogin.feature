
Feature: login feature
We need validate the login feature of orangeHRM


  Scenario: Validate the login functionality with username and password
    Given User should be login page
    When user enter valid username "Admin"
    And user enter valid password "admin123"
    And Click on login

  