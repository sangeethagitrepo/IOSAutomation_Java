package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"stepdefinitions", "hooks"},
        plugin = {"pretty"},
        monochrome = true,
        dryRun = false,
        tags = "@test"
)
public class TestRunner extends AbstractTestNGCucumberTests {

}