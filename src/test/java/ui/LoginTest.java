package ui;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.HomePage;


public class LoginTest extends BaseTest {

    @Test
    public void validLoginTest() {
        HomePage home = new HomePage(driver);
        home.open();
        home.clickLogin();

        HomePage homePage = new HomePage(driver);
        homePage.openLoginPage();
        homePage.login("test@email.com", "password");
    }
}

