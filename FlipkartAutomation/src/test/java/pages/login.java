package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class login {

    WebDriver driver;

    // Locators
    private By signInMenu = By.id("nav-link-accountList");
    private By emailField = By.xpath("//input[@type='email' and contains(@id,'ap_email')]");
    private By continueBtn = By.id("continue");
    private By passwordField = By.id("ap_password");
    private By loginBtn = By.id("signInSubmit");

    // Constructor
    public login(WebDriver driver) {
        this.driver = driver;
    }

    // Actions
    public void clickSignIn() {
        driver.findElement(signInMenu).click();
    }

    public void enterEmail(String email) {
        driver.findElement(emailField).sendKeys(email);
    }

    public void clickContinue() {
        driver.findElement(continueBtn).click();
    }

    public void enterPassword(String pwd) {
        driver.findElement(passwordField).sendKeys(pwd);
    }

    public void clickLogin() {
        driver.findElement(loginBtn).click();
    }

    // Full login flow
    public void loginToAmazon(String email, String password) {
        clickSignIn();
        enterEmail(email);
        clickContinue();
        enterPassword(password);
        clickLogin();
    }
}
