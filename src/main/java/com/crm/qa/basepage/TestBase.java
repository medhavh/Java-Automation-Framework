package com.crm.qa.basepage;

import java.io.FileInputStream;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestBase {
	
	public static WebDriver driver;
	public static Properties prop;
	
	
	public TestBase()  {
		try {
		prop = new Properties();		
		FileInputStream ip = new FileInputStream("/E:/workspace - Medha/SeleniumAutomationFramework/src/main/java/com/crm/qa/config/config.properties");
		prop.load(ip);
		}
		catch(FileNotFoundException e) {
		e.printStackTrace();
		}
		catch(IOException e) {
			e.printStackTrace();
			}
	}
	
	  
	public static void initialization() {
		String browsername = prop.getProperty("browser");

		if(browsername.equals("chrome")){
			driver = new ChromeDriver();
			System.out.println("driver initialized");
		}
	
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		
		driver.get(prop.getProperty("url"));
	}
		
		
		
		
	
}
 