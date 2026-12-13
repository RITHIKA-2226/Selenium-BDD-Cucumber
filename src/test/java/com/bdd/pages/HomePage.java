package com.bdd.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
	private WebDriver driver;
	
	// Locators
	private By homePageHeading = By.tagName("h2");
	
	public boolean verifyHomePage() {

	    String actualHeading = driver.findElement(homePageHeading).getText();

	    System.out.println("Current URL: " + driver.getCurrentUrl());
	    System.out.println("Actual Heading: " + actualHeading);

	    //return actualHeading.equals("wrong Area");
	    return actualHeading.equals("Secure Area");
	}
	
	public HomePage(WebDriver driver) {
		this.driver = driver;
	}
}
