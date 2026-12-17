package com.automationexercise.pages;

import com.automationexercise.drivers.GUIDriver;
import com.automationexercise.pages.components.NavigationBarComponent;
import com.automationexercise.utils.dataReader.PropertyReader;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class SignUpLoginPage {
    public NavigationBarComponent navigationBar;
    private GUIDriver driver;
    private final String signupLoginEndpoint ="login";
    public SignUpLoginPage(GUIDriver driver) {

        this.driver = driver;
        this.navigationBar = new NavigationBarComponent(driver);
    }
    // locators
    private final By loginEmail = By.cssSelector("[data-qa=\"login-email\"]");
    private final By loginPassword = By.cssSelector("[data-qa=\"login-password\"]");
    private final By loginButton = By.cssSelector("[data-qa=\"login-button\"]");
    private final By signupName = By.cssSelector("[data-qa=\"signup-name\"]");
    private final By signupEmail = By.cssSelector("[data-qa=\"signup-email\"]");
    private final By signupButton = By.cssSelector("[data-qa=\"signup-button\"]");
    private final By signupLabel = By.cssSelector(".signup-form > h2");
    private final By loginError = By.cssSelector(".login-form p");
    private final By signupError = By.cssSelector(".signup-form p");
    //private final By loginPassword = By.name("password");

    // actions
    @Step("Navigate to Register/Login")
    public SignUpLoginPage navigate(){

    driver.browser().navigateTo(PropertyReader.getProperty("baseUrlWeb")+"/"+signupLoginEndpoint);
    return this;
    }
    @Step("Enter name {name} in the login field")
    public SignUpLoginPage enterLoginEmail(String email){
        driver.element().type(loginEmail,email);
        return this;
    }
    public SignUpLoginPage enterLoginPassword(String password){
        driver.element().type(loginPassword,password);
        return this;
    }
    @Step("Click loginButton")
    public SignUpLoginPage clickLoginButton(){
        driver.element().click(loginButton);
        return this;
    }
    @Step("Enter name {name} signupName")
    public SignUpLoginPage enterSignupName(String name){
        driver.element().type(signupName,name);
        return this;
    }
    @Step("Enter email {email} signupEmail")
    public SignUpLoginPage enterSignupEmail(String email){
        driver.element().type(signupEmail,email);
        return this;
    }
    @Step("Click on signupButton")
    public SignUpLoginPage clickSignupButton(){
        driver.element().click(signupButton);
        return new SignUpLoginPage(driver);
    }
    //validation
    @Step("Verify new user signup is visible")
    public SignUpLoginPage verifySignupIsVisible(){
        driver.verification().isElementVisible(signupLabel);
        return this;
    }
    @Step("Verify login Error Mesaage {errorMessage}")
    public SignUpLoginPage verifyLoginErrorMsg(String expectedError){
        String actualError =  driver.element().getText(loginError);
        driver.verification().Equals(actualError,expectedError,"Login error message is not same as expected");
        return this;
    }
    @Step("Verify signup Error message {errorMessage")
    public SignUpLoginPage verifySignupErrorMsg(String expectedError){
        String actualError = driver.element().getText(signupError);
        driver.verification().Equals(actualError,expectedError,"Signup error message is not same as expected");
        return this;
    }


}
