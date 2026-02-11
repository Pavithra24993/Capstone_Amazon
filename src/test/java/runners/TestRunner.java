package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
	    features = {
	        "src/test/resources/features/homePage.feature",
	        "src/test/resources/features/search.feature",
	        "src/test/resources/features/productListing.feature",
            "src/test/resources/features/Sorting.feature",
	        "src/test/resources/features/productDetails.feature",
	        "src/test/resources/features/cart.feature"
	    },
	    glue = {"stepdefinitions"},
	    plugin = {"pretty","html:target/cucumber-reports/report.html"},
	    monochrome = true
	)
public class TestRunner extends AbstractTestNGCucumberTests {
    // This runner will execute the feature files in the exact order specified above
}

