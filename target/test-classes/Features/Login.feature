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

@testing
Feature: Validation of Youtube search

  Scenario: Valid Login
    When the user launches "https://www.youtube.com/" page in Loginsteps page
    When the user enters "Latest telugu songs" in YtSearchBox in Loginsteps page
    When the user presses Enter in YtSearchBox in Loginsteps page
    Then the user clicks on Song in the Loginsteps pagess
    Then the user clicks on skip in the Loginsteps page
    And the user waits for "40" seconds







