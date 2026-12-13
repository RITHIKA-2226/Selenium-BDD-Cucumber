package com.bdd.stepdefinitions;

import com.bdd.pages.LoginPage;
import org.openqa.selenium.WebDriver;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;


public class LoginSteps {
	
	LoginPage loginPage;
	
	WebDriver driver;
	
	@Given("the user is on the login page")
	public void user_is_on_the_login_page() {
		driver = Hooks.driver;
		loginPage = new LoginPage(driver);
		loginPage.openLoginPage();
	}	
	
	@When("the user enters valid username and password")
	public void user_enters_valid_credentials() {
		loginPage.enterUsername("tosmith");
		loginPage.enterPassword("SuperSecretPassword!");
	}

    @When("the user enters valid username and invalid password")
    public void user_enters_invalid_password() {
        loginPage.enterUsername("tosmith");
        loginPage.enterPassword("wrong123");
    }

    @When("the user leaves the username and password empty")
    public void user_leaves_credentials_empty() {
        System.out.println("Leaving username and password empty");
    }

    @When("clicks the login button")
    public void clicks_login_button() {
        loginPage.clickLogin();
    }

    @Then("the user should navigate to the home page")
    public void user_navigates_to_home_page() {
        System.out.println("User navigated to the home page");
    }

    @Then("an error message should be displayed")
    public void error_message_should_be_displayed() {
        System.out.println("Error message displayed");
    }

    @Then("a validation message should be displayed")
    public void validation_message_should_be_displayed() {
        System.out.println("Validation message displayed");
    }
    
    @When("the user enters {string} and {string}")
    public void user_enters_credentials(String username, String password) {
    	
    		loginPage.enterUsername(username);
    		loginPage.enterPassword(password);
    	
    }
    
    @Then("the login result should be {string}")
    public void verify_login_result(String result) {
    		System.out.println("Expected Login Result: "+ result);
    }

}
