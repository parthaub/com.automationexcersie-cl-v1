Feature: User Login and Authentication
  As a registered user
  I want to be able to log in with my credentials
  So that I can access my account and place orders

  Background:
    Given user is on the home page
    When user clicks on Signup Login link

  @smoke @regression
  Scenario: Login with valid email and password
 
    When user enters valid email
    And user enters valid password
    And user clicks Login button
    Then user should be see welcome text
    And user see the logout button

  @regression @negative
  Scenario: Login with invalid password shows error message
  
    When user enters valid email
    And user enters invalid password
    And user clicks Login button
    Then user should be see error message Your email or password is incorrect!
    
