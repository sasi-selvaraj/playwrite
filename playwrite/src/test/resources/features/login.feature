Feature: Orange  Application demo 
  @admin
  Scenario: Login to the admin page
    Given User should navigate to the Application
    And User enter the username  
    And User enter the password 
    When User click the login button
    
    