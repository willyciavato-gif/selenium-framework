package tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import base.baseTest;
import io.qameta.allure.junit5.AllureJunit5;
import pages.LoginPage;
import utils.ScreenshotOnFailureExtension;

@ExtendWith({
    AllureJunit5.class,
    ScreenshotOnFailureExtension.class
})
public class LoginTest extends baseTest {

    @Test
    public void loginSuccessful() {

        LoginPage login = new LoginPage(driver);

        login.open();
        login.login("standard_user", "secret_sauce");

        assertEquals(
                "https://www.saucedemo.com/inventory.html",
                login.getCurrentUrl()
        );
    }
}
