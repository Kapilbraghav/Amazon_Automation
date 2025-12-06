package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Product {
    private WebDriver driver;

    public Product(WebDriver driver) {
        this.driver = driver;
    }


    private By firstProductLink = By.cssSelector(".product-layout .caption a");
    private By addToCartBtn = By.id("button-cart");

    public void selectFirstProduct() {
        driver.findElement(firstProductLink).click();
    }

    public void addToCart() {
        driver.findElement(addToCartBtn).click();
    }
}
