package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features/ProductListing.feature",  // Only this feature
        glue = {"stepdefinitions"},                                         // Step definitions package
        plugin = {
                "pretty",
                "html:target/cucumber-reports/productlisting-html-report.html",
                "json:target/cucumber-reports/productlisting.json"
        },
        monochrome = true
        
)
public class ProductRunner extends AbstractTestNGCucumberTests {
}
