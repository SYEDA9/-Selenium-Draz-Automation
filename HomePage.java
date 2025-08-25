package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    private By searchBox = By.xpath("//input[@id='q']");
    private By searchButton = By.xpath("//button[@type='submit']");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void openWebsite() {
        driver.get("https://www.daraz.pk/");
    }

    public SearchResultsPage searchItem(String item) {
        driver.findElement(searchBox).sendKeys(item);
        driver.findElement(searchButton).click();
        return new SearchResultsPage(driver);
    }
}