package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.SearchResultsPage;

public class SearchTest extends BaseTest {

    @Test(description = "Verify products are displayed after applying brand and price filters")
    public void testProductCountAfterFilters() {
        HomePage homePage = new HomePage(driver);
        homePage.openWebsite();

        SearchResultsPage results = homePage.searchItem("electronics");

        results.applyBrandFilter();
        results.applyPriceFilter("500", "5000");

        int productCount = results.getProductCount();
        System.out.println("✅ Products found: " + productCount);

        Assert.assertTrue(productCount > 0, "❌ No products found after applying filters!");
    }
}