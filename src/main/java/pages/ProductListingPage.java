package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductListingPage {

    WebDriver driver;

    public ProductListingPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

   

    @FindBy(css = "span.a-size-medium.a-color-base.a-text-normal, span.a-size-base-plus.a-color-base.a-text-normal")
    public List<WebElement> productTitles;

    @FindBy(css = "span.a-price-whole")
    public List<WebElement> productPrices;

    @FindBy(id = "twotabsearchtextbox")
    private WebElement searchBox;

    @FindBy(id = "nav-search-submit-button")
    private WebElement searchButton;

    @FindBy(css = "div[data-component-type='s-search-result']")
    private WebElement productResults;

    

    public boolean areProductsVisible() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            wait.until(ExpectedConditions.visibilityOf(productResults));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void enterProduct(String product) {
        searchBox.clear();
        searchBox.sendKeys(product);
    }

    public void clickSearch() {
        searchButton.click();
    }

   
    private WebElement getPriceFilter(String min) {
        return driver.findElement(
                org.openqa.selenium.By.xpath("//span[contains(text(),'₹" + min + "')]/ancestor::a"));
    }

    public void applyPriceFilter(String min) {
        try {
            WebElement priceFilter = getPriceFilter(min);
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", priceFilter);
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", priceFilter);
        } catch (Exception e) {
            System.out.println("Price filter '" + min + "' not found. Skipping filter.");
        }
    }

    public boolean isAtLeastOnceProductInPriceRange(int min, int max) {
        for (WebElement price : productPrices) {
            String text = price.getText().replaceAll("[^0-9]", "");
            if (!text.isEmpty()) {
                int p = Integer.parseInt(text);
                if (p >= min && p <= max) {
                    return true;
                }
            }
        }
        return false;
    }

    
    public void applyBrandFilter(String brand) {
        try {
            WebElement brandFilter = driver.findElement(
                    org.openqa.selenium.By.xpath("//span[text()='" + brand + "']/ancestor::a"));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", brandFilter);
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", brandFilter);
        } catch (Exception e) {
            System.out.println("Brand filter '" + brand + "' not found.");
        }
    }

    public boolean areProductsFromBrand(String brand) {
        for (WebElement title : productTitles) {
            if (!title.getText().toLowerCase().contains(brand.toLowerCase())) {
                return false;
            }
        }
        return true;
    }

    public void clearAllFilters() {
        try {
            WebElement clearButton = driver.findElement(
                    org.openqa.selenium.By.xpath("//span[text()='Clear all']"));
            clearButton.click();

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            wait.until(driver -> productTitles.size() > 0);

        } catch (Exception e) {
            System.out.println("'Clear all' button not found. Maybe no filters applied.");
        }
    }

    public void removeBrandFilter() {
        try {
            WebElement checkbox = driver.findElement(
                    org.openqa.selenium.By.xpath("//span[text()='HP']/preceding-sibling::div//input"));
            if (checkbox.isSelected()) {
                checkbox.click();
            }
        } catch (Exception e) {
            System.out.println("Brand filter not applied.");
        }
    }

   
    public boolean waitForProductsToLoad() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            wait.until(driver -> productTitles.size() > 0);
            return productTitles.size() > 0;
        } catch (Exception e) {
            return false;
        }
    }
}
