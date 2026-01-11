package pageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
	  WebDriver driver;
	  WebDriverWait wait;

	    By txtUsername = By.name("username");
	    By txtPassword = By.name("password");
	    By btnLogin = By.xpath("//button[@type='submit']");
	    By userDropdown =By.xpath("//p[@class='oxd-userdropdown-name']");
	    By userDropdonChangePassword = By.xpath("//a[text()='Change Password']");
	    
	    public LoginPage(WebDriver driver) {
	        this.driver = driver;
	        wait = new WebDriverWait(driver, Duration.ofSeconds(40));
	    }

	    public void enterUsername(String username) {
	    	wait.until(ExpectedConditions.visibilityOfElementLocated(txtUsername)).sendKeys(username);
	        //driver.findElement(txtUsername).sendKeys(username);
	    }

	    public void enterPassword(String password) {
	        driver.findElement(txtPassword).sendKeys(password);
	    }

	    public void clickLogin() {
	        driver.findElement(btnLogin).click();
	    }

	    public void clickDropdown() {
	        driver.findElement(userDropdown).click();
	    }
	    public void clickDropdownChangePassword() {
	        driver.findElement(userDropdonChangePassword).click();
	    }

	    
	}
