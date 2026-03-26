package com.gunnampalli.test;

import java.util.Map;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.gunnampalli.drivers.Driver;

public class BaseTest{
	protected BaseTest() {}
	
	@BeforeMethod
	public void setupDrivers(Object[] data)
	{
		Map<String,String> map = (Map<String,String>) data[0];
		Driver.initDrivers(map.get("browser"),map.get("version"));
	}
	
	@AfterMethod
	public void quitDrivers()
	{
		Driver.tearDownDrivers();
	}
}
