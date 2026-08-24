package utils;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;

public final class ScreenShotUtil {
    private static final Logger logger = LogManager.getLogger(ScreenShotUtil.class);

    private ScreenShotUtil() {
    }

    public static String capture(WebDriver driver, String testName) {
        if (driver == null) {
            return null;
        }

        String folder = "target/screenshots";
        File screenshotFolder = new File(folder);
        screenshotFolder.mkdirs();

        String safeName = testName.replaceAll("[^a-zA-Z0-9._-]", "_");
        File destination = new File(screenshotFolder, safeName + "_" + System.currentTimeMillis() + ".png");

        try {
            File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(source, destination);
            return destination.getAbsolutePath();
        } catch (IOException e) {
            logger.error("Unable to save screenshot", e);
            throw new RuntimeException(e);
        }
    }
}
