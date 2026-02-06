package ui;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.HomePage;

public class SearchProductTest extends BaseTest {

    @Test
    public void searchProduct() {
        HomePage homePage = new HomePage(driver);
        homePage.searchProduct("Dress");
    }
}
