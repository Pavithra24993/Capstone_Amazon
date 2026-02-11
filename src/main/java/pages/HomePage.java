package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

    WebDriver driver;
    WebDriverWait wait;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    @FindBy(id = "twotabsearchtextbox")
    private WebElement searchBox;

    // ✅ FIXED locator
    @FindBy(id = "nav-hamburger-menu")
    private WebElement categoryMenu;

    @FindBy(xpath = "//div[contains(@class,'a-carousel-container')]")
    private WebElement bannersSection;

    @FindBy(id = "nav-global-location-popover-link")
    private WebElement locationPopup;

    public boolean isSearchBoxVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOf(searchBox));
            return searchBox.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isCategoryMenuVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOf(categoryMenu));
            return categoryMenu.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isBannersSectionVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOf(bannersSection));
            return bannersSection.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void handleLocationPopup() {
        try {
            if (locationPopup.isDisplayed()) {
                locationPopup.click();
            }
        } catch (Exception e) {
            // ignore if not present
        }
    }
}

