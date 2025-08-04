package com.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import utils.Utils;

public class ViewsPage {
	private Utils action;
	private AppiumDriver driver;
	
	@AndroidFindBy(accessibility="Views")
	private WebElement views;
	
	@AndroidFindBy(accessibility="TextSwitcher")
	private WebElement textSwitcher;

	
	
	public ViewsPage(AppiumDriver driver) {
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
		this.driver=driver;
		 action=new Utils(driver);
	}
	
	
	public void clickOnViews() {
		views.click();
	}
	
	public String getResult() {
		action.scrollWithGestures();
		action.scroll("TextSwitcher");
		action.tap();
		return textSwitcher.getText();	
		
	}

}
