package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CartPage {
    WebDriver driver;
    WebDriverWait wait;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    @FindBy(xpath = "//input[@id='twotabsearchtextbox']") WebElement SearchBar;
    @FindBy(xpath = "//input[@id='nav-search-submit-button']") WebElement SearchButton; 
    @FindBy(xpath = "(//h2[contains(@class,'a-size-medium a-spacing-none')])[1]") WebElement FirstProduct;
   
    @FindBy(name = "submit.addToCart") WebElement addToCart;
    @FindBy(xpath = "//span[@class='a-icon a-icon-small-trash']") WebElement removeFromCart;
    @FindBy(id = "nav-cart") WebElement cartIcon;

    By cartCount = By.id("nav-cart-count");

    
    public Boolean addToCart(String Product) {
        SearchBar.clear();
        SearchBar.sendKeys(Product);
        SearchButton.click();
        wait.until(ExpectedConditions.elementToBeClickable(FirstProduct));
        FirstProduct.click();
        wait.until(ExpectedConditions.visibilityOf(addToCart));
        return addToCart.isDisplayed();
    }

    // Friend logic: verify product added to cart
    public boolean isCartUpdated(String Product) {
        SearchBar.clear();
        SearchBar.sendKeys(Product);
        SearchButton.click();
        wait.until(ExpectedConditions.elementToBeClickable(FirstProduct));
        FirstProduct.click();
        wait.until(ExpectedConditions.elementToBeClickable(addToCart));
        addToCart.click();

        return driver.getPageSource().contains("Added to Cart")
                || driver.findElements(cartCount).size() > 0;
    }

  
    public Boolean isProductRemoved(String Product) {
        SearchBar.clear();
        SearchBar.sendKeys(Product);
        SearchButton.click();
        wait.until(ExpectedConditions.elementToBeClickable(FirstProduct));
        FirstProduct.click();
        wait.until(ExpectedConditions.elementToBeClickable(addToCart));
        addToCart.click();
        wait.until(ExpectedConditions.visibilityOf(removeFromCart));
        return removeFromCart.isDisplayed();
    }

    
    public Boolean isCartEmpty() {
        try {
            // Click the cart icon
            cartIcon.click();

            // Wait for the "Your Amazon Cart is empty" message
            By emptyCartMsg = By.xpath("//*[contains(text(),'Your Amazon Cart is empty') or contains(text(),'Your Shopping Cart is empty')]");
            wait.until(ExpectedConditions.visibilityOfElementLocated(emptyCartMsg));

            return true; // Empty cart message visible
        } catch (Exception e) {
            return false; // Cart not empty or message not visible
        }
    }


}
