package com.gunnampalli.extentreport;

import com.aventstack.extentreports.ExtentTest;

public final class ExtentReportManager {
	
	private ExtentReportManager() {}

	private static ThreadLocal<ExtentTest> extentTestThread = new ThreadLocal<>();
	
	public static ExtentTest getExtentTest()
	{
		return extentTestThread.get();
	}
	
	public static void setExtentTest(ExtentTest extenttestRef)
	{
		extentTestThread.set(extenttestRef);
	}
	
	public static void unload()
	{
		extentTestThread.remove();
	}
}
