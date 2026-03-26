package com.gunnampalli.pages;

import java.util.List;
import java.util.concurrent.TimeoutException;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import com.gunnampalli.drivers.DriverManager;
import com.gunnampalli.enums.ExplicitWaitStratergy;
import com.gunnampalli.exceptions.FrameWorkExceptions;
import com.gunnampalli.extentreport.ExtentLogger;
import com.gunnampalli.factories.ExplicitWaitFactory;


public class BasePage {

	protected void click(By by,ExplicitWaitStratergy explicitywaitstratergy,String elementname)
	{
		WebElement element = ExplicitWaitFactory.explicitWaitFactory(by, explicitywaitstratergy);
		element.click();
		ExtentLogger.pass(elementname+" is clicked", false);
	}
	
	protected String fetchText(By by,ExplicitWaitStratergy explicitWaitStratergy,String elementname)
	{
		WebElement element = ExplicitWaitFactory.explicitWaitFactory(by, explicitWaitStratergy);
		ExtentLogger.pass(elementname+" text is fetched", false);
		return element.getText();
	}
	
	protected boolean fetchListOfTexts(By by, ExplicitWaitStratergy explicitWaitStratergy, String elementValue) {
	    List<WebElement> elements = ExplicitWaitFactory.explicitWaitFactorys(by, explicitWaitStratergy);

	    for (WebElement element : elements) {
	        String text = element.getText().trim();
	        System.out.println("Captured text: " + text);
	        if (text.toLowerCase().contains(elementValue.toLowerCase())) {
	            return true; // short-circuit once match is found
	        }
	    }
	    return false; // no match found
	}

	protected void sendKeys(By by,ExplicitWaitStratergy explicitWaitStratergy,String elementValue)
	{
		WebElement element = ExplicitWaitFactory.explicitWaitFactory(by, explicitWaitStratergy);
		element.sendKeys(elementValue);
		ExtentLogger.pass(elementValue+" is updated in Input Field", false);
	}

	protected void dropDown(By by, ExplicitWaitStratergy explicitWaitStratergy, String dropDownIndex, String testName) {
		
	    try {
	        // small pause to let Amazon header render
	        Thread.sleep(8000);

	        WebElement element = ExplicitWaitFactory.explicitWaitFactory(by, explicitWaitStratergy);
	        Select dropDown = new Select(element);

	        int index = Integer.parseInt(dropDownIndex);
	      
	        dropDown.selectByIndex(index);

	        String selectedDropDown = dropDown.getFirstSelectedOption().getText();
	        ExtentLogger.pass("Index " + index + " selected (" + selectedDropDown + ") - " + testName, false);

	    }catch (NumberFormatException e) {
	        // Non-numeric index → expected invalid scenario
	        ExtentLogger.pass("Invalid dropdown index provided (" + dropDownIndex + ") → Exception correctly raised for " + testName, true);
	    } catch (NoSuchElementException e) {
	        // Out-of-range index → expected invalid scenario
	        ExtentLogger.pass("Index out of range (" + dropDownIndex + ") → Exception correctly raised for " + testName, true);
	    }  
	    catch (org.openqa.selenium.TimeoutException e) {
	        ExtentLogger.fail("Dropdown not found/visible: " + by.toString(),true);
	        throw new FrameWorkExceptions("Dropdown selection failed for test: " + testName, e);
	    } catch (Exception e) {
	        ExtentLogger.fail("Unexpected error selecting dropdown: " + e.getMessage(),true);
	        throw new FrameWorkExceptions("Dropdown selection failed for test: " + testName, e);
	    }
	}

	protected String getPageTitle()
	{
		return DriverManager.getDriver().getTitle();
	}
	
	protected boolean isTextDisplayed(By by, ExplicitWaitStratergy explicitWaitStratergy) {
	    try {
	        WebElement element = ExplicitWaitFactory.explicitWaitFactory(by, explicitWaitStratergy);
	        return element != null && element.isDisplayed();
	    } catch (org.openqa.selenium.TimeoutException e) {
	        return false;
	    }
	}

}

