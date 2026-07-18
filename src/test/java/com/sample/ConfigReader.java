package com.sample;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
Properties property;
public ConfigReader()
{
	property = new Properties();
	try
	{
		FileInputStream fs = new FileInputStream("src/test/resources/Config.properties");
		property.load(fs);
	}
	catch(IOException e)
	{
		e.printStackTrace();
	}
	
}
public String getBrowser()
{
	return property.getProperty("browser");
}
public String getUrl()
{
	return property.getProperty("url");
}
public String getUsername()
{
	return property.getProperty("username");
}
public String getPassword()
{
	return property.getProperty("password");
}
}
