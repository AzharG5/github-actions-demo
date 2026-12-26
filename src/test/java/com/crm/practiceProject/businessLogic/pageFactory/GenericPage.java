package com.crm.practiceProject.businessLogic.pageFactory;

import com.crm.practiceProject.businessLogic.pageImplementation.LoginPageImpl;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;

@Component
public class GenericPage {

    @Value("${CRM-App-URL}")
    private String appURL;

    private final WebDriver driver;
    public final WebDriverWait wait;

    private static final Logger log = LogManager.getLogger(GenericPage.class);

    @Autowired
    public GenericPage(WebDriver driver){

        this.driver = driver;
        this.wait = new WebDriverWait(driver, 120);
    }

    public void startup(){

        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().pageLoadTimeout(150, TimeUnit.SECONDS);
    }

    public void login() throws InterruptedException {


        driver.get(appURL);
        Thread.sleep(1200);
        log.info("URL of the application is: "+appURL);

    }


}
