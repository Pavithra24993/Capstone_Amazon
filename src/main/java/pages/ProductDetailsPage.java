package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ProductDetailsPage {

    WebDriver driver;
    WebDriverWait wait;
    List<WebElement> products;
    List<WebElement> liElements;

    public ProductDetailsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20)); // initialize wait
    }

    // Locators
    @FindBy(xpath = "//input[@id='twotabsearchtextbox']")
    WebElement SearchBar;

    @FindBy(xpath = "//input[@id='nav-search-submit-button']")
    WebElement SearchButton;

    
    @FindBy(xpath = "(//h2[contains(@class,'a-size-medium a-spacing-none')])[1]")
    WebElement FirstProduct;

    @FindBy(xpath = "//span[@id='productTitle']")
    WebElement Title;

    @FindBy(xpath = "//img[@id='landingImage']")
    WebElement Image;

    @FindBy(id = "priceblock_ourprice")
    WebElement normalPrice;

    @FindBy(id = "priceblock_dealprice")
    WebElement dealPrice;

    @FindBy(id = "feature-bullets")
    WebElement descriptionSection;

    @FindBy(xpath = "//div[@id='ppd']")
    WebElement Validate_page;
    
    @FindBy(xpath = "//span[contains(@class,'a-price aok-align-center')]")
    WebElement Price;

    // --- Methods ---

    // Search product and open first result
    public void search(String Product) {
        SearchBar.clear();
        SearchBar.sendKeys(Product);
        SearchButton.click();

        // Wait until first product is clickable
        wait.until(ExpectedConditions.elementToBeClickable(FirstProduct));
        FirstProduct.click();

        // Wait until product details page is visible
        wait.until(ExpectedConditions.visibilityOf(Validate_page));
    }

    // Validate product details page is loaded
    public Boolean validate_product_details_page() {
        return Validate_page.isDisplayed();
    }

    // Validate product title is displayed
    public Boolean validateTitle() {
        return Title.isDisplayed();
    }

    // Validate price is displayed (normal or deal)
    public Boolean validatePrice() {
        try {
            WebElement priceElement = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//span[contains(@class,'a-price')]//span[@class='a-offscreen']")
            ));
            return priceElement.isDisplayed();
        } catch (Exception e) {
            System.out.println("Price not visible for this product.");
            return false; // or return null/skip test
        }
    }



    // Validate image is displayed
    public Boolean validateImage() {
        return Image.isDisplayed();
    }

    // Validate description section is visible
    public Boolean validateDescription() {
        try {
            wait.until(ExpectedConditions.visibilityOf(descriptionSection));
            return descriptionSection.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
