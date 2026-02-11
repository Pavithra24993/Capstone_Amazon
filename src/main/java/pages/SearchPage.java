package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchPage {

    WebDriver driver;

    public SearchPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    
    @FindBy(id = "twotabsearchtextbox")
    private WebElement searchBox;

   
    @FindBy(id = "nav-search-submit-button")
    private WebElement searchButton;

    
    @FindBy(css = "div.s-main-slot")
    private WebElement searchResultsContainer;

    
    public void enterProduct(String product) {
        searchBox.clear();
        searchBox.sendKeys(product);
    }

    public void clickSearch() {
        searchButton.click();
    }

    
    public boolean areResultsDisplayed() {
        try {
            return searchResultsContainer.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
