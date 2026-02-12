package testRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(
        features = "src/test/resources/Features",
        glue = {"pageObjects","utilities"},
        monochrome = true,
        tags = "@testing",
        plugin = {
                "pretty",
                "html:target/cucumber-report.html"
        }
)
public class TestRunner1 extends AbstractTestNGCucumberTests {
}
