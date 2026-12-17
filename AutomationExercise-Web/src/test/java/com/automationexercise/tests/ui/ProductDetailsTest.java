package com.automationexercise.tests.ui;

import com.automationexercise.drivers.GUIDriver;
import com.automationexercise.pages.ProductDetailsPage;
import com.automationexercise.pages.ProductsPage;
import com.automationexercise.pages.components.NavigationBarComponent;
import com.automationexercise.tests.BaseTest;
import com.automationexercise.utils.dataReader.JsonReader;
import com.automationexercise.utils.dataReader.PropertyReader;
import io.qameta.allure.Description;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ProductDetailsTest extends BaseTest {
    private String productDetailsEndPoint ="/product_details/2";
    @Test
    @Description("Verify Product Details")
    public void verifyProductDetailsTC()
    {
        new ProductsPage(driver).navigate().search(testData.getJsonData("searchedProduct.name")).clickOnViewProduct(testData.getJsonData("searchedProduct.name")).VerifyProductDetails(testData.getJsonData("searchedProduct.name"), testData.getJsonData("searchedProduct.price"));


    }
    @Test
    @Description("Verify Review Message")
    public void verifyReviewMsgTC(){
        new ProductsPage(driver).navigate().searchProduct(testData.getJsonData("product1.name")).clickOnViewProduct(testData.getJsonData("product1.name")).AddReview(testData.getJsonData("review.name"),testData.getJsonData("review.email"),testData.getJsonData("review.reviewTxt")).verifyReviewMsg(testData.getJsonData("message.reviewMessage"));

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
