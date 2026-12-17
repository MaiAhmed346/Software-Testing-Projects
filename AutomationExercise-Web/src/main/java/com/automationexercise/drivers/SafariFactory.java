package com.automationexercise.drivers;

import com.automationexercise.utils.dataReader.PropertyReader;
import com.automationexercise.utils.logs.LogsManager;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.safari.SafariOptions;

import java.net.URI;

// 1. Add 'extends AbstractDriver' (or your parent factory class/interface name)
public class SafariFactory extends AbstractDriver {

    public SafariOptions getSafariOptions() {
        SafariOptions options = new SafariOptions();
        options.setAcceptInsecureCerts(true);
        options.setPageLoadStrategy(PageLoadStrategy.EAGER);
        return options;
    }

    @Override
    public WebDriver createDriver() {
        String executionType = PropertyReader.getProperty("executionType");

        if (executionType.equalsIgnoreCase("Local") ||
                executionType.equalsIgnoreCase("LocalHeadless")) {
            // 2. Changed getOptions() -> getSafariOptions()
            return new SafariDriver(getSafariOptions());
        }
        else if (executionType.equalsIgnoreCase("Remote")) {
            try {
                return new RemoteWebDriver(
                        new URI("http://" + PropertyReader.getProperty("remoteHost") + ":"
                                + PropertyReader.getProperty("remotePort") + "/wd/hub").toURL(),
                        getSafariOptions() // 2. Changed getOptions() -> getSafariOptions()
                );
            } catch (Exception e) {
                // 3. Updated error message from FirefoxDriver to SafariDriver
                LogsManager.error("Error creating SafariDriver: " + e.getMessage());
                throw new RuntimeException("Error calling webdriver", e);
            }
        }
        else {
            throw new IllegalArgumentException("Invalid execution type: " + executionType);
        }
    }
}
