package com.automationexercise.tests.ui;

import com.automationexercise.apis.UserManagementAPI;
import com.automationexercise.drivers.GUIDriver;
import com.automationexercise.pages.components.NavigationBarComponent;
import com.automationexercise.pages.SignUpLoginPage;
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
@Story("User Login")
@Severity(SeverityLevel.CRITICAL)
@Owner("Mai Ahmed")
public class LoginTest extends BaseTest {


    @Test(description = "Login with valid details")
    public void validLoginTC(){
        String email = testData.getJsonData("email") + TimeManager.getTimeStamp() + "@gmail.com";

        //String name, String email, String password, String firstname, String lastname
        new UserManagementAPI().createRegisterUserAccount(
                testData.getJsonData("name"),email
                ,testData.getJsonData("password"),testData.getJsonData("firstName")
                ,testData.getJsonData("lastName")
        ).verifyUserIsCreatedSuccessfully();

        new SignUpLoginPage(driver).navigate().enterLoginEmail(email).enterLoginPassword(testData.getJsonData("password")).clickLoginButton()
                .navigationBar.verifyUserLabel(testData.getJsonData("name"));

        new UserManagementAPI().deleteUserAccountByEmail(email, testData.getJsonData("password")).verifyUserIsDeletedSuccessfully();

    }

    @Test(description = "Login with invalid email")
    public void invalidLoginUsingInvalidEmailTC(){
        String email = testData.getJsonData("email") + TimeManager.getTimeStamp()+"@gmail.com";

        //String name, String email, String password, String firstname, String lastname
        new UserManagementAPI().createRegisterUserAccount(
                testData.getJsonData("name"),email
                ,testData.getJsonData("password"),testData.getJsonData("firstname")
                ,testData.getJsonData("lastname")
        ).verifyUserIsCreatedSuccessfully();

        new SignUpLoginPage(driver).navigate().enterLoginEmail(email+"gma").enterLoginPassword(testData.getJsonData("password")).clickLoginButton()
                .verifyLoginErrorMsg(testData.getJsonData("messages.error"));

        new UserManagementAPI().deleteUserAccountByEmail(email, testData.getJsonData("password")).verifyUserIsDeletedSuccessfully();


    }


    @Test(description = "Login with invalid password")
    public void invalidLoginUsingInvalidPasswordTC(){
        String email = testData.getJsonData("email") + TimeManager.getTimeStamp()+"@gmail.com";

        //String name, String email, String password, String firstname, String lastname
        new UserManagementAPI().createRegisterUserAccount(
                testData.getJsonData("name"),email
                ,testData.getJsonData("password"),testData.getJsonData("firstname")
                ,testData.getJsonData("lastname")
        ).verifyUserIsCreatedSuccessfully();

        new SignUpLoginPage(driver).navigate().enterLoginEmail(email).enterLoginPassword(testData.getJsonData("password")+"456").clickLoginButton()
                .verifyLoginErrorMsg(testData.getJsonData("messages.error"));

        new UserManagementAPI().deleteUserAccountByEmail(email, testData.getJsonData("password")).verifyUserIsDeletedSuccessfully();


    }
    // Configuration

    @BeforeClass
    public void preCondition() {
        testData = new JsonReader("login-data");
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
