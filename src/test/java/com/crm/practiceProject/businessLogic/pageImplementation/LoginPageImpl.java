package com.crm.practiceProject.businessLogic.pageImplementation;

import com.crm.practiceProject.businessLogic.pageFactory.GenericPage;
import com.crm.practiceProject.businessLogic.pageObjects.Login;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.springframework.stereotype.Component;

@Component
public class LoginPageImpl implements Login {

    private final WebDriver driver;
    public final GenericPage genericPage;

    private static final Logger log = LogManager.getLogger(LoginPageImpl.class);

    public LoginPageImpl(WebDriver driver, GenericPage genericPage){

        this.driver = driver;
        this.genericPage= genericPage;
        PageFactory.initElements(driver, this);
    }


    @Override
    public void loginIntoApp() {

            try{

                genericPage.login();
                log.info("Login in to application");
            }catch (Exception e){
                log.error("Unable to login");

            }
    }
}
