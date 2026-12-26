package com.crm.practiceProject.browserConfig;

import com.crm.practiceProject.utility.Helper;
import org.openqa.selenium.UnexpectedAlertBehaviour;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.CapabilityType;
import org.openqa.selenium.remote.DesiredCapabilities;

public class ChromeBrowser {

    public DesiredCapabilities getChromeCapabilities(){

        ChromeOptions option = new ChromeOptions();

        if(System.getProperty("remoteHostUrl") !=null){

            option.addArguments("--no-sandbox");
            option.addArguments("--headless=true");

        }
        option.addArguments("--start-maximized");
        option.setExperimentalOption("useAutomationExtension", false);
        DesiredCapabilities chrome = DesiredCapabilities.chrome();
        chrome.setBrowserName("chrome");
        chrome.setJavascriptEnabled(true);
        chrome.setCapability(CapabilityType.ForSeleniumServer.ENSURING_CLEAN_SESSION, true);
        chrome.setCapability(ChromeOptions.CAPABILITY, option);
        chrome.setCapability(CapabilityType.UNEXPECTED_ALERT_BEHAVIOUR, UnexpectedAlertBehaviour.IGNORE);

        return chrome;
    }


    public ChromeDriver getChromeDriver(DesiredCapabilities cap) {

        System.setProperty("webdriver.chrome.driver" , Helper.getResourcePath("/src/test/resources/drivers/chromedriver-v143.exe"));
        return new ChromeDriver(cap);
    }

}
