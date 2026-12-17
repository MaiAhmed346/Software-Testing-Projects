package com.automationexercise.utils.actions;

import com.automationexercise.utils.WaitManager;
import com.automationexercise.utils.logs.LogsManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FrameActions {
    private WebDriver driver;
    private WaitManager waitManager;

    public FrameActions(WebDriver driver) {
        this.driver = driver;
        this.waitManager = new WaitManager(driver);
    }

    /**
     * switch to frame by index
     *
     * @parm of index is the index of the frame
     */
    public void switchToFrameByIndex(int index) {

        waitManager.fluentWait().until(d ->  {
            try {
                d.switchTo().frame(index);
                LogsManager.info("Switching to frame " + index);
                return true;
            } catch (Exception e) {
                return false;
            }

        });
    }
    /**
     * switch to frame by name
     *
     * @parm of name is the name of the frame
     */
    public void switchToFrameByName(String name) {
        waitManager.fluentWait().until(d ->  {
            try {
                d.switchTo().frame(name);
                LogsManager.info("Switching to frame " + name);
                return true;
            }
            catch (Exception e) {
                return false;
            }
        });
    }
    public void switchToFrameByValue(String value) {
        waitManager.fluentWait().until(d ->  {
            try {
                d.switchTo().frame(value);
                LogsManager.info("Switching to frame " + value);
                return true;
            }
            catch (Exception e) {
                return false;
            }
        });
    }
    public void switchToFrameById(String id) {
        waitManager.fluentWait().until(d ->  {
            try {
                d.switchTo().frame(id);
                return true;
            }
            catch (Exception e) {
                return false;
            }
        });
    }
    /**
     * switch to frame by web element
     */
    public void switchToFrameByWebElement(By frameLocator) {
        waitManager.fluentWait().until(d ->  {
            try {
                d.switchTo().frame(d.findElement(frameLocator));
                LogsManager.info("Switching to frame " + frameLocator);
                return true;
            }
            catch (Exception e) {
                return false;
            }
        });
    }
    /**
     * switch back to default content
     */
    public void switchFrameToDefault() {
        waitManager.fluentWait().until(d ->  {
            try {
                d.switchTo().defaultContent();
                return true;
            }
            catch (Exception e) {
                return false;
            }
        });
    }
}
