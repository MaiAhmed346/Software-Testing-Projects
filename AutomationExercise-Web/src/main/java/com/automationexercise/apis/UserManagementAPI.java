package com.automationexercise.apis;

import com.automationexercise.utils.logs.LogsManager;
import com.automationexercise.validations.Verification;
import com.jayway.jsonpath.JsonPath;
import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class UserManagementAPI {
    RequestSpecification request;
    Response response;
    Verification verification;
    public UserManagementAPI() {
        // constructor
        request = RestAssured.given();
        verification = new Verification();
    }
    //endpoints
    private static final String createAccountEndpoint = "/createAccount";
    private static final String deleteAccountEndpoint = "deleteAccount";
    //TODO for updateAccount and getUserAccount details

    // API methods
    @Step("Create a new user account with full details")
    public UserManagementAPI createRegisterUserAccount(String name, String email, String password, String title
     ,String birth_day,String birth_month,String birth_year, String firstname, String lastname,String company, String address1,
     String address2 , String country, String zipcode, String state,String city,String mobile_number)
    {
        Map<String, String> formParams = new HashMap<>();
        formParams.put("name", name);
        formParams.put("email", email);
        formParams.put("password", password);
        formParams.put("title", title);
        formParams.put("birth_day", birth_day);
        formParams.put("birth_month", birth_month);
        formParams.put("birth_year", birth_year);
        formParams.put("firstname", firstname);
        formParams.put("lastname", lastname);
        formParams.put("company", company);
        formParams.put("address1", address1);
        formParams.put("address2", address2);
        formParams.put("country", country);
        formParams.put("zipcode", zipcode);
        formParams.put("state", state);
        formParams.put("city", city);
        formParams.put("mobile_number", mobile_number);
        response = request.spec(Builder.getUserManagementRequestSpecification(formParams)).post(createAccountEndpoint);
        LogsManager.info(response.toString());
        return this;
    }
    @Step("Create a new user account with minimal details")
    public UserManagementAPI createRegisterUserAccount(String name, String email, String password,
            String firstname, String lastname)
    {
        Map<String, String> formParams = new HashMap<>();
        formParams.put("name", name);
        formParams.put("email", email);
        formParams.put("password", password);
        formParams.put("title", "Mrs");
        formParams.put("birth_day", "1");
        formParams.put("birth_month", "November");
        formParams.put("birth_year", "2000");
        formParams.put("firstname", firstname);
        formParams.put("lastname", lastname);
        formParams.put("company", "company");
        formParams.put("address1", "address1");
        formParams.put("address2", "address2");
        formParams.put("country", "Canada");
        formParams.put("zipcode", "10000");
        formParams.put("state", "Cairo");
        formParams.put("city", "Cairo");
        formParams.put("mobile_number", "123456789");
        response = request.spec(Builder.getUserManagementRequestSpecification(formParams)).post(createAccountEndpoint);
        LogsManager.info(response.asPrettyString());
        return this;
    }
    @Step("Delete userAccount by Email")
    public UserManagementAPI deleteUserAccountByEmail(String email, String password)
    {
        Map<String, String> formParams = new HashMap<>();
        formParams.put("email", email);
        formParams.put("password", password);
        response = request.spec(Builder.getUserManagementRequestSpecification(formParams)).delete(deleteAccountEndpoint);
        LogsManager.info(response.asString());
        return this;
    }

    //Validation
    @Step("Verify that user is created successfully")
    public UserManagementAPI verifyUserIsCreatedSuccessfully() {
        String actualMessage = new JSONObject(response.asString()).getString("message");
        verification.Equals(actualMessage, "User created!", "User is not created successfully");
        return this;
    }
    @Step("Verify that user is deleted successfully")
    public UserManagementAPI verifyUserIsDeletedSuccessfully() {
        String actualMessage = new JSONObject(response.asString()).getString("message");
        verification.Equals(actualMessage, "Account deleted!", "User is not deleted successfully");
        return this;
    }
}
