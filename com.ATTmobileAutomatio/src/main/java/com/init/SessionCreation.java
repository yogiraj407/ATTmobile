package com.init;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import utils.ConfigurationReader;

public class SessionCreation {

	public AppiumDriver driver;
	
	@BeforeClass
	public void createSession() throws MalformedURLException {
		
		 UiAutomator2Options cap = new UiAutomator2Options();
      
			cap
			.setPlatformName (ConfigurationReader.get("PlatformName"))
			.setPlatformVersion (ConfigurationReader.get("PlatformVersion"))
			.setAutomationName (ConfigurationReader.get("AutomationName"))
			.setDeviceName (ConfigurationReader.get("DeviceName"))
			.setAppPackage (ConfigurationReader.get("AppPackage"))
			.setAppActivity (ConfigurationReader.get("AppActivity"));
			
			//.setApp (apkPath) // Optional, Drag n Drop can also be used
			//.setNoReset (true); // true: Will not install app if its already present

			
			 driver =new AndroidDriver(new URL("http://127.0.0.1:4723/"),cap);
			
			 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			 
			//print session id
			if (driver.getSessionId()!=null) {
				System.out.println("Session id is : "+driver.getSessionId());
			}else {
				
				System.out.println("Session creation failed");
			}
		
		}
	
	@Test
	public void test() {
		System.out.println("sample test");
		//Assert.fail();
	}
	
}
