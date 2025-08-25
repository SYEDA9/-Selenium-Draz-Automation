package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage extends BasePage {

    private By freeShippingLabel = By.xpath("//*[contains(text(),'Free Shipping')]");

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public boolean isFreeShippingAvailable() {
        return driver.findElements(freeShippingLabel).size() > 0;
    }
}