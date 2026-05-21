package utils;

import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestExecutionExceptionHandler;

import base.baseTest;

public class ScreenshotOnFailureExtension
        implements TestExecutionExceptionHandler {

    @Override
    public void handleTestExecutionException(
            ExtensionContext context,
            Throwable throwable
    ) throws Throwable {

        Object testInstance = context.getRequiredTestInstance();

        if (testInstance instanceof baseTest base) {

            ScreenshotUtil.takeScreenshot(
                    base.getDriver(),
                    context.getDisplayName()
            );
        }

        throw throwable;
    }
}
