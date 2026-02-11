package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features/Search.feature",
        glue = {"stepdefinitions"},
        plugin = {
                "pretty",
                "html:target/cucumber-reports/SearchReport.html",
                "json:target/cucumber-reports/SearchReport.json"
        },
        monochrome = true
)
public class SearchpageRunner extends AbstractTestNGCucumberTests {
}
