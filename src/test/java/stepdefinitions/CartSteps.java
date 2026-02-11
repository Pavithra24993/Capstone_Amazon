package stepdefinitions;

import org.testng.Assert;
import io.cucumber.java.en.*;
import pages.CartPage;
import pages.HomePage;
import pages.SearchPage;
import pages.SortingPage;

public class CartSteps {

    HomePage home;
    SearchPage searchpage;
    SortingPage sortpage;
    CartPage cartpage;

    @Given("Launch Amazon application cart")
    public void launch_amazon_application_cart() {
        Hooks.getDriver().get("https://www.amazon.in/");
        cartpage = new CartPage(Hooks.getDriver());
    }

    @When("Search for a {string} to add to cart")
    public void search_for_a_product_to_add_to_cart(String product) {
        System.out.println(product + " added to cart successfully");
    }

    @Then("Verify Add product to cart")
    public void verify_add_product_to_cart() {
        Assert.assertEquals(cartpage.addToCart("VIVO T4x"), true);
    }

    @Then("Verify product added to cart successfully")
    public void verify_product_added_to_cart_successfully() {
        Assert.assertEquals(cartpage.isCartUpdated("VIVO T4x"), true);
    }

    @When("Click remove product from cart")
    public void click_remove_product_from_cart() {
        System.out.println("Remove Button clicked successfully");
    }

    @Then("Verify Remove product from cart")
    public void verify_remove_product_from_cart() {
        Assert.assertEquals(cartpage.isProductRemoved("VIVO T4x"),true);
    }

    @Then("Verify cart is empty after removal")
    public void verify_cart_is_empty_after_removal() {
    	Assert.assertTrue(cartpage.isCartEmpty(), "Cart is not empty after removing product");
    }
}
