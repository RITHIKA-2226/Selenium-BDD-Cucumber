package com.bdd.stepdefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import io.cucumber.java.Scenario;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
public class Hooks {
	public static WebDriver driver;
	@Before
	public void setUp() {
		// cross browser testing
		
		String browser = System.getProperty("browser", "chrome");
		System.out.println("Selected Browser:"+browser);
	    if (browser.equalsIgnoreCase("chrome")) {
	        driver = new ChromeDriver();
	    }
	    else if (browser.equalsIgnoreCase("firefox")) {
	        driver = new FirefoxDriver();
	    }
	    else {
	        throw new IllegalArgumentException("Unsupported browser: " + browser);
	    }

	    driver.manage().window().maximize();
	}
	
	@Before("@smoke")
	public void beforeSmokeScenario() {
	    System.out.println("Before Smoke Scenario");
	}
	@Before
	public void beforeScenrio() {
		System.out.println("Before Hook: Starting the scenario");
	}
	
	/*@After
	public void afterScenario() {
		System.out.println("After Hook: Ending the scenario");
	}
	
	*/
	
	@Before(order = 1)
	public void firstBeforeHook() {
		System.out.println("First Before Hook");
	}
	
	@Before(order = 2)
	public void secondBeforeHook() {
		System.out.println("Second Before Hook");
	}
	
	@After(order = 1)
	public void firstAfterHook() {
		System.out.println("First after Hook");
	}
	
	@After(order = 2)
	public void secondAfterHook() {
		System.out.println("Second after Hook");
	}
	
	@After
	public void afterScenario(Scenario scenario) {
	    System.out.println("After Hook: Ending the scenario");
	    // take screenshot
	    if(scenario.isFailed() && driver != null) {
	    		byte[] screenshot = ((TakesScreenshot) driver)
	    				.getScreenshotAs(OutputType.BYTES);
	    		scenario.attach(screenshot, "image/png","Failed scenrio screenshot");
	    }
	    if (driver != null) {
	        driver.quit();
	    }
	}
}
