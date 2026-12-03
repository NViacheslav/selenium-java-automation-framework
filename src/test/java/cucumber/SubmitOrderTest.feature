@Regression
Feature: Purchase the order from Ecommerce Website
	
	Background:
	Given I landed on Ecommerce Page

	Scenario Outline: Positive Test of Submitting the order
	Given Logged in with username <name> and password <password>
	When I add product <productName> to Cart
	And Checkout <productName> and submit the order
	Then "Thankyou for the order." message is displayed on ConfirmationPage
	
	Examples: 
	| name			 | password | productName |
	| viin@gmail.com | QwErTy12 | ZARA COAT 3 |