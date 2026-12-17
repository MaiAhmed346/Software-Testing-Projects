package com.automationexercise.tests.ui;

import com.automationexercise.drivers.GUIDriver;
import com.automationexercise.pages.ProductsPage;
import com.automationexercise.pages.components.NavigationBarComponent;
import com.automationexercise.tests.BaseTest;
import com.automationexercise.utils.dataReader.JsonReader;
import io.qameta.allure.*;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


@Epic("Automation Exercise")
@Feature("UI Products Management")
@Story("Products Management")
@Severity(SeverityLevel.CRITICAL)
@Owner("Mai Ahmed")
public class ProductsTest extends BaseTest {

    @Test
    @Description("Search for a product and validate its details")
    public void searchForProduct()
    {
        new ProductsPage(driver).navigate().search(testData.getJsonData("product1.name")).clickOnViewProduct(testData.getJsonData("product1.name")).VerifyProductDetails(testData.getJsonData("product1.name"), testData.getJsonData("product1.price"));
    }

    @Test
    @Description("Add a product to the cart without logging in")
    public void  addProductToTheCartWithoutLoggingIn()
    {
        new ProductsPage(driver).navigate().addProductToCartWithHover(testData.getJsonData("product1.name")).validateItemAddedLabel(testData.getJsonData("message.cartAdded"));
    }
    @Test
    @Description("Add multipleProducts to the cart without logging in")
    public void  addMultipleProductToTheCartWithoutLoggingIn()
    {
        new ProductsPage(driver).navigate().addProductToCartWithHover(testData.getJsonData("product1.name")).validateItemAddedLabel(testData.getJsonData("message.cartAdded")).clickOnContinueShopping().addProductToCartWithHover(testData.getJsonData("product2.name")).validateItemAddedLabel(testData.getJsonData("message.cartAdded"));

    }
    // configuration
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
