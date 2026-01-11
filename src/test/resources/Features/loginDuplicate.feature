@Smoke
Feature: Login Functionality

  Scenario: Valid Login
    Given user opens the browser
    And user navigates to login page
    When user enters username "Admin" and password "admin123"
    And clicks on login button
#    Then user should be logged in successfully
