package com.automationexercise.pages;

import com.automationexercise.drivers.GUIDriver;
import com.automationexercise.utils.logs.LogsManager;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class ProductDetailsPage  {
    private final GUIDriver driver;
    public ProductDetailsPage(GUIDriver driver) {
        this.driver = driver;
    }
    //vars
    private String productDetailsEndPoint ="/product_details/2";
    //Locators
    private final By productName = By.cssSelector(".product-information > h2");
    private final By productPrice = By.cssSelector(".product-information > span > span");
    private final By name = By.id("name");
    private final By email = By.id("email");
    private final By reviewTextSpace = By.id("review");
    private final By buttonReview = By.id("button-review");
    private final By productImage = By.cssSelector(".product-information > img");
    private final By msgReview = By.cssSelector("#review-section  span");
   //Actions
    public  ProductDetailsPage navigate(){
        driver.browser().navigateTo("BaseUrlWeb"+productDetailsEndPoint);
        return this;
    }
    public  ProductDetailsPage AddReview(String name,String email,String reviewText){
        driver.element().type(this.name,name);
        driver.element().type(this.email,email);
        driver.element().type(this.reviewTextSpace,reviewText);
        driver.element().click(buttonReview);
        return this;
    }

   //validation
    @Step("Write a product review")
    public  ProductDetailsPage VerifyProductDetails(String productName,String price){
        String actualProductName = driver.element().getText(this.productName);
        String actualProductPrice = driver.element().getText(productPrice);
        LogsManager.info("actual product name is:",actualProductName,"actual price is:",actualProductPrice);
        driver.validation().Equals(actualProductName,productName,"Product name verification failed");
        driver.validation().Equals(actualProductPrice,price,"Product price verification failed");

        return this;
    }

    @Step("Verify Review message is correct")
    public ProductDetailsPage verifyReviewMsg(String reviewText){
        String actualReviewText = driver.element().getText(msgReview);
        LogsManager.info("actual review text is:",actualReviewText);
        driver.verification().Equals(reviewText,actualReviewText,"Message is not matching");
        return this;
    }

}
