package stepdefinitions;

import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import pages.SortingPage;

public class SortingSteps {
	SortingPage sortingPage;
	
	@Given("user launches amazon website")
	public void user_launches_amazon_website() {
		Hooks.getDriver().get("https://www.amazon.in/");
		sortingPage = new SortingPage(Hooks.getDriver());
	
	}

	@When("user searches product {string} for sorting")
	public void user_searches_product_for_sorting(String product) {
		 sortingPage.searchProduct(product);
	}

	@When("user sorts by {string}")
	public void user_sorts_by(String option) throws InterruptedException {
		 sortingPage.sortBy(option);
		 Thread.sleep(3000); 
	}

	@Then("sorted results should be displayed")
	public void sorted_results_should_be_displayed() throws InterruptedException {
		Thread.sleep(5000);
		 Assert.assertTrue(sortingPage.areProductsDisplayed(),
	                "Products not displayed after sorting!");
		 Thread.sleep(5000); 
	}





	

}
