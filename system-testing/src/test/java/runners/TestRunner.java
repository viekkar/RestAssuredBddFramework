package runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"stepdefinitions"},
        tags = "@regression",
        plugin = {"pretty", "html:target/htmlreports/cucumberreports.html","json:target/json-reports/cucumber.json"},
        monochrome = true
)
public class TestRunner {}
