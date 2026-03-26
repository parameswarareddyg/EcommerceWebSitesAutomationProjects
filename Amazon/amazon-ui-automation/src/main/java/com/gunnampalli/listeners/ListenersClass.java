package com.gunnampalli.listeners;

import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.gunnampalli.annotations.FrameworkAnnotation;
import com.gunnampalli.enums.ResultType;
import com.gunnampalli.extentreport.ExtentLogger;
import com.gunnampalli.extentreport.ExtentReport;
import com.gunnampalli.utils.ELKUtils;

public final class ListenersClass implements ITestListener,ISuiteListener{

	@Override
	public void onStart(ISuite suite) {
		ExtentReport.initExtentReport();
	}

	@Override
	public void onFinish(ISuite suite) {
		ExtentReport.flushExtentReport();
	}

	@Override
	public void onTestStart(ITestResult result) {
		ExtentReport.createExtentTest(result.getMethod().getMethodName());
		ExtentReport.addAuthors(result.getMethod().getConstructorOrMethod().getMethod().getAnnotation(FrameworkAnnotation.class).authors());
		ExtentReport.addCategories(result.getMethod().getConstructorOrMethod().getMethod().getAnnotation(FrameworkAnnotation.class).categories());
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		 ExtentLogger.pass(result.getMethod().getDescription(),false);
		 ELKUtils.sendDetailstoELK(result.getMethod().getMethodName(), ResultType.PASS.toString());
	}

	@Override
	public void onTestFailure(ITestResult result) {
		ExtentLogger.fail(result.getMethod().getDescription(),true);
		ExtentLogger.fail(result.getThrowable().toString(),true);
		ExtentLogger.fail(result.getThrowable().getStackTrace().toString(),true);
		ELKUtils.sendDetailstoELK(result.getMethod().getMethodName(), ResultType.FAIL.toString());
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		ExtentLogger.skip(result.getMethod().getDescription(),false);
		ELKUtils.sendDetailstoELK(result.getMethod().getMethodName(), ResultType.SKIP.toString());
	}
}
