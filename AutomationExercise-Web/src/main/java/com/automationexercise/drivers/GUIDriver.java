package com.automationexercise.drivers;

import com.automationexercise.utils.actions.AlertActions;
import com.automationexercise.utils.actions.BrowserActions;
import com.automationexercise.utils.actions.ElementsActions;
import com.automationexercise.utils.actions.FrameActions;
import com.automationexercise.utils.dataReader.PropertyReader;
import com.automationexercise.utils.logs.LogsManager;
import com.automationexercise.validations.Validation;
import com.automationexercise.validations.Verification;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ThreadGuard;

public class GUIDriver {
    private final  String browser = PropertyReader.getProperty("browserType");
    private  ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();
    public  GUIDriver(){
        LogsManager.info("Initializing GUIDriver with this browser: " + browser);
        Browser browserType = Browser.valueOf(browser.toUpperCase());
        LogsManager.info("Starting driver for browser: "+browserType);
        AbstractDriver abstractDriver = browserType.getDriverFactory(); // local
        WebDriver driver = ThreadGuard.protect(abstractDriver.createDriver());
        driverThreadLocal.set(driver);
    }
    public ElementsActions element(){
        return new ElementsActions(get());
    }
    public BrowserActions browser(){
        return new BrowserActions(get());
    }
    public AlertActions alert(){
        return new AlertActions(get());
    }
    public FrameActions frame(){
        return new FrameActions(get());
    }
    //soft assertion
    public Validation validation(){
        return new Validation(get());
    }
    // Hard assertion
    public Verification verification(){
        return new Verification(get());
    }
    public WebDriver get(){
        return driverThreadLocal.get();
    }
    public void quitDriver(){
        driverThreadLocal.get().quit();
    }
}
