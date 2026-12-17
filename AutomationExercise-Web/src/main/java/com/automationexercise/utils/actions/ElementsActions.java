package com.automationexercise.utils.actions;

import com.automationexercise.utils.WaitManager;
import com.automationexercise.utils.logs.LogsManager;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import java.io.File;

public class ElementsActions {
    private final WebDriver driver;
    private WaitManager waitManager;

    public ElementsActions(WebDriver driver) {
        this.driver = driver;
        this.waitManager = new WaitManager(driver);
    }

    // Clicking
    public ElementsActions click(By locator) {
        waitManager.fluentWait().until(d -> {
            try {
                WebElement element = d.findElement(locator);

                scrollToElementJS(locator);

                element = d.findElement(locator);

                if (element.isDisplayed() && element.isEnabled()) {
                    element.click();
                    LogsManager.info("Clicked on element: " + locator);
                    return true;
                }

                return false;

            } catch (Exception e) {
                LogsManager.error("Click failed on " + locator +
                        " | " + e.getClass().getSimpleName() +
                        " | " + e.getMessage());
                return false;
            }
        });

        return this;
    }
    //hover and click
    // Hover on a parent element and click a child/overlay element without re-scrolling
    public ElementsActions hoverAndClick(By hoverLocator, By clickLocator) {
        waitManager.fluentWait().until(d -> {
            try {
                scrollToElementJS(hoverLocator);
                WebElement hoverElement = d.findElement(hoverLocator);
                new Actions(d).moveToElement(hoverElement).perform();

                WebElement clickElement = d.findElement(clickLocator);
                if (clickElement.isDisplayed() && clickElement.isEnabled()) {
                    clickElement.click();
                    LogsManager.info("Hovered on " + hoverLocator + " and clicked " + clickLocator);
                    return true;
                }
                return false;
            } catch (Exception e) {
                LogsManager.error("HoverAndClick failed on " + clickLocator +
                        " | " + e.getClass().getSimpleName() +
                        " | " + e.getMessage());
                return false;
            }
        });
        return this;
    }

    // Typing
    public ElementsActions type(By locator, String text) {

        waitManager.fluentWait().until(d -> {
            try {
                WebElement element = d.findElement(locator);
                scrollToElementJS(locator);
                element.clear();
                element.sendKeys(text);
                LogsManager.info("Typed Text'" + text + "'into element " + locator);
                return true;
            } catch (Exception e) {
                return false;
            }
        });
        return this;
    }
    //hovering
    // hovering
    public ElementsActions hover(By locator) {
        waitManager.fluentWait().until(d -> {
            try {
                WebElement element = d.findElement(locator);
                scrollToElementJS(locator);
                new Actions(d).moveToElement(element).perform();
                LogsManager.info("Hovered on element " + locator);
                return true;
            } catch (Exception e) {
                LogsManager.error("Hover failed: " + e.getMessage());
                return false;
            }
        });
        return this;
    }


    // Getting text
    public String getText(By locator) {
        return waitManager.fluentWait().until(d -> {
            try {
                WebElement element = d.findElement(locator);
                scrollToElementJS(locator);
                String msg = element.getText();
                LogsManager.info("Retrieved text from element: " + locator + " -Text: " + msg);
                return !msg.isEmpty() ? msg : null;
            } catch (Exception e) {
                //System.out.println("getText failed because: " + e.getClass().getSimpleName() + " - " + e.getMessage());
                return null;
            }
        });
    }
    // upload file
    public void uploadFile(By locator, String filePath) {
        String FileAbsolutePath = System.getProperty("user.dir") + File.separator+ filePath;
        waitManager.fluentWait().until(d -> {
            try {
                WebElement element = d.findElement(locator);
                scrollToElementJS(locator);
                element.sendKeys(FileAbsolutePath);
                LogsManager.info("Uploaded file to element " + FileAbsolutePath + " -File: " + locator);
                return true;
            } catch (Exception e) {
                return false;
            }
        });

    }
    // Function to find an element
    public WebElement findElement(By locator) {
       return driver.findElement(locator);
        }

    // Function to scroll to an element using JS
    public void scrollToElementJS(By locator) {
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({behavior:'auto', block:'center', inline:'center'});", findElement(locator));
    }
    // Select from dropDown
    public void selectFromDropdown(By locator, String value) {
        waitManager.fluentWait().until(d -> {
            try {
                WebElement element = d.findElement(locator);
                scrollToElementJS(locator);
                Select select = new Select(element);
                select.selectByVisibleText(value);
                LogsManager.info("Selected value: " + value+"from dropdown"+ locator);
                return true;
            }
            catch (Exception e) {
                return false;
            }
        });

    }

}
