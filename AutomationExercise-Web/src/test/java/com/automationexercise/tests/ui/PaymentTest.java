package com.automationexercise.tests.ui;

import com.automationexercise.apis.UserManagementAPI;
import com.automationexercise.drivers.GUIDriver;
import com.automationexercise.pages.CartPage;
import com.automationexercise.pages.CheckoutPage;
import com.automationexercise.pages.ProductsPage;
import com.automationexercise.pages.SignUpLoginPage;
import com.automationexercise.pages.components.NavigationBarComponent;
import com.automationexercise.tests.BaseTest;
import com.automationexercise.utils.dataReader.JsonReader;
import com.automationexercise.utils.logs.TimeManager;
import io.qameta.allure.Description;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class PaymentTest extends BaseTest {
    protected JsonReader productData;
    protected JsonReader loginData;
    protected JsonReader paymentData;
    String existingEmail;
    @Test
    @Description("Register new account")
    public void registerNewAccount() {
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


    }

    @Test(dependsOnMethods = "registerNewAccount")
    @Description("Login to account")
    public void loginToAccount(){

        new SignUpLoginPage(driver).navigate().enterLoginEmail(existingEmail).enterLoginPassword(testData.getJsonData("password")).clickLoginButton()
                .navigationBar.verifyUserLabel(testData.getJsonData("name"));

    }

    @Test(dependsOnMethods = {"loginToAccount","registerNewAccount"})
    @Description("adding product to cart")
    public void addProductToCart(){
        new ProductsPage(driver).navigate().clickOnAddToCart(productData.getJsonData("product1.name")).validateItemAddedLabel(productData.getJsonData("message.cartAdded")).clickOnViewCart().verifyProductDetailsOnCartWithoutLogin(productData.getJsonData("product1.name"),productData.getJsonData("product1.price"),productData.getJsonData("product1.quantity"),productData.getJsonData("product1.total"));

    }
    @Test(dependsOnMethods = {"addProductToCart","loginToAccount","registerNewAccount"})
    @Description("click on checkout")
    public void checkOut(){
        String Name = testData.getJsonData("titleFemale")+". "+testData.getJsonData("firstName")+" "+testData.getJsonData("lastName");
        String cityStatezip = testData.getJsonData("zipcode")+" "+testData.getJsonData("city")+" "+testData.getJsonData("state");

        new CartPage(driver).proceedToCheckout().VerifyDeliveryAddress(
                Name,
                testData.getJsonData("companyName"),
                testData.getJsonData("address1"),
                testData.getJsonData("address2"),
                cityStatezip,
                testData.getJsonData("country"),
                testData.getJsonData("phone")

        );

    }
    @Test(dependsOnMethods = {"checkOut","addProductToCart","loginToAccount","registerNewAccount"})
    @Description("Verify payment process is sucessful")
    public void verifyPaymentTC(){
        new CheckoutPage(driver).ClickOnPlaceOrder().fillPaymentInfo(paymentData.getJsonData("cardName"),paymentData.getJsonData("cardNumber"),paymentData.getJsonData("cardCvv"),paymentData.getJsonData("cardExpiryMonth"),paymentData.getJsonData("cardExpiryYear")).verifyPaymentSucessMessage(paymentData.getJsonData("message.paymentSucessMsg"));

    }
    @Test(dependsOnMethods = {"verifyPaymentTC","checkOut","addProductToCart","loginToAccount","registerNewAccount"})
    public void DeleteAccountAsPostConditionTC(){
        new UserManagementAPI().deleteUserAccountByEmail(existingEmail, testData.getJsonData("password")).verifyUserIsDeletedSuccessfully();

    }
    //configuration
    @BeforeClass
    public void preCondition() {

        testData = new JsonReader("register-data");
        productData = new JsonReader("products-data");
        loginData = new JsonReader("login-data");
        paymentData = new JsonReader("payment-data");
        existingEmail = testData.getJsonData("email") + TimeManager.getTimeStamp() + "@gmail.com";

        driver = new GUIDriver();
        new NavigationBarComponent(driver).navigate();
        driver.browser().closeExtentionTab();
    }
    @AfterClass
    public void tearDown() {
        driver.quitDriver();
    }
}
