package base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.TestInfo;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import utils.ScreenshotUtil;

public class baseTest {

    protected WebDriver driver;
    protected TestInfo testInfo;

    @BeforeEach
    public void setUp(TestInfo testInfo) {
        this.testInfo = testInfo;

        WebDriverManager.chromedriver().clearDriverCache().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @AfterEach
    public void tearDown() {

        if (testInfo.getTags().contains("failed")) {
            ScreenshotUtil.takeScreenshot(
                    driver,
                    testInfo.getDisplayName()
            );
        }

        if (driver != null) {
            driver.quit();
        }
    }

    public WebDriver getDriver() {
    return driver;
}
}