

Feature: Change Password
  I want to change the password

Scenario: Validate the login functionality with username and password
    Given User should be login page
    When user enter valid username "Admin"
    And user enter valid password "admin123"
    And Click on login
  
  Scenario: Validate the Change Password functionality
    When user click on change password
    When user enter new password "kkadmin123"
    When user enter current password "admin123"
    When user enter confirm password "kkadmin123"
    Then user click on save
    