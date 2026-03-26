package com.gunnampalli.drivers;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.gunnampalli.enums.ConfigProperties;
import com.gunnampalli.exceptions.FrameWorkExceptions;
import com.gunnampalli.utils.PropertyUtils;

import io.github.bonigarcia.wdm.WebDriverManager;

final class DriverFactory {
	private DriverFactory()
	{

	}

	static WebDriver initDriverType(String browser,String version)
	{
		WebDriver driver =null;
		String runmode = PropertyUtils.getConfigMap(ConfigProperties.RUNMODE);
		if(runmode.equalsIgnoreCase("remote"))
		{
			String port = "";
			String dockerHost = "http://192.168.99.100";
			if(browser.equalsIgnoreCase("chrome"))
			{
				ChromeOptions options = new ChromeOptions();
				options.setBrowserVersion(version);
				options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
				options.setExperimentalOption("useAutomationExtension", false);
				if(version.equalsIgnoreCase("117.0"))
				{
					port = "5551";
					
				}
				else if(version.equalsIgnoreCase("116.0"))
				{
					port = "5552";
					
				}
				
				try {
					driver = new RemoteWebDriver(new URL(dockerHost+":"+port+"/"),options);
				} catch (MalformedURLException e) {
					throw new FrameWorkExceptions("Remote Driver Failed Exception");
				}
			}
			else if(browser.equalsIgnoreCase("firefox"))
			{	
				FirefoxOptions options = new FirefoxOptions();
				options.setBrowserVersion(version);
				
				if(version.equalsIgnoreCase("117.0"))
				{
					port = "5553";
				}
				else if(version.equalsIgnoreCase("116.0"))
				{
					port = "5554";
				}
				try {
					driver = new RemoteWebDriver(new URL(dockerHost+":"+port+"/"),options);
				} catch (MalformedURLException e) {
					throw new FrameWorkExceptions("Remote Driver Failed Exception");
				}
			}
		}
		else
		{
		       if (browser.equalsIgnoreCase("chrome")) {
	                WebDriverManager.chromedriver().setup();
	                ChromeOptions options = new ChromeOptions();
	                options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
	                options.setExperimentalOption("useAutomationExtension", false);
	                driver = new org.openqa.selenium.chrome.ChromeDriver(options);
	            } else if (browser.equalsIgnoreCase("firefox")) {
	                WebDriverManager.firefoxdriver().setup();
	                driver = new org.openqa.selenium.firefox.FirefoxDriver();
	            }
		}

		return driver;
	}
}
