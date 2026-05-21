package tests;

import base.baseTest;
import io.qameta.allure.junit5.AllureJunit5;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import pages.LoginPage;

@ExtendWith(AllureJunit5.class)
public class LoginTest extends baseTest {

    @Test
    public void loginSuccessful() {

        LoginPage login = new LoginPage(driver);

        login.open();
        login.login("standard_user", "secret_sauce");
    }
}