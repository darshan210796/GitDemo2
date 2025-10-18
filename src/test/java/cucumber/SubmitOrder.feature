
@tag
Feature: Purchase the order from Ecommerce Website
  I want to use this template for my feature file
  
  Background:
  Given I landed on Ecommerce Page 
  
  
  @Regression
  Scenario: Positive Test of Submitting the order
    Given Logged in with username <name> and <password>
    When I and product <productname> to Cart 
    And Checkout <productname> and submit the order
    Then "THANKYOU FOR THE ORDER." message is displayed on ConfirmationPage
    
    Examples:
      | name                      | password       | productname  |
      | darshakngowda21@gmail.com | D210796arshank | ZARA COAT 3  |
     
