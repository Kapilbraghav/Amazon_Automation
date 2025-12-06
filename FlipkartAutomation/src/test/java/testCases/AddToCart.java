package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;

public class AddToCart extends hooks {

    @Test
    public void addProductToCartTest() throws Exception {



        // search product
        driver.findElement(By.id("twotabsearchtextbox")).sendKeys("iphone air");
        driver.findElement(By.id("nav-search-submit-button")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // wait for first product
        WebElement firstProduct = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("(//div[@data-component-type='s-search-result']//h2/a)[1]")
                )
        );
        firstProduct.click();

        // switch to new tab
        for (String win : driver.getWindowHandles()) {
            driver.switchTo().window(win);
        }

        // Add to Cart
        WebElement addBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("add-to-cart-button"))
        );
        addBtn.click();
    }
}
