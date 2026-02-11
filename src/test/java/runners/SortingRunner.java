package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features/Sorting.feature",
        glue = {"stepdefinitions"},
        plugin = {"pretty", "html:target/sorting-report.html"},
        monochrome = true
)
public class SortingRunner extends AbstractTestNGCucumberTests {
}
