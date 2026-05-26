package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductsPage {

    WebDriver driver;

    // Constructor
    public ProductsPage(WebDriver driver) {

        this.driver = driver;

        PageFactory.initElements(driver, this);
    }

    // Locators
    @FindBy(id = "add-to-cart-sauce-labs-backpack")
    WebElement addToCartButton;

    @FindBy(className = "shopping_cart_link")
    WebElement cartButton;

    @FindBy(className = "title")
    WebElement productsTitle;

    // Methods
    public void addProductToCart() {

        addToCartButton.click();
    }

    public void openCart() {

        cartButton.click();
    }

    public String getProductsPageTitle() {

        return productsTitle.getText();
    }
}