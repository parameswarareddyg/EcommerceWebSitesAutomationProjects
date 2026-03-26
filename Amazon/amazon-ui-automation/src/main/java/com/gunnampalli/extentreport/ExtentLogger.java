package com.gunnampalli.extentreport;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.gunnampalli.enums.ConfigProperties;
import com.gunnampalli.utils.PropertyUtils;
import com.gunnampalli.utils.ScreenshotUtils;

public final class ExtentLogger {
	private ExtentLogger()
	{

	}
	private static void pass(String testcaseName)
	{
		ExtentReportManager.getExtentTest().pass(testcaseName + " is passed. ");
	}
	private static void skip(String testcaseName)
	{
		ExtentReportManager.getExtentTest().skip(testcaseName+" is skipped.");
	}
	private static void fail(String testcaseName)
	{
		ExtentReportManager.getExtentTest().fail(testcaseName+" is failed.");
	}

	public static void pass(String testcaseName,boolean isScreenshotNeeded)
	{
		if(PropertyUtils.getConfigMap(ConfigProperties.PASSTESTSCREENSHOT).equalsIgnoreCase("yes")&&isScreenshotNeeded)
		{
			ExtentReportManager.getExtentTest().pass(testcaseName+" is Passed",MediaEntityBuilder.createScreenCaptureFromBase64String(ScreenshotUtils.getBase64Image()).build());
		}
		else
		{
			pass(testcaseName);
		}
	}
	public static void fail(String testcaseName,boolean isScreenshotNeeded)
	{
		if(PropertyUtils.getConfigMap(ConfigProperties.FAILTESTSCREENSHOT).equalsIgnoreCase("yes")&&isScreenshotNeeded)
		{
			ExtentReportManager.getExtentTest().fail(testcaseName+" is Failed",MediaEntityBuilder.createScreenCaptureFromBase64String(ScreenshotUtils.getBase64Image()).build());
		}
		else
		{
			fail(testcaseName);
		}
	}
	public static void skip(String testcasName,boolean isScreenshotNeeded)
	{
		if(PropertyUtils.getConfigMap(ConfigProperties.SKIPTESTSCREENSHOT).equalsIgnoreCase("yes")&&isScreenshotNeeded)
		{
			ExtentReportManager.getExtentTest().skip(testcasName+"  is skipped",MediaEntityBuilder.createScreenCaptureFromBase64String(ScreenshotUtils.getBase64Image()).build());
		}
	}
}
