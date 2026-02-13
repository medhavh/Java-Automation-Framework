package com.crm.qa.util;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import com.crm.qa.basepage.TestBase;

public class TestUtil extends TestBase{
	
	
	JavascriptExecutor js = (JavascriptExecutor)driver;
	
	public void ScrollDown() {
	js.executeScript("window.scrollBy(0,600)");
  }
	
	public void frameSwitch(WebElement element) {
		driver.switchTo().frame(element);
	}
	
   public void defaultContent() {
	   driver.switchTo().defaultContent();
   }
}

