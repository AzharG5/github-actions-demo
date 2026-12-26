package com.crm.practiceProject.stepDefs;

import com.crm.practiceProject.businessLogic.pageObjects.Login;
import io.cucumber.java.en.Given;
import org.openqa.selenium.WebDriver;
import org.springframework.beans.factory.annotation.Autowired;

public class CRMApplicationSteps {

    private final Login loginPage;
    private final WebDriver driver;

    @Autowired
    public CRMApplicationSteps(Login loginPage, WebDriver driver) {
        this.loginPage = loginPage;
        this.driver = driver;
    }

    @Given("^the user login into the application$")
    public void login(){

        loginPage.loginIntoApp();
    }
}
