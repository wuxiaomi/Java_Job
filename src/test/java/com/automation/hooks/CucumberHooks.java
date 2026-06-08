package com.automation.hooks;

import com.automation.config.DriverManager;
import com.automation.config.WebDriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class CucumberHooks {

    @Before
    public void setUp() {
        DriverManager.setDriver(WebDriverFactory.createDriver());
    }

    @After
    public void tearDown() {
        DriverManager.quitDriver();
    }
}
