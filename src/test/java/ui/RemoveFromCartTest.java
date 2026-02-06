package ui;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.HomePage;

public class RemoveFromCartTest extends BaseTest {

    @Test
    public void removeProductFromCart() {
        HomePage homePage = new HomePage(driver);
        homePage.removeProductFromCart();
    }
}
