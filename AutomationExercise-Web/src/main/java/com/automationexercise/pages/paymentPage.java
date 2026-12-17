package com.automationexercise.pages;

import com.automationexercise.drivers.GUIDriver;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class paymentPage {
    private final GUIDriver driver;
    String orderPageEndPoint ="/payment";
    public paymentPage(GUIDriver driver) {
     this.driver = driver;
    }
    //locators
    private final By nameOnCard = By.name("name_on_card");
    private final By cardNumber = By.name("card_number");
    private final By cardCVC = By.name("cvc");
    private final By cardExpirationMonth = By.name("expiry_month");
    private final By cardExpirationYear = By.name("expiry_year");
    //Your order has been placed successfully!
    private final By payButton = By.id("submit");
    private final By paymentSucessMsg = By.cssSelector("h2 > b");
    private final By downloadInvoiceButton = By.xpath("a[href^='/download_invoice/']");

    //Actions
    @Step("Fill card information")
    public paymentPage fillPaymentInfo(String cardName, String cardNumber, String cardCVC, String cardExpiryMonth, String cardExpiryYear){
       driver.element().type(nameOnCard,cardName).type(this.cardNumber,cardNumber).type(this.cardCVC,cardCVC).type(this.cardExpirationMonth,cardExpiryMonth).type(this.cardExpirationYear,cardExpiryYear)
               .click(payButton);
       return this;
    }
    @Step("Click on download invoice")
    public paymentPage clickDownloadInvoice(){
        driver.element().click(downloadInvoiceButton);
        return this;
    }
    //validation
    public paymentPage verifyPaymentSucessMessage(String expectedMessage){
        driver.verification().Equals(driver.element().getText(paymentSucessMsg),expectedMessage,"payment success message is not matching" );

        return this;
    }

}
