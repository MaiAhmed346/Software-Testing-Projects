package com.automationexercise.validations;

import com.automationexercise.utils.WaitManager;
import com.automationexercise.utils.actions.ElementsActions;
import com.automationexercise.utils.logs.LogsManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public abstract class BaseAssertion {
    protected  WebDriver driver;
    protected  WaitManager waitManager;
    protected  ElementsActions elementsActions;
    public BaseAssertion(){

    }
    public BaseAssertion(WebDriver driver) {
        this.driver = driver;
        this.waitManager = new WaitManager(driver);
        this.elementsActions = new ElementsActions(driver);
    }
    protected abstract void assertTrue(boolean condition, String message);
    protected abstract void assertFalse(boolean condition, String message);
    protected abstract void assertEqual(String actual,String expected,String message);
    public BaseAssertion Equals(String actual,String expected,String message) {
        Assert.assertEquals(actual, expected, message);
        return this;
    }
    public void isElementVisible(By locator) {

      boolean flag =  waitManager.fluentWait().until(d ->

        {
            try {
                d.findElement(locator).isDisplayed();
                return true;
            }
            catch (Exception e){
                LogsManager.error(e.getMessage());
                return false;
            }

        });
        assertTrue(flag,"Element "+locator+" is not displayed");
    }
    //Verify Page URL
    public void assertPageURL(String expectedURL) {
       String actualURL = driver.getCurrentUrl();
       assertEqual(actualURL,expectedURL,"URL does not match Expected"+expectedURL);
    }
    // Verify page title
    public void assertPageTitle(String expectedTitle) {
        String actualTitle = driver.getTitle();
        assertEqual(actualTitle,expectedTitle,"Title does not match Expected"+expectedTitle);

    }

}
