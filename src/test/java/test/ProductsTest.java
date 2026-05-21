package tests;
import io.qameta.allure.junit5.AllureJunit5;
import org.junit.jupiter.api.extension.ExtendWith;

import base.baseTest;
import org.junit.jupiter.api.Test;
import pages.LoginPage;
import org.openqa.selenium.By;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class ProductsTest extends baseTest {

    @Test
    public void validateProducts() {

        LoginPage login = new LoginPage(driver);

        login.open();
        login.login("standard_user", "secret_sauce");

        boolean productsVisible =
                driver.findElements(By.className("inventory_item")).size() > 0;

        assertTrue(productsVisible, "No se mostraron productos");
    }
}