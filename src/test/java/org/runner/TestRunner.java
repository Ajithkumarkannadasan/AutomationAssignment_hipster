package org.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(

        features = "src/test/resources/features",
        glue = {"org.stepdefinitions","org.hooks"},
        plugin = { "pretty", "html:target/cucumber-report.html" },
        monochrome = true,
        dryRun = false

)

public class TestRunner extends AbstractTestNGCucumberTests {

}

