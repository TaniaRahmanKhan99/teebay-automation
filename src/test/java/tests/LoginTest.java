package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void successfulLoginTest() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("testuser@teebay.com", "123456");

        Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"),
                "User is not redirected after login");
    }
}

