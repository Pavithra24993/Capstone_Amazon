package stepdefinitions;

import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.ProductListingPage;


public class ProductListingSteps {
	
	 ProductListingPage productPage;
@Given("the user is on the Amazon homepage")
public void the_user_is_on_the_amazon_homepage() {
	Hooks.getDriver().get("https://www.amazon.in/");
	productPage = new ProductListingPage(Hooks.getDriver());
	

}

@Given("the user searches for a product {string}")
public void the_user_searches_for_a_product(String product) {
	productPage.enterProduct(product);
    productPage.clickSearch();
}

@Then("the product listing page should display several items")
public void the_product_listing_page_should_display_several_items() {

    boolean visible = productPage.areProductsVisible();
    Assert.assertTrue(visible, "Products are not visible!");
}


@When("the user sets a price filter {string}")
public void the_user_sets_a_price_filter(String range) {
	  String[] parts = range.split("-");
      int min = Integer.parseInt(parts[0].trim());
      int max = Integer.parseInt(parts[1].trim());

      productPage.applyPriceFilter(parts[0].trim());

      Assert.assertTrue(productPage.isAtLeastOnceProductInPriceRange(min, max),
              "No products found in the price range: " + range);
  }

@Then("the displayed products should match the selected price range")
public void the_displayed_products_should_match_the_selected_price_range() {
    
}

@When("the user selects the brand filter {string}")
public void the_user_selects_the_brand_filter(String brand) {
	productPage.applyBrandFilter(brand);

    boolean visible = productPage.areProductsVisible();
    Assert.assertTrue(visible, "Products not visible after applying brand filter!");
}

@Then("only products from the brand {string} should be shown")
public void only_products_from_the_brand_should_be_shown(String brand) {
	 Assert.assertTrue(productPage.areProductsFromBrand(brand),
             "Some products are not from the brand: " + brand);
   
}

@When("the user clears all filters")
public void the_user_clears_all_filters() {
	productPage.removeBrandFilter();
  }

@Then("the product listing page should show the original product list")
public void the_product_listing_page_should_show_the_original_product_list() {
	boolean visible = productPage.areProductsVisible();
    Assert.assertTrue(visible, "Products not visible after removing filter!");
}


}
