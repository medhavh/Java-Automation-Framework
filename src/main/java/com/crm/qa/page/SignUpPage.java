package com.crm.qa.page;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.crm.qa.basepage.TestBase;
import com.crm.qa.util.TestUtil;

public class SignUpPage extends TestBase {
	
	TestUtil testUtil;
	
	
	// Page objects repository
    @FindBy(xpath = "(//a[@href = \"https://api.freecrm.com/register/?lang=en\"])[1]")
    WebElement signUpBtn;
    
    @FindBy(xpath = "//*[contains(text(),'Register')]")
    WebElement register;
    
    @FindBy(id = "email-input")
    WebElement emailid;
    
    @FindBy(id = "ageree")
    WebElement checkbox;
    
    @FindBy(xpath = "//*[@title= \"reCAPTCHA\"]")
    WebElement iframe;
    
    @FindBy(xpath = "//*[@class= \"recaptcha-checkbox-border\"]")
    WebElement captchacheckbox;
    
    @FindBy(id = "sign-in-btn")
    WebElement signUp;
    
    @FindBy(xpath = "//*[contains(text(),'Almost there!')]")
    WebElement validateemail;
    
   // intializing the page objects
    
    public SignUpPage() {
    	PageFactory.initElements(driver, this);
    	testUtil = new TestUtil();
    }

    //Actions
    
    public String ValidatePageTitle() {
    return driver.getTitle();
   }
    
    public Boolean SignUpBtnDisplay() {
    	return signUpBtn.isDisplayed();
    }
    
    public String ValidateRegisterPage() {
    	signUpBtn.click();
    	return driver.getTitle();
    }
    
    public Boolean RegisterBtnDisplay() {
    	return register.isDisplayed();
    }
    
    public Boolean checkboxDisplay() {
    	return checkbox.isDisplayed();
    }
    
    public Boolean captchacheckboxDisplay() {
    	testUtil.ScrollDown();
    	testUtil.frameSwitch(iframe);
    	return captchacheckbox.isDisplayed();
    }
    
    public String validateSignUp(String email) {
    	emailid.sendKeys(email);
    	checkbox.click();
    	testUtil.ScrollDown();
    	testUtil.frameSwitch(iframe);
    	captchacheckbox.click();
    	testUtil.defaultContent();
    	signUp.click();
    	return validateemail.getText();
    }
 
}
