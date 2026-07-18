package com.sample;

import org.testng.annotations.Test;

public class TestClass extends BaseClass {
//	@Test
	//public void TestClass()
	//{
//	ConfigReader configRead = new ConfigReader();
//	LoginTest loginTest = new LoginTest(driver);
//	loginTest.loginModule(configRead.getUsername(),configRead.getPassword());
		
		
		
		@Test(dataProvider = "login", dataProviderClass = ExcelUtilityClass.class)
	    public void TestClass(String username, String password) {

	        LoginTest loginTest = new LoginTest(driver);

	        loginTest.loginModule(username, password);

}
}