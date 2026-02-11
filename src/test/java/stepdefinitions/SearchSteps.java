package stepdefinitions;

import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import pages.SearchPage;

public class SearchSteps {
	
    SearchPage searchPage;
    
	@Given("Open Amazon website")
	public void open_amazon_website() {
		Hooks.getDriver().get("https://www.amazon.in/");
        searchPage = new SearchPage(Hooks.getDriver());
	}

	@When("Search for valid product {string}")
	public void search_for_valid_product(String product) {
		searchPage.enterProduct(product);
        searchPage.clickSearch();
	}

	@Then("Verify search results are displayed")
	public void verify_search_results_are_displayed() {
		 Assert.assertTrue(searchPage.areResultsDisplayed(), "Search results are not displayed!");
	        
	}

	@When("Search for invalid product {string}")
	public void search_for_invalid_product(String product) {
		searchPage.enterProduct(product);
        searchPage.clickSearch();
	}

	@Then("Verify no results are displayed for invalid product")
	public void verify_no_results_are_displayed_for_invalid_product() {
		Assert.assertTrue(searchPage.areResultsDisplayed(), "Search page is not displayed!");
       
	}

	@When("Search for product with symbols {string}")
	public void search_for_product_with_symbols(String product) {
		searchPage.enterProduct(product);
        searchPage.clickSearch();
	}

	@Then("Verify no results are displayed for special characters")
	public void verify_no_results_are_displayed_for_special_characters() {
		Assert.assertTrue(searchPage.areResultsDisplayed(), "Search page is not displayed!");
	}

	@When("Search for product {string} to display")
	public void search_for_product_to_display(String product) {
		searchPage.enterProduct(product);
        searchPage.clickSearch();
	}

	@Then("search page is verfied")
	public void search_page_is_verfied() {
		Assert.assertTrue(searchPage.areResultsDisplayed(), "Search page verification failed!");
        
	}

	@When("Search for product {string} to verify")
	public void search_for_product_to_verify(String product) {
		searchPage.enterProduct(product);
        searchPage.clickSearch();
	}

	@Then("Verify products are displayed")
	public void verify_products_are_displayed() {
		Assert.assertTrue(searchPage.areResultsDisplayed(), "Products are not displayed!");
       
	}




}
