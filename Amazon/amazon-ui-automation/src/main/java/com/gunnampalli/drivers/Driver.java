package com.gunnampalli.drivers;

import java.util.Objects;

import com.gunnampalli.enums.ConfigProperties;
import com.gunnampalli.utils.PropertyUtils;

public final class Driver {
	private Driver()
	{
		
	}

	public static void initDrivers(String browser,String version)
	{
		if(Objects.isNull(DriverManager.getDriver()))
		{
			DriverManager.setDriver(DriverFactory.initDriverType(browser, version));
			DriverManager.getDriver().manage().window().maximize();
			DriverManager.getDriver().get(PropertyUtils.getConfigMap(ConfigProperties.URL));
		}
	}
	
	public static void tearDownDrivers()
	{
		if(Objects.nonNull(DriverManager.getDriver()))
		{
			DriverManager.getDriver().quit();
			DriverManager.unload();
		}
		
	}
}
