package tests.ui;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LaunchTest extends BaseTest {

    @Test
    public void verifyWebsiteLaunch() {

        String title = driver.getTitle();

        System.out.println("Page Title: " + title);

        Assert.assertTrue(title.contains("Swag"));
    }
}