package com.sample;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseClass {
public static WebDriver driver;
ConfigReader configRead = new ConfigReader();
@BeforeMethod
public void setUp()
{
	String browser = configRead.getBrowser();
	if(browser.equalsIgnoreCase("chrome"))
	{
		driver= new ChromeDriver();
	}
	else if(browser.equalsIgnoreCase("firefox"))
	{
		driver = new FirefoxDriver();
		
	}
	else if(browser.equalsIgnoreCase("edge"))
	{
		driver = new EdgeDriver();
	}
	driver.manage().window().maximize();
	driver.get(configRead.getUrl());
}

@AfterMethod
public void tearDown()
{
	driver.quit();
}
}
