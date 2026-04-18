Feature: Add new customer

  Scenario: Add new customer via New Customer button
    Given user is on customer details page
    When user clicks on new customer button
    And user enters email "bhavananrd@gmail.com" and first name "Bhavana" and last name "S" and city "yyy" and state "Texas"
    And user selects gender as "female"
    And user clicks on submit button
    Then new customer should be created successfully