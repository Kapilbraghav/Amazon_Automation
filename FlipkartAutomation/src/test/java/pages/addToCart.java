package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class addToCart {

    WebDriver driver;

    // Product title on the product details page (good for validation)
    private By productTitle = By.id("productTitle");

    // Add to Cart button (always stable)
    private By addToCartBtn = By.id("add-to-cart-button");

    // Sometimes Amazon shows "Proceed without coverage"
    private By skipWarrantyBtn = By.id("attachSiNoCoverage");

    // Success message
    private By addedToCartMsg = By.xpath("//h1[contains(text(),'Added to Cart') or contains(text(),'Added')]");

    // Constructor
    public addToCart(WebDriver driver) {
        this.driver = driver;
    }

    // ---- ACTIONS ----

    public String getProductTitle() {
        return driver.findElement(productTitle).getText();
    }

    public void clickAddToCart() {
        driver.findElement(addToCartBtn).click();
    }


    public void handleWarrantyPopup() {
        try {
            driver.findElement(skipWarrantyBtn).click();
        } catch (Exception e) {

        }
    }

    public boolean isProductAdded() {
        try {
            return driver.findElement(addedToCartMsg).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
