package com.crm.qa.testcases;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.crm.qa.basepage.TestBase;
import com.crm.qa.page.SignUpPage;

public class SignUpTest extends TestBase {
	
	SignUpPage signUpPage;
	
	public SignUpTest(){
		super();
	}

	@BeforeMethod
	public void setUp() {
		initialization();
		signUpPage = new SignUpPage();
	}
	
	@Test(priority=0)
	public void ValidatewelcomeTitleTest() {
		String title = signUpPage.ValidatePageTitle();
		Assert.assertEquals(title,"#1 Free CRM Business Software - Free Forever");
	}
	
	@Test(priority=1)
	public void ValidateSignUpDisplayTest() {
		boolean flag = signUpPage.SignUpBtnDisplay();
		Assert.assertTrue(flag);
	}
	
	
	@Test(priority=2)
	public void ValidateRegisterPageTest() {
		String title = signUpPage.ValidateRegisterPage();
		Assert.assertEquals(title, "Free CRM");
	}
	
	@Test(priority=3)
	public void ValidateRegBtnDisplayTest() {
		signUpPage.ValidateRegisterPage();
		boolean flag = signUpPage.RegisterBtnDisplay();
		Assert.assertTrue(flag);
	}
	
	@Test(priority=4)
	public void ValidateCBDisplayTest() {
		signUpPage.ValidateRegisterPage();
		boolean flag = signUpPage.checkboxDisplay();
		Assert.assertTrue(flag);
	}
	
	@Test(priority=5)
	public void ValidateCaptchaCBDisplayTest() {
		signUpPage.ValidateRegisterPage();
		boolean flag = signUpPage.captchacheckboxDisplay();
		Assert.assertTrue(flag);
	}
	
	@Test(priority=6)
	public void validateSignUpTest() {
		signUpPage.ValidateRegisterPage();
		String text = signUpPage.validateSignUp(prop.getProperty("email-id"));
		Assert.assertEquals(text, "Almost there!");
	}
	
	@AfterMethod
	public void teardown() {
		driver.quit();
	}
}


