Feature: Login Functionality

  Scenario Outline: Valid Login
    Given user is on login page
    When user enters user "username"
    And user enters pass "password"
    And user clicks login button
    Then user should be on home page
    And check the given value "<value>" is present in the webtable
    Examples:
	| value	|
	| Green	|

	Scenario Outline: User Checks all GUI elements
	Given user open the given URL "https://testautomationpractice.blogspot.com/"
	And scroll to the element
	When enter the value in the given field
	And get the value from the element and print
	Then click on the radio  button of 
		| Male |
	And select the "<dropDown>" from the dropdown
	Examples:
	| dropDown |
	| Days		|

	
	