package ui;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.HomePage;

public class ContactUsTest extends BaseTest {

    @Test
    public void contactUsForm() {
        HomePage homePage = new HomePage(driver);
        homePage.contactUs("Test", "test@mail.com", "Hello");
    }
}
