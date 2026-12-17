package com.automationexercise.tests.ui;

import com.automationexercise.apis.UserManagementAPI;
import com.automationexercise.drivers.GUIDriver;
import com.automationexercise.pages.components.NavigationBarComponent;
import com.automationexercise.pages.SignUpLoginPage;
import com.automationexercise.pages.SignupPage;
import com.automationexercise.tests.BaseTest;
import com.automationexercise.utils.dataReader.JsonReader;
import com.automationexercise.utils.logs.TimeManager;
import io.qameta.allure.*;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Epic("Automation Exercise")
@Feature("UI User Management")
@Story("User Registeration")
@Severity(SeverityLevel.CRITICAL)
@Owner("Mai Ahmed")
public class RegisterTest extends BaseTest {

    // Test
    @Description("Verify User can sign up with valid data")
    @Severity(SeverityLevel.BLOCKER)
    @Test
    public void ValidSignUpTC() {
        String email = testData.getJsonData("email") + TimeManager.getTimeStamp() + "@gmail.com";
        new SignUpLoginPage(driver).navigate()
                .enterSignupName(testData.getJsonData("name"))
                .enterSignupEmail(email)
                .clickSignupButton();
                new SignupPage(driver).fillRegistrationForm(
                        testData.getJsonData("titleFemale"),
                        testData.getJsonData("password"),
                        testData.getJsonData("day"),
                        testData.getJsonData("month"),
                        testData.getJsonData("year"),
                        testData.getJsonData("firstName"),
                        testData.getJsonData("lastName"),
                        testData.getJsonData("companyName"),
                        testData.getJsonData("address1"),
                        testData.getJsonData("address2"),
                        testData.getJsonData("country"),
                        testData.getJsonData("state"),
                        testData.getJsonData("city"),
                        testData.getJsonData("zipcode"),
                        testData.getJsonData("phone")
                )
                .clickCreateAccount()
                .verifyAccountCreatedMessage();

        new UserManagementAPI().deleteUserAccountByEmail(email, testData.getJsonData("password")).verifyUserIsDeletedSuccessfully();

    }
    @Description("Verify user can't sign up with existing details")
    @Test
    public void verifyErrorMessageWhenAccountCreatedBefore() {
        String existingEmail = testData.getJsonData("email") + TimeManager.getTimeStamp() + "@gmail.com";

        // 1. Precondition -> Create a user account via API
        new UserManagementAPI().createRegisterUserAccount(
                testData.getJsonData("name"),
                existingEmail,
                testData.getJsonData("password"),
                testData.getJsonData("titleFemale"),
                testData.getJsonData("day"),
                testData.getJsonData("month"),
                testData.getJsonData("year"),
                testData.getJsonData("firstName"),
                testData.getJsonData("lastName"),
                testData.getJsonData("companyName"),
                testData.getJsonData("address1"),
                testData.getJsonData("address2"),
                testData.getJsonData("country"),
                testData.getJsonData("state"),
                testData.getJsonData("city"),
                testData.getJsonData("zipcode"),
                testData.getJsonData("phone")
        ).verifyUserIsCreatedSuccessfully();

        // 2. UI Step -> Try signing up with the EXACT SAME existingEmail
        new SignUpLoginPage(driver).navigate()
                .enterSignupName(testData.getJsonData("name"))
                .enterSignupEmail(existingEmail)
                .clickSignupButton();

        // 3. Verify the error message on SignUpLoginPage
        new SignUpLoginPage(driver)
                .verifySignupErrorMsg(testData.getJsonData("messages.error"));
    }

    // Configuration
    @BeforeClass
    public void preCondition() {
        testData = new JsonReader("register-data");
    }
    @BeforeMethod
    public void setUp() {
        driver = new GUIDriver();
        new NavigationBarComponent(driver).navigate();
    }

    @AfterMethod
    public void tearDown() {
        driver.quitDriver();
    }
}
