package com.automationexercise.pages.components;

import com.automationexercise.drivers.GUIDriver;
import com.automationexercise.pages.*;
import com.automationexercise.utils.dataReader.PropertyReader;
import com.automationexercise.utils.logs.LogsManager;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class NavigationBarComponent {
    private final GUIDriver driver;
    public NavigationBarComponent(GUIDriver driver){
        this.driver = driver;
    }
    //locators
    private final By homeButton = By.xpath("//a[.=' Home']");
    private final By productButton = By.cssSelector("a[href='/products']");
    private final By cartButton = By.cssSelector("a[href='/view_cart']");
    private final By logoutButton = By.xpath("//a[.' Logout']");
    private final By signUpLoginButton = By.xpath("//a[.=' Signup / Login']");
    private final By testCasesButton = By.xpath("//a[.=' Test Cases']");
    private final By apiButton = By.xpath("//a[.=' API Testing']");
    private final By deleteAccountButton = By.xpath("//a[.=' Delete Account']");
    private final By videoTutorials = By.xpath("//a[.=' Video Tutorials']");
    private final By contactUsButton = By.xpath("//a[.=' Contact Us']");
    private final By searchButton = By.xpath("//a[.=' Search']");
    private final By homePageLabel = By.cssSelector("h1 > span");
    private final By userLabel = By.tagName("b");
    // actions
    @Step("Navigate to Home Page")
    public NavigationBarComponent navigate(){
        driver.browser().navigateTo(PropertyReader.getProperty("baseUrlWeb"));
        return this;
    }
    @Step("Click on HomeButton")
    public NavigationBarComponent clickHomeButton(){
        driver.element().click(homeButton);
        return this;
    }
    @Step("Click on ProductButton")
    public ProductsPage clickOnProductButton(){
        driver.element().click(productButton);
        return new ProductsPage(driver);
    }
    @Step("Click on cartButton")
    public CartPage clickOnCartButton(){
        driver.element().click(cartButton);
        return new CartPage(driver);
    }
    @Step("Click on LogoutButton")
    public LogoutPage clickOnLogoutButton(){
        driver.element().click(logoutButton);
        return new LogoutPage(driver);
    }
    @Step("Click on signUpLoginButton")
    public SignUpLoginPage clickOnSignupLoginButton(){
        driver.element().click(signUpLoginButton);
        return new SignUpLoginPage(driver);
    }
    @Step("Click on TestCasesButton")
    public TestCasesPage clickOnTestCasesButton()
        {
        driver.element().click(testCasesButton);
        return new TestCasesPage(driver);
        }
    @Step("Click on DeleteAccountButton")
    public DeleteAccountPage clickOnDeleteAccountButton(){
        driver.element().click(deleteAccountButton);
        return new DeleteAccountPage(driver);
    }
    @Step("Click on ContactUsButton")
    public ContactUsPage clickOnContactUsButton(){
        driver.element().click(contactUsButton);
        return new ContactUsPage(driver);
    }

    // validation
    @Step("Verify HomePage Label")
    public NavigationBarComponent verifyHomePageLabel(){
        driver.verification().isElementVisible(homePageLabel);
        return this;
    }
    @Step("Verify UserLabel")
    public NavigationBarComponent verifyUserLabel(String expectedUserName){
        String actualName = driver.element().getText(userLabel);
        LogsManager.info("Verifying userLabelName:"+ actualName);
        driver.verification().Equals(actualName,expectedUserName,"");
        return this;
    }
}
