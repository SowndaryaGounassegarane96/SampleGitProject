package com.sample;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginTest extends BasePage {
	WebDriver driver;
	
	public LoginTest(WebDriver driver)
	{
		super(driver);
		PageFactory.initElements(driver, this);
	}
	
	//object repository
	
	@FindBy(xpath="//input[@placeholder='Username']")
	WebElement enterUsername;
	
	@FindBy(name="password")
	WebElement enterPassword;
	
	@FindBy(xpath="//button[text()=' Login ']")
	WebElement clickLoginBtn;

	
	public void loginModule(String Username, String Password)
	{
		enteringText(enterUsername,Username);
		enteringText(enterPassword,Password);
		clicking(clickLoginBtn);
	}
}
