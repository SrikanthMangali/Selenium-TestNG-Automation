package stepDefinitions;


import org.testng.Assert;

import io.cucumber.java.en.*;
import pageObjects.LoginPage;
import utilities.BaseClass;

public class LoginSteps extends BaseClass {

    LoginPage lp;

    @Given("user opens the browser")
    public void user_opens_the_browser() {
        launchBrowser();
    }

    @Given("user navigates to login page")
    public void user_navigates_to_login_page() {
        driver.get("https://opensource-demo.orangehrmlive.com/");
        lp = new LoginPage(driver);
    }

    @When("user enters username {string} and password {string}")
    public void user_enters_credentials(String user, String pass) {
        lp.enterUsername(user);
        lp.enterPassword(pass);
    }

    @When("clicks on login button")
    public void clicks_on_login_button() {
        lp.clickLogin();
    }

    @Then("user should be logged in successfully")
    public void user_should_be_logged_in_successfully() {
        Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"));
        closeBrowser();
    }
//    @When("user selects change passord option from dropdown")
//    public void select_Change_Password_Option_From_Dropdown() {
//    	lp.clickDropdown();
//    	lp.clickDropdownChangePassword();
//    }

    
}