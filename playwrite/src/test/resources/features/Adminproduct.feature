Feature: MT-Blank Product  
  @admin
  Scenario: Admin Product  Module. 
    Given User should navigate to the product   
    And User Click the   Add new button 
    And User enter the Product Name 
    And User enter the description
    When User click the Next button
    
    And User Select Organisation Feature
    And User Select Property Feature
    And User Enter Num of Display
    And User Select Diaplay Of Feature 
    And User Enter No Of Display 
    When User Click Next 
    
    And User Select the Expiration 
    When User Click the Save button