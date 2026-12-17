package com.automationexercise.utils.actions;

import com.automationexercise.utils.WaitManager;
import com.automationexercise.utils.logs.LogsManager;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;

public class AlertActions {
    private final WebDriver driver;
    private final WaitManager waitManager;

    public AlertActions(WebDriver driver) {
        this.driver = driver;
        this.waitManager = new WaitManager(driver);
    }

    // AcceptAlert
    public void acceptAlert() {
        waitManager.fluentWait().until(d -> {
            try {
                d.switchTo().alert().accept();
                return true;
            } catch (NoAlertPresentException e) {
                LogsManager.error("Failed to accept the alert"+ e.getMessage());
                return false;
            }
        });
    }

    // dismissAlert
    public void dismissAlert() {
        waitManager.fluentWait().until(d -> {
            try {
                d.switchTo().alert().dismiss();
                return true;
            } catch (NoAlertPresentException e) {
                LogsManager.error("Failed to dismiss the alert"+ e.getMessage());
                return false;
            }
        });
    }

    // Get Alert Text
    public String getAlertText() {
        return waitManager.fluentWait().until(d -> {
            try {
                return d.switchTo().alert().getText();
            } catch (NoAlertPresentException e) {
                LogsManager.error("Failed to get the alert text"+ e.getMessage());
                return null;
            }
        });
    }

    /**
     * Sets the text in the alert
     * @param text
     */
    public void sendAlertText(String text) {
        waitManager.fluentWait().until(d -> {
            try {
                d.switchTo().alert().sendKeys(text);
                return true;
            } catch (NoAlertPresentException e) {
                LogsManager.error("Failed to send the alert text"+ e.getMessage());
                return false;
            }
        });
    }
}
