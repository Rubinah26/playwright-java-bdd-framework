package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"stepDefinitions"},
        plugin = {
                "pretty",
                "html:target/cucumber-reports/cucumber.html"
        }
)
public class TestRunner extends AbstractTestNGCucumberTests {
        // No code needed inside the body!
}
//TestRunner is the entry point of my Cucumber BDD framework.
// @CucumberOptions configures my tests. features tells Cucumber where my feature files are,
// glue connects the feature steps to my step-definition classes, plugin controls the test report/output,
// and AbstractTestNGCucumberTests allows me to run Cucumber with TestNG.”