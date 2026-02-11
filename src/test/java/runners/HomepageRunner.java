package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features/HomePage.feature",  // path to your feature file
        glue = {"stepdefinitions"},                                   // package containing your step definitions
        plugin = {"pretty", 
                  "html:target/cucumber-reports/HomePageReport.html",
                  "json:target/cucumber-reports/HomePageReport.json"},
        monochrome = true
)
public class HomepageRunner extends AbstractTestNGCucumberTests {
}
