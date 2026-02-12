package pageObjects;

import org.openqa.selenium.By;
import org.testng.annotations.Test;
import utilities.BaseClass;

@Test
public class LoginTest extends BaseClass {
    By username = By.id("username");
    By password = By.id("password");
    By loginBtn = By.id("login");

    public void validLoginTest() {
    launchBrowser();
    driver.findElement(username).sendKeys("admin");
    driver.findElement(password).sendKeys("password");
    driver.findElement(loginBtn).click();

    }

}
