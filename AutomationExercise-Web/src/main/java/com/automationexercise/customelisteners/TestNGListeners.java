package com.automationexercise.customelisteners;
import com.automationexercise.FileUtils;
import com.automationexercise.drivers.WebDriverProvider;
import com.automationexercise.media.ScreenRecordManager;
import com.automationexercise.media.ScreenshotsManager;
import com.automationexercise.utils.dataReader.PropertyReader;
import com.automationexercise.utils.logs.LogsManager;
import com.automationexercise.utils.report.*;
import com.automationexercise.validations.Validation;
import org.apache.commons.logging.Log;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.*;

import java.io.File;
import java.io.FileWriter;

public class TestNGListeners implements IExecutionListener, IInvokedMethodListener, ITestListener {
    public void onExecutionStart() {
        LogsManager.info("Test execution started");
        cleanTestOutputDirectory();
        LogsManager.info("Directories cleared");
        createTestOutputDirectory();
        LogsManager.info("Directories created");
        PropertyReader.loadProperties();
        LogsManager.info("Properties file loaded");
        AllureEnvironmentManager.setEnvironmentVariable();
        LogsManager.info("Environment variable set");

    }

    /** Invoked once all the suites have been run. */
    public void onExecutionFinish() {
        AllureReportGenerator.generateReport(false);
        AllureReportGenerator.copyHistory();
        AllureReportGenerator.generateReport(true);
        AllureReportGenerator.openReport(AllureReportGenerator.renameReport());
        LogsManager.info("Test execution finished");

    }
    public void beforeInvocation(IInvokedMethod method, ITestResult testResult) {
        if(method.isTestMethod()){
           ScreenRecordManager.startRecording();
           LogsManager.info("Test case"+ testResult.getName()+ "started");
        }
        // not implemented
    }

    public void afterInvocation(IInvokedMethod method, ITestResult testResult) {
        WebDriver driver = null;
        if(method.isTestMethod()){
            ScreenRecordManager.stopRecording(testResult.getTestName());
            Validation.assertAll();
            if(testResult.getInstance() instanceof WebDriverProvider provider)
                driver = provider.getWebDriver();  //initialize driver from webDriver provider
            switch (testResult.getStatus()){
              case ITestResult.SUCCESS -> ScreenshotsManager.takeFullPageScreenshot(driver,"Passed"+ testResult.getName());
                case ITestResult.FAILURE -> ScreenshotsManager.takeFullPageScreenshot(driver,"Failed"+ testResult.getName());
                case ITestResult.SKIP -> ScreenshotsManager.takeFullPageScreenshot(driver,"Skipped");
            }
            AllureAttachementManager.attachLogs();
            AllureAttachementManager.attachRecords(testResult.getName());
        }
    }
    /**
     * Invoked each time a test succeeds.

     */
    public void onTestSuccess(ITestResult result) {
        LogsManager.info("Test case"+ result.getName() + "passed");
    }

    /**
     * Invoked each time a test fails.
  */
    public void onTestFailure(ITestResult result) {
        LogsManager.info("Test case"+ result.getName() + "failed");

    }

    /**
     * Invoked each time a test is skipped.
     */
    public void onTestSkipped(ITestResult result) {
        LogsManager.info("Test case"+ result.getName() + "skipped");
    }
    // cleaning and creating dirs
    private void cleanTestOutputDirectory(){
        FileUtils.CleanDirectory(AllureConstants.RESULTS_FOLDER.toFile());
        FileUtils.CleanDirectory(new File(ScreenshotsManager.SCREENSHOTS_PATH));
        FileUtils.CleanDirectory(new File(ScreenRecordManager.RECORDINGS_PATH));
        FileUtils.clearFile(new File(LogsManager.LOGS_PATH + File.separator + "logs.log"));
    }
    private void createTestOutputDirectory(){
        FileUtils.createDirectory(ScreenshotsManager.SCREENSHOTS_PATH);
        FileUtils.createDirectory(ScreenRecordManager.RECORDINGS_PATH);

    }



}