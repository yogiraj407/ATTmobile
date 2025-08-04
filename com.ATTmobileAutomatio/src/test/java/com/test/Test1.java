package com.test;

import org.testng.annotations.Test;

import com.init.SessionCreation;
import com.pages.HomePage;

public class Test1 extends SessionCreation {

	@Test
	public void varifyIsElementClickable() {
		HomePage homePage=new HomePage(driver);
		
		homePage.clickOnElement();
		System.out.println("done");
	}
	
	
}
