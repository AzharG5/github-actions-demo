package com.crm.practiceProject.hooks;

import com.crm.practiceProject.browserConfig.DriverProvider;
import com.crm.practiceProject.businessLogic.pageFactory.GenericPage;
import com.crm.practiceProject.utility.Helper;
import com.google.common.base.Stopwatch;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.apache.commons.configuration2.ex.ConfigurationException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.IOException;

public class Hooks {
    
    private static WebDriver driver;
    public static String screenShotDir;
    public static Scenario scenario;
    private final GenericPage genericPage;
    public static String extentPropertiesPath = "/src/test/resources/extent.properties";

    public Hooks(WebDriver driver, GenericPage page){

     this.driver =  driver;
     this.genericPage =  page;

    }

    @Before()
    public void beforeScenario(Scenario scenario) throws ConfigurationException, IOException {

        this.scenario = scenario;
        Stopwatch.createStarted();
        scenario.getStatus();
        this.genericPage.startup();


        screenShotDir =  System.getProperty("extent.reporter.html.out").replaceFirst("Extent(.*)","screenshots/")
                + scenario.getName() + "/";
        screenShotDir = System.getProperty("user.dir")+"/reports/DummyTest";

        Helper.updateProperties("screenshot.Dir",screenShotDir, extentPropertiesPath);

    }

    @AfterStep()
    public void afterStep(Scenario scenario){

        if(scenario.isFailed()){

            Helper.addReportStepLog("<html><font color='red'><<==================== Test case FAILED==========>></font></html>");
        }

    }

    @After()
    public void logOut(){

        WebDriverWait wait;

        try{

                wait = new WebDriverWait(driver, 60);
                Thread.sleep(1500);

            ExpectedCondition<Boolean> loginURL = arg -> driver.getCurrentUrl().startsWith("https://freeCRM");
            wait.until(loginURL);

            if(DriverProvider.BROWSER_NAME.equals("chrome")){

                driver.get("chrome://settings/clearBrowserData");
                Thread.sleep(1200);

                JavascriptExecutor js = (JavascriptExecutor) driver;

                WebElement ele =  (WebElement) js.executeScript("return document.querySelector(\"body > settings-ui\").shadowRoot.querySelector(\"#main\").shadowRoot.querySelector(\"#privacy > settings-privacy-page-index\").shadowRoot.querySelector(\"#privacy\").shadowRoot.querySelector(\"settings-section > settings-clear-browsing-data-dialog-v2\").shadowRoot.querySelector(\"#deleteButton\")");
                js.executeScript("arguments[0].click", ele);

                ExpectedCondition<Boolean> urlIsCorrect = arg -> driver.getCurrentUrl().startsWith("chrome://settings/privacy");
                wait.until(urlIsCorrect);
            }


        }catch (Exception e){
            e.getMessage();
        }


    }

    
    
}
