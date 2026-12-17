package com.automationexercise.utils.actions;

import com.automationexercise.utils.logs.LogsManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;

public class BrowserActions {
    private final WebDriver driver;
    // initializing the driver
    public BrowserActions(WebDriver driver) {
        this.driver = driver;
    }
    // Maximize window
    public void maximizeWindow() {
        driver.manage().window().maximize();
    }
    // get current webPage's url
    public String getCurrentUrl() {
       String url = driver.getCurrentUrl();
        LogsManager.info(String.format("Current URL: %s", url));
       return url;

    }
    //Navigate to a specific URL
    public void navigateTo(String url) {
        driver.get(url);
        LogsManager.info(String.format("Navigating to URL: %s", url));

    }
    // Refresh Page
    public void refreshPage() {
        driver.navigate().refresh();
    }
    // close current window
    public void closeCurrentWindow() {
        driver.close();
    }
    // open a new window
    public void openNewWindow() {
        driver.switchTo().newWindow(WindowType.WINDOW);
    }
    // Close any extra tab opened by a browser extension and switch back to the main tab
    public BrowserActions closeExtentionTab() {
        String originalWindow = driver.getWindowHandle();
        for (String handle : driver.getWindowHandles()) {
            if (!handle.equals(originalWindow)) {
                driver.switchTo().window(handle);
                driver.close();
                LogsManager.info("Closed extension tab: " + handle);
            }
        }
        driver.switchTo().window(originalWindow);
        return this;
    }

}

