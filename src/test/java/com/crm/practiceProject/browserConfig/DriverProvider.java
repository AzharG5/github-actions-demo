package com.crm.practiceProject.browserConfig;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.LocalFileDetector;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.net.MalformedURLException;
import java.net.URL;


@Configuration
public class DriverProvider {

    public static String BROWSER_NAME;
    private static String SELENIUM_HOST_URL;
    private static String SELENIUM_PORT = "4444";
    private static String SELENIUM_REMOTE_URL;
    private static WebDriver driver;
    private static final Logger log = LogManager.getLogger(DriverProvider.class);

    @Bean
    public static WebDriver getDriver() throws InstantiationException, IllegalAccessException, MalformedURLException {


        if(System.getProperty("browserName") !=null){
            BROWSER_NAME = System.getProperty("browserName");
        }else{
            BROWSER_NAME="chrome";
        }

        if(System.getProperty("remoteHostUrl") !=null){

            SELENIUM_HOST_URL =  System.getProperty("remoteHostUrl");
        }

        switch (BROWSER_NAME){

            case "chrome":
                ChromeBrowser chrome = ChromeBrowser.class.newInstance();
                log.info("Launching Google Chrome Browser");
                return SELENIUM_HOST_URL != null ? getRemoteWebDriver(chrome.getChromeCapabilities())
                        : chrome.getChromeDriver(chrome.getChromeCapabilities());
        }

        return driver;
    }


    private static RemoteWebDriver getRemoteWebDriver(DesiredCapabilities capabilities) throws MalformedURLException {

        SELENIUM_REMOTE_URL = "http://" + SELENIUM_HOST_URL + "/wd/hub";
        RemoteWebDriver webDriver = new RemoteWebDriver(new URL(SELENIUM_REMOTE_URL), capabilities);
        webDriver.setFileDetector(new LocalFileDetector());
        return webDriver;
    }


}
