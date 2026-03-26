package com.gunnampalli.utils;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.testng.annotations.DataProvider;

import com.gunnampalli.constants.FrameworkConstants;

public final class DataProviderUtils {
	
	private static List<Map<String,String>> list = new ArrayList<>();
	
	private DataProviderUtils()
	{
		
	}
	
	
	@DataProvider(parallel = true)
	public static Object[] getData(Method m)
	{
		String testname = m.getName();
		if(list.isEmpty())
		{
			list = ReadExcelDataUtils.getExcelData(FrameworkConstants.getDatasheet());
			
		}
		
		
		List<Map<String,String>> smalllist = new ArrayList<>();
		
		for(int i=0;i<list.size();i++)
		{
			if(list.get(i).get("testname").equalsIgnoreCase(testname) && list.get(i).get("execute").equalsIgnoreCase("yes"))
			{
				smalllist.add(list.get(i));
			}
		}
		return smalllist.toArray();
		
	}

}
