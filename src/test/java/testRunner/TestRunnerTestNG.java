package testRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/Features/login.feature",
        glue = {"stepDefinitions","utilities"},
        monochrome = true,
        tags = "@Smoke",
        plugin = {
                "pretty",
                "html:target/cucumber-report.html"
        }
)
public class TestRunnerTestNG extends AbstractTestNGCucumberTests {
}
