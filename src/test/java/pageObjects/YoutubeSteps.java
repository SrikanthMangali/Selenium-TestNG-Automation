package pageObjects;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utilities.BaseClass;

import java.time.Duration;

public class YoutubeSteps extends BaseClass {


    public YoutubeSteps() {
        if (BaseClass.driver == null) {
           // WebDriverManager.chromedriver().setup();

            driver = new ChromeDriver();
            BaseClass.driver = driver;
        } else {
            driver = BaseClass.driver;
        }
    }
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    // Locators
    private By ytSearchBox = By.name("search_query");


    @When("the user launches {string} page in Loginsteps page")
    public void the_user_launches_page_in_loginsteps_page(String url) {
        driver.get(url);
        driver.manage().window().maximize();
    }

    @When("the user enters {string} in YtSearchBox in Loginsteps page")
    public void the_user_enters_in_yt_search_box_in_loginsteps_page(String searchText) {
        driver.findElement(ytSearchBox).clear();
        driver.findElement(ytSearchBox).sendKeys(searchText);
    }

    @When("the user presses Enter in YtSearchBox in Loginsteps page")
    public void the_user_presses_enter_in_yt_search_box_in_loginsteps_page() {
        driver.findElement(ytSearchBox).sendKeys(Keys.ENTER);
    }

    private By Song = By.xpath("//yt-formatted-string[contains(text(),'Vibe Undi - Lyrical')]");
    @Then("the user clicks on Song in the Loginsteps page")
    public void the_user_clicks_on_song_in_the_loginsteps_page() {
        wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(Song))).click();
        //driver.findElement(Song).click();
    }

    private By skip = By.xpath("//div[@class='ytp-skip-ad']/button");
    @Then("the user clicks on skip in the Loginsteps page")
    public void the_user_clicks_on_skip_in_the_loginsteps_page() {
        wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(skip))).click();
        //driver.findElement(skip).click();
    }


    @When("the user waits for {string} seconds")
    public void the_user_waits_for_seconds(String seconds) throws InterruptedException {
        int waitTime = Integer.parseInt(seconds);
        Thread.sleep(waitTime * 1000L);
    }
}
