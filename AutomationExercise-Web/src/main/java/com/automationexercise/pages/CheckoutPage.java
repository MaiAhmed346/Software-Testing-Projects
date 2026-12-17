package com.automationexercise.pages;

import com.automationexercise.drivers.GUIDriver;
import com.automationexercise.utils.dataReader.PropertyReader;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class CheckoutPage {
    private final GUIDriver driver;
    String checkoutEndPoint = "/checkout";

    public CheckoutPage(GUIDriver driver) {
        this.driver = driver;
    }

    //locators
    private final By placeOrderButton = By.cssSelector("a[href='/payment']");

    //DeliveryAddress
    private final By deliveryName = By.xpath("//ul[@id='address_delivery']/li[@class='address_firstname address_lastname']");
    private final By deliveryCompany = By.xpath("//ul[@id='address_delivery']/li[@class='address_address1 address_address2'][1]");
    private final By deliveryAddress1 = By.xpath("//ul[@id='address_delivery']/li[@class='address_address1 address_address2'][2]");
    private final By deliveryAddress2 = By.xpath("//ul[@id='address_delivery']/li[@class='address_address1 address_address2'][3]");
    private final By deliveryCityStateZip = By.xpath("//ul[@id='address_delivery']/li[@class='address_city address_state_name address_postcode']");
    private final By deliveryCountry = By.xpath("//ul[@id='address_delivery']/li[@class='address_country_name']");
    private final By deliveryPhone = By.xpath("//ul[@id='address_delivery']/li[@class='address_phone']");
    //BillingAddress
    private final By billingName = By.xpath("//ul[@id='address_invoice']/li[@class='address_firstname address_lastname']");
    private final By billingCompany = By.xpath("//ul[@id='address_invoice']/li[@class='address_address1 address_address2'][1]");
    private final By billingAddress1 = By.xpath("//ul[@id='address_invoice']/li[@class='address_address1 address_address2'][2]");
    private final By billingAddress2 = By.xpath("//ul[@id='address_invoice']/li[@class='address_address1 address_address2'][3]");
    private final By billingCityStateZip = By.xpath("//ul[@id='address_invoice']/li[@class='address_city address_state_name address_postcode']");
    private final By billingCountry = By.xpath("//ul[@id='address_invoice']/li[@class='address_country_name']");
    private final By billingPhone = By.xpath("//ul[@id='address_invoice']/li[@class='address_phone']");

    //actions
    @Step("Navigate to Checkout Page")
    public CheckoutPage navigate() {
        driver.browser().navigateTo(PropertyReader.getProperty("BaseUrlWeb") + checkoutEndPoint);
        return this;
    }

    @Step("Click on place order button")
    public paymentPage ClickOnPlaceOrder() {
        driver.element().click(placeOrderButton);
        return new paymentPage(driver);
    }

    //validations
    @Step("Verify Delivery Address")
    public CheckoutPage VerifyDeliveryAddress(String delName,String delCompany, String delAddress1,String delAddress2,String delCityStateZip, String delCountry, String delPhone) {

        driver.validation().Equals(driver.element().getText(deliveryName),delName,"Delivery Name is incorrect").Equals(driver.element().getText(deliveryCompany),delCompany,"Company is incorrect").Equals(driver.element().getText(deliveryAddress1),delAddress1,"Address is not matching").Equals(driver.element().getText(deliveryAddress2),delAddress2,"Address2 is not matching").Equals(driver.element().getText(deliveryCityStateZip),delCityStateZip,"City,State or Zip code are not matching").Equals(driver.element().getText(deliveryCountry),delCountry,"Country is not matching the addressed one").Equals(driver.element().getText(deliveryPhone),delPhone,"delivery phone not matching the address");
        return this;
    }
    @Step("Verify Billing Address")
    public CheckoutPage VerifyBillingAddress(String delName,String delCompany, String delAddress1,String delAddress2,String delCityStateZip, String delCountry, String delPhone) {

        driver.validation().Equals(driver.element().getText(billingName),delName,"Billing Name is incorrect").Equals(driver.element().getText(billingCompany),delCompany,"Billing Company is incorrect").Equals(driver.element().getText(billingAddress1),delAddress1,"Billing Address is not matching").Equals(driver.element().getText(billingAddress2),delAddress2,"Billing Address2 is not matching").Equals(driver.element().getText(billingCityStateZip),delCityStateZip,"Billing City,State or Zip code are not matching").Equals(driver.element().getText(billingCountry),delCountry,"Billing Country is not matching the addressed one").Equals(driver.element().getText(billingPhone),delPhone,"Billing phone not matching the address");
        return this;
    }
    //public  CheckoutPage verify
}