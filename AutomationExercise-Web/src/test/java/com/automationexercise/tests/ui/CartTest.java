package com.automationexercise.tests.ui;

import com.automationexercise.drivers.GUIDriver;
import com.automationexercise.pages.ProductsPage;
import com.automationexercise.pages.components.NavigationBarComponent;
import com.automationexercise.tests.BaseTest;
import com.automationexercise.utils.dataReader.JsonReader;
import io.qameta.allure.Description;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {

    @Test
    @Description("Verify product details on cart")
    public void verifyProductDetailsTC(){
        new ProductsPage(driver).navigate().clickOnAddToCart(testData.getJsonData("product1.name")).validateItemAddedLabel(testData.getJsonData("message.cartAdded")).clickOnViewCart().verifyProductDetailsOnCartWithoutLogin(testData.getJsonData("product1.name"),testData.getJsonData("product1.price"),testData.getJsonData("product1.quantity"),testData.getJsonData("product1.total"));

    }
//configuration

@BeforeClass
public void preCondition() {
    testData = new JsonReader("products-data");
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
