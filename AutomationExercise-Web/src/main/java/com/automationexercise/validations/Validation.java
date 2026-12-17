package com.automationexercise.validations;

import com.automationexercise.utils.logs.LogsManager;
import org.openqa.selenium.WebDriver;
import org.testng.asserts.SoftAssert;

// Soft assertion for Validation
public class Validation extends BaseAssertion{
    private  static SoftAssert softAssert = new SoftAssert();
    private static boolean used =  false;
    public Validation(){
        super();
    }
    public Validation(WebDriver driver){
        super(driver);
    }

    @Override
    protected void assertTrue(boolean condition, String message) {
    softAssert.assertTrue(condition, message);
    }

    @Override
    protected void assertFalse(boolean condition, String message) {
    softAssert.assertFalse(condition, message);
    }

    @Override
    protected void assertEqual(String actual, String expected, String message) {
    softAssert.assertEquals(actual.equals(expected), message);
    }
    public static void assertAll() {
        if (!used) return;
        try {
            softAssert.assertAll();
        }
        catch (Exception e) {
            LogsManager.error("Assertion Error: All Assertions Failed", e.getMessage());
            throw e;
        }
        finally {
            softAssert = new SoftAssert();
        }
    }
}
