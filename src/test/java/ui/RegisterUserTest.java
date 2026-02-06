package ui;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.LoginPage;

public class RegisterUserTest extends BaseTest {

    @Test
    public void registerUser() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.openLoginPage();
        loginPage.register("testuser123", "test123@mail.com");
    }
}
