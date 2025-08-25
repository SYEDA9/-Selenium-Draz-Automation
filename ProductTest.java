package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.ProductPage;
import pages.SearchResultsPage;

public class ProductTest extends BaseTest {

    @Test(description = "Verify if free shipping is available for a product")
    public void testFreeShippingAvailable() {
        HomePage homePage = new HomePage(driver);
        homePage.openWebsite();

        SearchResultsPage results = homePage.searchItem("electronics");

        results.applyBrandFilter();
        results.applyPriceFilter("500", "5000");

        ProductPage productPage = results.clickOnFirstProduct();

        boolean freeShipping = productPage.isFreeShippingAvailable();
        System.out.println("✅ Free Shipping available: " + freeShipping);

        Assert.assertTrue(freeShipping, "❌ Free shipping not available for this product!");
    }
}