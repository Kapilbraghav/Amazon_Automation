package testCases;

import org.testng.annotations.Test;
import pages.Search;

public class SearchTest extends hooks {

    @Test
    public void searchProductTest() {

        pages.Search sp = new pages.Search(driver);

        sp.searchProduct("iPhone Air");

        System.out.println("Product searched successfully");
    }
}
