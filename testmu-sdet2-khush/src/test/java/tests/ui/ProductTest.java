package tests.ui;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.LoginPage;
import pages.ProductsPage;
import utils.ConfigReader;

public class ProductTest extends BaseTest {

    @Test
    public void addProductToCartTest() {

        // Login
        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password")
        );

        // Products Page
        ProductsPage productsPage = new ProductsPage(driver);

        Assert.assertEquals(
                productsPage.getProductsPageTitle(),
                "Products"
        );

        productsPage.addProductToCart();

        productsPage.openCart();

        // Cart Page
        CartPage cartPage = new CartPage(driver);

        Assert.assertTrue(cartPage.verifyProductDisplayed());
    }
}