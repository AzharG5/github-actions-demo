package com.crm.practiceProject.stepDefs;


import com.crm.practiceProject.config.Config;
import com.crm.practiceProject.config.TestContextInitializer;
import io.cucumber.spring.CucumberContextConfiguration;
import org.springframework.test.context.ContextConfiguration;


@ContextConfiguration(classes = {Config.class}, initializers = { TestContextInitializer.class })
@CucumberContextConfiguration
public class CucumberSpringSteps {
}
