

Feature: Contact Detail
 We need to enter contact details

  Background: Validate the login functionality with username and password
    Given User should be login page
    When user enter valid username "Admin"
    And user enter valid password "admin123"
    And Click on login
  
  Scenario: Validate the contact details functionality
    When user click on My info
    And user click on contact details
    When user enter street1 "Ameerpet"
    When user enter street2 "sr nagar"
    When user enter city "Hyderabad"
    When user enter state "Telangana"
    When user enter zipcode "560034"
    When user enter country "India"
    When user enter Home "0712478512"
    When user enter Mobile "8521479630" 
    When user enter workemail "kk@gmail.com"
    When user enter otheremail "kak@gmail.com"
    And user click on save button

 