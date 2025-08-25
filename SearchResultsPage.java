package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class SearchResultsPage extends BasePage {

    private By brandFilter = By.xpath("//div[@title='Samsung']");
    private By minPrice = By.xpath("//input[@placeholder='Min']");
    private By maxPrice = By.xpath("//input[@placeholder='Max']");
    private By applyPriceBtn = By.xpath("//button[text()='APPLY']");
    private By products = By.xpath("//div[contains(@class,'info--ifj7U')]");

    public SearchResultsPage(WebDriver driver) {
        super(driver);
    }

    public void applyBrandFilter() {
        driver.findElement(brandFilter).click();
    }

    public void applyPriceFilter(String min, String max) {
        driver.findElement(minPrice).clear();
        driver.findElement(minPrice).sendKeys(min);
        driver.findElement(maxPrice).clear();
        driver.findElement(maxPrice).sendKeys(max);
        driver.findElement(applyPriceBtn).click();
    }

    public int getProductCount() {
        List<WebElement> productList = driver.findElements(products);
        return productList.size();
    }

    public ProductPage clickOnFirstProduct() {
        driver.findElements(products).get(0).click();
        return new ProductPage(driver);
    }
}