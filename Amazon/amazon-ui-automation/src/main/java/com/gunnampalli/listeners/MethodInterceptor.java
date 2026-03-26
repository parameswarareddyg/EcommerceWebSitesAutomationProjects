package com.gunnampalli.listeners;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.testng.IMethodInstance;
import org.testng.IMethodInterceptor;
import org.testng.ITestContext;

import com.gunnampalli.annotations.FrameworkAnnotation;
import com.gunnampalli.constants.FrameworkConstants;
import com.gunnampalli.enums.CategoryType;
import com.gunnampalli.enums.ConfigProperties;
import com.gunnampalli.utils.PropertyUtils;
import com.gunnampalli.utils.ReadExcelDataUtils;

public final class MethodInterceptor implements IMethodInterceptor {

	/**
	 * This Listener helps us to run only the test which is read from data.xlsx file in RUNMANAGER sheet 
	 * which is marked execute as yes
	 * This listener need to add in testng need to execute
	 */
	@Override
	public List<IMethodInstance> intercept(List<IMethodInstance> methods, ITestContext context) {
			List<Map<String,String>> list = null;
			
			list = ReadExcelDataUtils.getExcelData(FrameworkConstants.getRunmanagersheet());
			String categoryType= PropertyUtils.getConfigMap(ConfigProperties.CATEGORYTYPE);
		    List<IMethodInstance> result = new ArrayList<>();
		    
		    
			for(int i=0;i<methods.size();i++)
			{
				
				for(int j=0;j<list.size();j++)
				{
					if(methods.get(i).getMethod().getMethodName().equalsIgnoreCase(list.get(j).get("testname"))&&
							list.get(j).get("execute").equalsIgnoreCase("yes") )
					{
						CategoryType[] categories= methods.get(i).getMethod().getConstructorOrMethod().getMethod().getAnnotation(FrameworkAnnotation.class).categories();
						if(Arrays.stream(categories).anyMatch(cat -> cat.name().equalsIgnoreCase(categoryType)))
						{
							methods.get(i).getMethod().setDescription(list.get(j).get("testdescription"));
							methods.get(i).getMethod().setPriority((int)Double.parseDouble(list.get(j).get("priority")));
							methods.get(i).getMethod().setInvocationCount((int)Double.parseDouble(list.get(j).get("count")));
							result.add(methods.get(i));
						}
						
					}
				}
			}
		return result;
	}

}
