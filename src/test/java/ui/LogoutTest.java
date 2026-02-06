package ui;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.HomePage;

public class LogoutTest extends BaseTest {

    @Test
    public void logoutUser() {
        HomePage homePage = new HomePage(driver);
        homePage.logout();
    }
}
