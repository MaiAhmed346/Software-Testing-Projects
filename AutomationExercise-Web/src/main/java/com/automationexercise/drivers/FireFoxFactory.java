package com.automationexercise.drivers;

import com.automationexercise.utils.dataReader.PropertyReader;
import com.automationexercise.utils.logs.LogsManager;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.URI;

public class FireFoxFactory extends AbstractDriver {

    private FirefoxOptions getOptions() {
        FirefoxOptions options = new FirefoxOptions();
        options.setPageLoadStrategy(PageLoadStrategy.NORMAL);
        options.addArguments("--start-maximized");
        options.addPreference("dom.webnotifications.enabled", false);

        if (PropertyReader.getProperty("executionType").equalsIgnoreCase("LocalHeadless") ||
                PropertyReader.getProperty("executionType").equalsIgnoreCase("Remote")) {
            options.addArguments("--headless");
        }
        return options;
    }

    @Override
    public WebDriver createDriver() {
        if(PropertyReader.getProperty("executionType").equalsIgnoreCase("Local")||
        PropertyReader.getProperty("executionType").equalsIgnoreCase("LocalHeadless")) {
            return new FirefoxDriver(getOptions());
        }
        else if(PropertyReader.getProperty("executionType").equalsIgnoreCase("Remote")) {
            try {


            return new RemoteWebDriver(
                    new URI("http://"+ PropertyReader.getProperty("remoteHost") + ":" +PropertyReader.getProperty("remotePort")
                            + "/wd/hub").toURL(),getOptions()
                    );
        }
            catch (Exception e) {
                LogsManager.error("Error creating FirefoxDriver"+ e.getMessage());
                throw new RuntimeException("Error calling webdriver",e);
            }
        }
        else {

            throw new IllegalArgumentException("Invalid execution type." + PropertyReader.getProperty("executionType")); }

    }
}
