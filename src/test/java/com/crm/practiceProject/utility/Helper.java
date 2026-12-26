package com.crm.practiceProject.utility;

import com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter;
import org.apache.commons.configuration2.Configuration;
import org.apache.commons.configuration2.ConfigurationXMLReader;
import org.apache.commons.configuration2.PropertiesConfiguration;
import org.apache.commons.configuration2.builder.fluent.Configurations;
import org.apache.commons.configuration2.ex.ConfigurationException;
import org.apache.commons.configuration2.io.FileHandler;

import java.io.File;
import java.io.IOException;

public class Helper {




    public static String getBasePath(){

      String path =  System.getProperty("user.dir");

      return path;
    }

    public static String getResourcePath(String resource){

       String resourcePath = getBasePath()+ resource;

      return resourcePath;
    }

    public static void updateProperties(String key, String value, String filePath) throws ConfigurationException, IOException {

        Configurations configs = new Configurations();
        File file = new File(getResourcePath(filePath));

        PropertiesConfiguration config = configs.properties(file);
        config.setProperty(key, value);
        FileHandler handler = new FileHandler(config);
        handler.save(file);
    }

    public static void addReportStepLog(String logStatement){

        ExtentCucumberAdapter.addTestStepLog("<html><font style=''color:orange;'>&ensp;&nbsp;" +logStatement+ "</font></html>");

    }

}
