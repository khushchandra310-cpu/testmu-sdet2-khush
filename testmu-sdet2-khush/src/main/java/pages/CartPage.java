package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage {

    WebDriver driver;

    // Constructor
    public CartPage(WebDriver driver) {

        this.driver = driver;

        PageFactory.initElements(driver, this);
    }

    // Locators
    @FindBy(className = "inventory_item_name")
    WebElement productName;

    @FindBy(id = "checkout")
    WebElement checkoutButton;

    // Methods
    public boolean verifyProductDisplayed() {

        return productName.isDisplayed();
    }

    public void clickCheckout() {

        checkoutButton.click();
    }
}