package com.automationexercise.pages;

import com.automationexercise.drivers.GUIDriver;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class SignupPage {
    private final GUIDriver driver;
    public SignupPage(GUIDriver driver) {
        this.driver = driver;
    }
    //locators
    private final By nameField = By.cssSelector("[data-qa=\"name\"]");
    private final By emailField = By.cssSelector("[data-qa=\"email\"]");
    private final By password = By.id("password");
    private final By day = By.id("days");
    private final By month = By.id("months");
    private final By year = By.id("years");
    private final By newsLetter = By.id("newsletter");
    private final By uniformOptions = By.id("optin");
    private final By firstName = By.id("first_name");
    private final By lastName = By.id("last_name");
    private final By Company = By.id("company");
    private final By address1 = By.id("address1");
    private final By address2 = By.id("address2");
    private final By Country = By.id("country");
    private final By City = By.id("city");
    private final By state = By.id("state");
    private final By zipCode = By.id("zipcode");
    private final By phone = By.id("mobile_number");
    private final By createAccount = By.cssSelector("[data-qa=\"create-account\"]");
    private final By accountCreatedLabel = By.cssSelector("b");
    private final By continueButton   = By.cssSelector("[data-qa=\"continue-button\"]");
    //actions

    @Step("Choose title {title}") // Mr or Mrs
    private SignupPage chooseTitle(String title){
        By titleLocator = By.xpath("//input[@type='"+title+"']");
        return this;
    }
    @Step("Fill Registration Form")
    public SignupPage fillRegistrationForm(String title,String password,String day,String month,
       String year,String firstName,String lastName,
       String company, String address1, String address2, String country, String city,
       String state, String zipCode, String phone) {

        driver.element().type(this.password,password);
        driver.element().selectFromDropdown(this.day,day);
        driver.element().selectFromDropdown(this.month,month);
        driver.element().selectFromDropdown(this.year,year);
        driver.element().click(newsLetter);
        driver.element().click(uniformOptions);
        driver.element().type(this.firstName,firstName);
        driver.element().type(this.lastName,lastName);
        driver.element().type(this.Company,company);
        driver.element().type(this.address1,address1);
        driver.element().type(this.address2,address2);
        driver.element().selectFromDropdown(Country,country);
        driver.element().type(this.state,state);
        driver.element().type(City,city);

        driver.element().type(this.zipCode,zipCode);
        driver.element().type(this.phone,phone);
        return this;

    }
    @Step("Click Create Account")
    public SignupPage clickCreateAccount(){
        driver.element().click(createAccount);
        return this;
    }
    //validation
    @Step("Verify account created message")
    public SignupPage verifyAccountCreatedMessage(){
        driver.verification().isElementVisible(accountCreatedLabel);
        return this;
    }
}
