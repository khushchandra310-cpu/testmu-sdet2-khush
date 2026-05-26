package tests.integration;

import base.BaseTest;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductsPage;
import utils.ConfigReader;

import static io.restassured.RestAssured.given;

public class UserFlowTest extends BaseTest {

    @Test
    public void endToEndUserFlowTest() {

        // API STEP
        String requestBody = """
                {
                  "title": "Integration Test",
                  "body": "API + UI Flow",
                  "userId": 1
                }
                """;

        Response response = given()

                .header("Content-Type", "application/json")

                .body(requestBody)

                .when()
                .post("https://jsonplaceholder.typicode.com/posts");

        System.out.println("API Response:");
        System.out.println(response.asPrettyString());

        Assert.assertEquals(response.statusCode(), 201);

        // UI STEP
        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password")
        );

        ProductsPage productsPage = new ProductsPage(driver);

        String title = productsPage.getProductsPageTitle();

        System.out.println("UI Page Title: " + title);

        Assert.assertEquals(title, "Products");
    }
}