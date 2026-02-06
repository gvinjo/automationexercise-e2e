package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;

public class HomePage {

    WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public String getTitle() {
        return driver.getTitle();
    }
    public void open() {
        driver.get("https://automationexercise.com");
    }
    /* ---------------- LOGIN ---------------- */
    public void clickLogin() {
        driver.findElement(By.linkText("Signup / Login")).click();
    }
   public void login(String email, String password) {
    driver.findElement(By.cssSelector("input[data-qa='login-email']")).sendKeys(email);
    driver.findElement(By.cssSelector("input[data-qa='login-password']")).sendKeys(password);
    driver.findElement(By.cssSelector("button[data-qa='login-button']")).click();
}
public void openLoginPage() {
        driver.findElement(By.linkText("Signup / Login")).click();
    }

    /* ---------------- LOGOUT ---------------- */
    public void logout() {
        driver.findElement(By.linkText("Logout")).click();
    }

    /* ---------------- PRODUCTS ---------------- */
    public void openProductsPage() {
        driver.findElement(By.linkText("Products")).click();
    }

    /* ---------------- SEARCH ---------------- */
    public void searchProduct(String product) {
        driver.findElement(By.id("search_product")).sendKeys(product);
        driver.findElement(By.id("submit_search")).click();
    }

    /* ---------------- ADD TO CART ---------------- */
    public void addFirstProductToCart() {
        Actions actions = new Actions(driver);
        WebElement product = driver.findElement(By.cssSelector(".product-image-wrapper"));
        actions.moveToElement(product).perform();
        driver.findElement(By.cssSelector(".add-to-cart")).click();
    }

    /* ---------------- REMOVE FROM CART ---------------- */
    public void removeProductFromCart() {
        driver.findElement(By.linkText("Cart")).click();
        driver.findElement(By.className("cart_quantity_delete")).click();
    }

    /* ---------------- SUBSCRIPTION ---------------- */
    public void subscribe(String email) {
        driver.findElement(By.id("susbscribe_email")).sendKeys(email);
        driver.findElement(By.id("subscribe")).click();
    }

    /* ---------------- CONTACT US ---------------- */
    public void contactUs(String name, String email, String message) {
        driver.findElement(By.linkText("Contact us")).click();
        driver.findElement(By.name("name")).sendKeys(name);
        driver.findElement(By.name("email")).sendKeys(email);
        driver.findElement(By.id("message")).sendKeys(message);
        driver.findElement(By.name("submit")).click();
    }

    /* ---------------- SCROLL ---------------- */
    public void scrollPage() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
        js.executeScript("window.scrollTo(0, 0)");
    }
}
