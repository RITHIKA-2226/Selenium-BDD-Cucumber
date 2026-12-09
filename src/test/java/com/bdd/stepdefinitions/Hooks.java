package com.bdd.stepdefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.After;
public class Hooks {
	@Before("@regression")
	public void beforeSmokeScenario() {
	    System.out.println("Before Smoke Scenario");
	}
	@Before
	public void beforeScenrio() {
		System.out.println("Before Hook: Starting the scenario");
	}
	
	@After
	public void afterScenario() {
		System.out.println("After Hook: Ending the scenario");
	}
	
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
	
}
