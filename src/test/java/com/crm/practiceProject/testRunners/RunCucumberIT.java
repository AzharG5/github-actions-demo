package com.crm.practiceProject.testRunners;


import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.AfterClass;
import org.junit.runner.RunWith;
import org.openqa.selenium.WebDriver;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@RunWith(Cucumber.class)
@CucumberOptions(features = {"src/test/resources/features"}, plugin = { "pretty",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"}, strict = true,
                    glue = { "com.crm.practiceProject.stepDefs", "com.crm.practiceProject.hooks" }, tags = {"@Smoke"} )


public class RunCucumberIT {

    private static WebDriver driver;


    @Autowired
    public RunCucumberIT(WebDriver driver){

        this.driver = driver;
    }


    @AfterClass
    public static void shutDown(){

        System.out.println("ShutDown initiated in runner");
        driver.close();
        driver.quit();
    }

}
