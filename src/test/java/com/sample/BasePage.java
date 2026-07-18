package com.sample;

import java.io.File;
import java.io.IOException;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class BasePage {
WebDriver driver; // Instance variable(i.e It is declared inside the class and outside the method)
	
	public BasePage(WebDriver driver)
	{
		this.driver = driver; //this - current object
		//this.driver - It's the current class object driver
		//driver - value passed through the constructor
	}
	
//click
public void clicking(WebElement element)
{
	element.click();
}

//SendKeys
public void enteringText(WebElement element, String text)
{
	element.sendKeys(text);
}
//getText
public String getText(WebElement element) {
    return element.getText();
}

//getAttribute
public String getAttribute(WebElement element,String attribute) {
    return element.getAttribute(attribute);
}

//clear
public void clearing(WebElement element)
{
	element.clear();
}

//Select - SelectByValue
public void byValue(WebElement element, String value )
{
	Select s = new Select(element);
	s.selectByValue(value);
}

//SelectByIndex
public void byIndex(WebElement element, int index)
{
	Select s = new Select(element);
	s.selectByIndex(index);
}

//SelectByVisibleText
public void byVisibleText(WebElement element, String text1)
{
	Select s = new Select(element);
	s.selectByVisibleText(text1);
}

//getOptions
public void gettingOptions(WebElement element, int j)
{
	Select s = new Select(element);
	List<WebElement> options = s.getOptions();
	WebElement opt =options.get(j);
	String ans =opt.getText();
}

//getAllSelectedOptions
public void allSelectedOptions(WebElement element, int k)
{
	Select s = new Select(element);
	List<WebElement> options1 = s.getAllSelectedOptions();
	WebElement opt1 =options1.get(k);
	String ans1 =opt1.getText();
}
//getFirstSelectedOption
public void firstslectedOpt(WebElement element)
{
	Select s = new Select(element);
	WebElement options2 = s.getFirstSelectedOption();
	String ans2 =options2.getText();
	
}

//deselectByIndex
public void deByIndex(WebElement element,int a)
{
	Select s = new Select(element);
	s.deselectByIndex(a);
}
//deselectByValue

public void deByValue(WebElement element,String b)
{
	Select s = new Select(element);
	s.deselectByValue(b);
}

//deselectByVisibleText
public void deByVisibleText(WebElement element,String c)
{
	Select s = new Select(element);
	s.deselectByVisibleText(c);
}

//isMultiple
public void multiple(WebElement element)
{
	Select s = new Select(element);
	s.isMultiple();
}

//moveToElement
public void movingElement(WebElement element)
{
	Actions action = new Actions(driver);
	action.moveToElement(element).perform();
}

//dragAndDrop
public void dragDrop(WebElement element,WebElement element1)
{
	Actions action = new Actions(driver);
	action.dragAndDrop(element, element1).perform();
}

//doubleClick
public void doubleClicking(WebElement element)
{
	Actions action = new Actions(driver);
	action.doubleClick(element).perform();
}

//contextClick
public void contextClicking(WebElement element)
{
	Actions action = new Actions(driver);
	action.contextClick(element).perform();
}

//takeScreenshot
public void takeScreenshot(WebElement element) throws IOException
{
	TakesScreenshot ts = (TakesScreenshot)driver;
	File screenshot = ts.getScreenshotAs(OutputType.FILE);
	File f = new File("");
	FileUtils.copyFile(screenshot, f);
}

//JavascriptExecutor 
//insert text
public void javaScript(WebElement element,String text)
{
	JavascriptExecutor js = (JavascriptExecutor) driver;
	js.executeScript("arguments[0].setAttribute('value', arguments[1]);", element, text);
			
}

//Scroll up
public void scrollUp(WebElement element)
{
	JavascriptExecutor js = (JavascriptExecutor) driver;
	js.executeScript("arguments[0].scrollIntoView(True)",element);
			
}
//Scroll Down
public void scrollDown(WebElement element)
{
	JavascriptExecutor js = (JavascriptExecutor) driver;
	js.executeScript("arguments[0].scrollIntoView(False)", element);
}

//javaScript - click
public void scrollClick(WebElement element)
{
	JavascriptExecutor js = (JavascriptExecutor) driver;
	js.executeScript("arguments[0].click()", element);
}

//isSelected
public boolean selected(WebElement element)
{
	return element.isSelected();

}

//isDisplayed
public boolean displayed(WebElement element)
{
	return element.isDisplayed();
}

//isEnabled
public boolean enabled(WebElement element)
{
	return element.isEnabled();
}
}
