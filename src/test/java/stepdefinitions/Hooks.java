package stepdefinitions;

import org.openqa.selenium.WebDriver;
import base.DriverSetup;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {

    public static WebDriver driver;

    @Before
    public void setUp() {
        // Always get a fresh driver from DriverSetup
        driver = DriverSetup.getDriver();
    }

    @After
    public void tearDown() {
        // Quit driver only at the end of all scenarios (optional)
        // If you want to quit after each scenario, reset driver in DriverSetup
        if (driver != null) {
            DriverSetup.quitDriver();
        }
    }

    public static WebDriver getDriver() {
        return driver;
    }
}
