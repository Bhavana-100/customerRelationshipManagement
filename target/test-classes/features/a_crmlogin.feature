Feature: CRM Login Functionality

  Scenario: login via email and password
   Given user is home page
	When clicks login
	And  user enters email "bhavananrd@gmail.com" and password "Chippy@1998"
	Then user is sucessfully logged in