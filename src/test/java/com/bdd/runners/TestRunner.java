package com.bdd.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/resources/features/LoginDataDriven.feature",
    glue = "com.bdd.stepdefinitions",
    plugin = {"pretty", "html:target/cucumber-reports.html"},
    monochrome = true,
    tags = "@regression"
)

public class TestRunner extends AbstractTestNGCucumberTests {

}