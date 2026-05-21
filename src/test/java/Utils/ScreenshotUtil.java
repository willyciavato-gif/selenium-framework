package utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class ScreenshotUtil {

    public static String takeScreenshot(WebDriver driver, String testName) {
        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            String path = "target/screenshots/" + testName + "_" + System.currentTimeMillis() + ".png";
            Path destination = Paths.get(path);

            Files.createDirectories(destination.getParent());
            Files.copy(src.toPath(), destination);

            return path;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}