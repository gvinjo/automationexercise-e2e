package ui;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.HomePage;

public class VerifySubscriptionTest extends BaseTest {

    @Test
    public void verifySubscription() {
        HomePage homePage = new HomePage(driver);
        homePage.subscribe("test@mail.com");
    }
}
