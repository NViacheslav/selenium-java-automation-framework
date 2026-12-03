@ErrorValidation
Feature: Error validation

	Scenario Outline: Positive Test of Submitting the order
	Given I landed on Ecommerce Page
	When Logged in with username <name> and password <password>
	Then "Incorrect email or password." message is displayed
	
	Examples: 
	| name			 | password | productName |
	| viin@gmail.com | QwErTy20 | ZARA COAT 3 |