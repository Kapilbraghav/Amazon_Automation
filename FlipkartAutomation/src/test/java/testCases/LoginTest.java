package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.login;

import java.time.Duration;

public class LoginTest extends hooks {

    @Test
    public void validLoginTest() {

        login loginPage = new login(driver);

        loginPage.loginToAmazon(
                prop.getProperty("email"),
                prop.getProperty("password")
        );

        // Wait for Homepage to load after login
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // Stable locator → After login, "Account & Lists" changes to user's name or "Hello, <name>"
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("nav-link-accountList-nav-line-1")
        ));

        String accountText = driver.findElement(By.id("nav-link-accountList-nav-line-1")).getText();

        // Assert user is logged in
        Assert.assertTrue(accountText.toLowerCase().contains("hello"),
                "Login failed → Account greeting not found!");

        System.out.println("✔ Login Successful → Home Page Loaded Successfully");
    }
}
