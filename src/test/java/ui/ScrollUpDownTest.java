package ui;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.HomePage;

public class ScrollUpDownTest extends BaseTest {

    @Test
    public void scrollTest() {
        HomePage homePage = new HomePage(driver);
        homePage.scrollPage();
    }
}
