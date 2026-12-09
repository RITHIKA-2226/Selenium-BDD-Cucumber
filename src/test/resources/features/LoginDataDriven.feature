Feature: Dataa Drivern Login Testing
 @regression
 Scenario Outline: Login with multiple credentials
 	Given the user is on the login page
 	When the user enters "<username>" and "<password>"
 	Then the login result should be "<result>"
 	
 	Examples:
 	| username | password | result      |
 	| admin    | admin123 | successful  |
 	| user1    | wron123  | error       |
 	| testuser | test123  | successful  |