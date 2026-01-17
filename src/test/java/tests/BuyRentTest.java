package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.BuyRentPage;
import pages.LoginPage;

public class BuyRentTest extends BaseTest {

    @Test
    public void buyProductTest() {
        LoginPage login = new LoginPage(driver);
        login.login("testuser@teebay.com", "123456");

        BuyRentPage buyRent = new BuyRentPage(driver);
        buyRent.buyProduct();

        Assert.assertTrue(driver.getPageSource().contains("success"),
                "Buy confirmation not displayed");
    }
}

