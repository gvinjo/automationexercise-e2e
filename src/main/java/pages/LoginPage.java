package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    WebDriver driver;

    By loginLink = By.linkText("Signup / Login");
    By nameField = By.name("name");
    By emailField = By.cssSelector("input[data-qa='signup-email']");
    By signupButton = By.cssSelector("button[data-qa='signup-button']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }
    public void login(String email, String password) {
    driver.findElement(By.cssSelector("input[data-qa='login-email']")).sendKeys(email);
    driver.findElement(By.cssSelector("input[data-qa='login-password']")).sendKeys(password);
    driver.findElement(By.cssSelector("button[data-qa='login-button']")).click();
}

    public void openLoginPage() {
        driver.findElement(loginLink).click();
    }

    public void register(String name, String email) {
        driver.findElement(nameField).sendKeys(name);
        driver.findElement(emailField).sendKeys(email);
        driver.findElement(signupButton).click();
    }
}
