package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features/Cart.feature",
        glue = "stepdefinitions",
        plugin = {"pretty","html:target/cart-report.html"}
)
public class CartRunner extends AbstractTestNGCucumberTests {
}
