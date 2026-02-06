package ui;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.HomePage;

public class AddToCartTest extends BaseTest {

    @Test
    public void addProductToCart() {
        HomePage homePage = new HomePage(driver);
        homePage.addFirstProductToCart();
    }
}
