package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {

    private WebDriver driver;

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    private By productName = By.className("inventory_item_name");

    public String getProductName() {
        return driver.findElement(productName).getText();
    }

    public boolean isProductDisplayed() {
        return driver.findElements(productName).size() > 0;
    }
}