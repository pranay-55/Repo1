package com.comcast.crm.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.comcast.crm.generic.fileutility.WebDriverUtility;

 
public class LoginPageAssertion extends  WebDriverUtility{
	//object creation
	
	WebDriver driver;
	
	public LoginPageAssertion(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}

	@FindBy(name="user_name")
	private WebElement username;
	
	@FindBy(name="user_password")
	private WebElement password;
	
	@FindBy(id="submitButton")
	private WebElement loginBTn;
	
	
	

	public WebElement getUsername() {
		return username;
	}

	public WebElement getPassword() {
		return password;
	}

	public WebElement getLoginBTn() {
		return loginBTn;
	}
	
	public void loginTo(String username, String password) {
		implicitWait(driver);
		maximizeTheBrowser(driver);

		getUsername().sendKeys(username);
	    getPassword().sendKeys(password);
	    getLoginBTn().click();
	}

	
	
	
}
