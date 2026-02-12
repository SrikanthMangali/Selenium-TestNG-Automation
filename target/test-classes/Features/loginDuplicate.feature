
#Feature: Login Functionality
#
#  Scenario: Valid Login
#    #Given user opens the browser
#    And user navigates to login page
#    When user enters username "Admin" and password "admin123"
#    And clicks on login button
##    Then user should be logged in successfully
#    When the user enters "Admin" in username textbox in Loginsteps page
#    And the user enters "Admin" in password textbox in Loginsteps page
#    And the clicks login button in loginsteps page
 #to check add files

  # git init
  #git add src/test/resources/Features/loginDuplicate.feature    --git reset src/test/resources/Features/loginDuplicate.feature
  #git commit -m "Added loginDuplicate feature to repository"    --
  #git push origin main1
  #git status


Feature: Validation of Youtube search

  Scenario: Valid Login
    When the user launches "https://www.youtube.com/" page in Loginsteps page
    When the user enters "Latest telugu songs" in YtSearchBox in Loginsteps page
    When the user presses Enter in YtSearchBox in Loginsteps page
    Then the user clicks on Song in the Loginsteps page
    Then the user clicks on skip in the Loginsteps page
    And the user waits for "40" seconds