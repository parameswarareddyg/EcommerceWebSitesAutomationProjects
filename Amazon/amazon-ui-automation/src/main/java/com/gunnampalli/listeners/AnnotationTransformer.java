package com.gunnampalli.listeners;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

import org.testng.IAnnotationTransformer;
import org.testng.annotations.ITestAnnotation;

import com.gunnampalli.utils.DataProviderUtils;

/**
 * This listener works helps us to pass DataProvider for annotation @Test instead of mentioning every test it will dynamically pass 
 * the data for each test which is mentioned @Test annotation.
 * It will execute from testng file.
 */
public final class AnnotationTransformer implements IAnnotationTransformer{
	@Override
	public void transform(ITestAnnotation annotation, Class testClass, Constructor testConstructor, Method testMethod)
	{
		annotation.setDataProvider("getData");
		annotation.setDataProviderClass(DataProviderUtils.class);
		annotation.setRetryAnalyzer(RetryFailed.class);
	}
}
