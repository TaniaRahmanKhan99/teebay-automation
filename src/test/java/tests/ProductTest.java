package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductPage;

public class ProductTest extends BaseTest {

    @Test
    public void createProductTest() {
        LoginPage login = new LoginPage(driver);
        login.login("testuser@teebay.com", "123456");

        ProductPage product = new ProductPage(driver);
        product.createProduct("Samsung Watch Charger", "1500");

        Assert.assertTrue(driver.getPageSource().contains("Samsung Watch Charger"),
                "Product was not created successfully");
    }
}

