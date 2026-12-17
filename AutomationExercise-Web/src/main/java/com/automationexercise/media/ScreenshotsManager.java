package com.automationexercise.media;

import com.automationexercise.utils.logs.LogsManager;
import com.automationexercise.utils.logs.TimeManager;
import com.automationexercise.utils.report.AllureAttachementManager;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;

// TODO: Import attachScreenshotToAllure from your Allure helper class

public class ScreenshotsManager {

    public static final String SCREENSHOTS_PATH = "test-outputs/screenshots/";

    public static void takeFullPageScreenshot(WebDriver driver, String screenshotName) {
        try {
            File screenshotSrc = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File screenshotFile = new File(SCREENSHOTS_PATH + screenshotName + "-" + TimeManager.getTimeStamp() + ".png");
            FileUtils.copyFile(screenshotSrc, screenshotFile);

            // attachScreenshotToAllure if needed
            AllureAttachementManager.attachScreenshot(screenshotName,screenshotFile.getAbsolutePath());
            LogsManager.info("Capturing Screenshot Succeeded");
        } catch (Exception e) {
            LogsManager.error("Failed to Capture Screenshot: " + e.getMessage());
        }
    }

    public static void takeElementScreenshot(WebDriver driver, By elementSelector) {
        try {
            String ariaName = driver.findElement(elementSelector).getAccessibleName();
            File screenshotSrc = driver.findElement(elementSelector).getScreenshotAs(OutputType.FILE);
            File screenshotFile = new File(SCREENSHOTS_PATH + ariaName + "-" + TimeManager.getTimeStamp() + ".png");
            FileUtils.copyFile(screenshotSrc, screenshotFile);
            // attach screenshotToAllure if needed
            LogsManager.info("Capturing Element Screenshot Succeeded");
        } catch (Exception e) {
            LogsManager.error("Failed to Capture Element Screenshot: " + e.getMessage());
        }
    }
}
