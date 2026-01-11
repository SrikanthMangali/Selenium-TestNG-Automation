#Author: your.email@your.domain.com
#Keywords Summary :
#Feature: List of scenarios.
#Scenario: Business rule through list of steps with arguments.
#Given: Some precondition step
#When: Some key actions
#Then: To observe outcomes or validation
#And,But: To enumerate more Given,When,Then steps
#Scenario Outline: List of steps for data-driven as an Examples and <placeholder>
#Examples: Container for s table
#Background: List of steps run before each of the scenarios
#""" (Doc Strings)
#| (Data Tables)
#@ (Tags/Labels):To group Scenarios
#<> (placeholder)
#""
## (Comments)
#Sample Feature Definition Template
@Smoke
Feature: Login Functionality

  Scenario: Valid Login
    Given user opens the browser
    And user navigates to login page
    When user enters username "Admin" and password "admin123"
    And clicks on login button
#    Then user should be logged in successfully
    #When user selects change passord option from dropdown
    #And user enters current password "admin123" in update password window
    #When user new password "srikanth123" and confirm password "srikanth123" in update password window
    #
