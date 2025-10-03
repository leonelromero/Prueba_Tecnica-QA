package runner;

import cucumber.api.CucumberOptions;
import cucumber.api.junit.Cucumber;
import org.junit.AfterClass;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)

@CucumberOptions(
        features = "src/test/java/features/API",
        glue = ("seleniumgluecode/API"),
        plugin = {"pretty", "html:target/cucumber-report.html"},
        monochrome = true
)

public class TestRunnerAPI {
}

