package ui;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.HomePage;

public class ViewProductsTest extends BaseTest {

    @Test
    public void viewProducts() {
        HomePage homePage = new HomePage(driver);
        homePage.openProductsPage();
    }
}
