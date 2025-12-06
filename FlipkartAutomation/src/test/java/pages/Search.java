package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Search{

    WebDriver driver;


    private By searchBox = By.id("twotabsearchtextbox");
    private By searchButton = By.id("nav-search-submit-button");

    // Constructor
    public Search(WebDriver driver) {
        this.driver = driver;
    }

    // Actions
    public void enterProduct(String productName) {
        driver.findElement(searchBox).clear();
        driver.findElement(searchBox).sendKeys(productName);
    }

    public void clickSearchButton() {
        driver.findElement(searchButton).click();
    }

    // Complete search flow
    public void searchProduct(String productName) {
        enterProduct(productName);
        clickSearchButton();
    }
}
