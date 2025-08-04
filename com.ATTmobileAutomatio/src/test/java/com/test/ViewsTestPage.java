package com.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.init.SessionCreation;
import com.pages.ViewsPage;

import utils.Utils;

public class ViewsTestPage extends SessionCreation {
	
	@Test
	public void varifyIsViewsClickable() {
		ViewsPage viewsPage=new ViewsPage(driver);
		
		viewsPage.clickOnViews();
		String actualresult=viewsPage.getResult();
		String expectedResult="TextSwitcher";
		Assert.assertEquals(actualresult, expectedResult,"Value not Matched");
	}

}
