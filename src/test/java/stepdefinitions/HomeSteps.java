package stepdefinitions;

import java.time.Duration;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;


import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.HomePage;

public class HomeSteps {
	HomePage homePage;
	@Given("user launches the browser")
	public void user_launches_the_browser() {
		Hooks.getDriver().get("https://www.amazon.in/");
        homePage = new HomePage(Hooks.getDriver());
	}

	@When("user opens Amazon application")
	public void user_opens_amazon_application() {
	    // Write code here that turns the phrase above into concrete actions
		 Hooks.getDriver().get("https://www.amazon.in/");
		    homePage = new HomePage(Hooks.getDriver());
	}


@Then("home page should load successfully")
public void home_page_should_load_successfully() {
    // Wait until search box is visible
    WebDriverWait wait = new WebDriverWait(Hooks.getDriver(), Duration.ofSeconds(15));
    boolean isLoaded = wait.until(driver -> {
        try {
            return new HomePage(Hooks.getDriver()).isSearchBoxVisible();
        } catch (Exception e) {
            return false;
        }
    });

    Assert.assertTrue(isLoaded, "Home page did not load successfully");
}
	@Then("location popup should be handled")
	public void location_popup_should_be_handled() {
		 homePage.handleLocationPopup();
	        Assert.assertTrue(true);
	}

	@Then("search box should be visible")
	public void search_box_should_be_visible() {
		Assert.assertTrue(homePage.isSearchBoxVisible(), "Search box is not visible");
    
	}

	@Then("category menu should be visible")
	public void category_menu_should_be_visible() {
		  Assert.assertTrue(homePage.isCategoryMenuVisible(), "Category menu is not visible");
	}

	@Then("banners section should be visible")
	public void banners_section_should_be_visible() {
		 Assert.assertTrue(homePage.isBannersSectionVisible(), "Banners section is not visible");
	}


}
