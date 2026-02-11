package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SortingPage {

    WebDriver driver;
    WebDriverWait wait;

    public SortingPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @FindBy(id = "twotabsearchtextbox")
    private WebElement searchBox;

    @FindBy(id = "nav-search-submit-button")
    private WebElement searchButton;

    @FindBy(id = "s-result-sort-select")
    private WebElement sortDropdown;

    @FindBy(css = "div[data-component-type='s-search-result']")
    private List<WebElement> products;

  
    public void openAmazon() {
        driver.get("https://www.amazon.in/");
    }

    public void searchProduct(String product) {
        wait.until(ExpectedConditions.visibilityOf(searchBox));
        searchBox.clear();
        searchBox.sendKeys(product);
        searchButton.click();
    }

    public void sortBy(String option) {
        wait.until(ExpectedConditions.visibilityOf(sortDropdown));
        Select select = new Select(sortDropdown);
        select.selectByVisibleText(option);
    }

    public boolean areProductsDisplayed() {
        try {
            wait.until(driver -> products.size() > 0);
            return products.size() > 0;
        } catch (Exception e) {
            return false;
        }
    }
}
