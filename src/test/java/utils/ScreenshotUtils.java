package utils;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import io.appium.java_client.android.AndroidDriver;

public class ScreenshotUtils {
    public static void captureScreenshot(
            AndroidDriver driver,
            String screenshotName)
            throws IOException {

        File src =
                ((TakesScreenshot) driver)
                        .getScreenshotAs(
                                OutputType.FILE);

        String timeStamp =
                LocalDateTime.now()
                        .format(
                                DateTimeFormatter.ofPattern(
                                        "yyyyMMdd_HHmmss"));

        File dest =
                new File(
                        "screenshots/"
                                + screenshotName
                                + "_"
                                + timeStamp
                                + ".png");

        FileUtils.copyFile(src, dest);

        System.out.println(
                "Screenshot saved: "
                        + dest.getAbsolutePath());
    }
}


