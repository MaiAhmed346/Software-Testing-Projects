package com.automationexercise.validations;

import org.testng.Assert;
import org.openqa.selenium.WebDriver;

//Hard assertion for verification
public class Verification extends BaseAssertion{
    public Verification(){
        super();
    }
    public Verification(WebDriver driver){
        super(driver);
    }

    @Override
    protected void assertTrue(boolean condition, String message) {
        Assert.assertTrue(condition, message);
    }

    @Override
    protected void assertFalse(boolean condition, String message) {
        Assert.assertFalse(condition, message);

    }

    @Override
    protected void assertEqual(String actual, String expected, String message) {
        Assert.assertEquals(actual, expected, message);

    }
}
