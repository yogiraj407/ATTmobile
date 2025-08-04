package utils;

import java.time.Duration;
import java.util.Arrays;

import org.openqa.selenium.Alert;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.PageFactory;

import com.init.SessionCreation;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class Utils  {

	private AppiumDriver driver;

	public Utils(AppiumDriver driver) {
		this.driver=driver;
		 
	}
	//Alert
	public void handleAlert(String action) {
		
		Alert alert=driver.switchTo().alert();
		
		if(action.equalsIgnoreCase("accept")) {
			alert.accept();
		}
		else if(action.equalsIgnoreCase("reject")) {
			alert.dismiss();
		}
	}
	
	public String getAlertMessage() {
		Alert alert=driver.switchTo().alert();
		return alert.getText();
	}
	
	//scroll
	
	public void scroll(String input) {
		
		
		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(new UiSelector().text(\""+input+"\"))"));

		
	}
	
	//scroll With Gestures
	public void scrollWithGestures() {
		
				PointerInput finger=new PointerInput(PointerInput.Kind.TOUCH,"finger");
				Sequence scroll=new Sequence(finger,0);	
				
				int width=driver.manage().window().getSize().width;
				int height=driver.manage().window().getSize().height;
				
				int startX = width / 2;              // center of screen (horizontal)
				int startY = (int) (height * 0.8);   // bottom 80%
				int stopY = (int) (height * 0.3); 
				
				
				
				scroll.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport()
						, startX,startY));
				
				scroll.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
	
				scroll.addAction(finger.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport()
						, startX,stopY));
				
				scroll.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

				driver.perform(Arrays.asList(scroll));
				
	}
	
	//Tap
	public void tap() {
		
		//Pointer Input initialization
		PointerInput finger=new PointerInput(PointerInput.Kind.TOUCH,"finger");
		
		//Sequence Creation
		Sequence tap=new Sequence(finger,1);
		
		//Pointer movements and actions
		tap.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), 300,300));
		tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
		tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
		
		//perform the action
		driver.perform(Arrays.asList(tap));
	}
	
	//doubleTap
		public void doubleTap() {
			
			//Pointer Input initialization
			PointerInput finger=new PointerInput(PointerInput.Kind.TOUCH,"finger");
			
			for(int i=1; i<=2;i++) {
			//Sequence Creation
			Sequence tap=new Sequence(finger,1);
			
			//Pointer movements and actions
			tap.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), 300,300));
			tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
			tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
			
			//perform the action
			driver.perform(Arrays.asList(tap));
			}
		}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
