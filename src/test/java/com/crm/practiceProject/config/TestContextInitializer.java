package com.crm.practiceProject.config;


import org.springframework.context.ApplicationContextInitializer;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.MutablePropertySources;
import org.springframework.core.io.support.ResourcePropertySource;

import java.io.IOException;
import java.util.Map;

public class TestContextInitializer implements ApplicationContextInitializer<ConfigurableApplicationContext> {

    @Override
    public void initialize(ConfigurableApplicationContext configurableApplicationContext) {

        ConfigurableEnvironment configurableEnvironment = configurableApplicationContext.getEnvironment();
        if(configurableEnvironment.getProperty("env") == null){

            System.setProperty("env","qa");
        }

        try{

           String env = System.getProperty("env");
           MutablePropertySources propertySources = configurableEnvironment.getPropertySources();
           ResourcePropertySource propertySource = new ResourcePropertySource("classpath:config/" + env + "-config.properties");
           propertySources.addFirst(propertySource);
            Map<String,Object> source = propertySource.getSource();
            for(Map.Entry property : source.entrySet()){

                System.setProperty(property.getKey().toString(), property.getValue().toString());
            }

        }catch (IOException e){
            System.exit(1);
        }

    }
}
