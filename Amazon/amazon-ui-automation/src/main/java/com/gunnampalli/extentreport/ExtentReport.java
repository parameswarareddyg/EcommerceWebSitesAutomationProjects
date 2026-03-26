package com.gunnampalli.extentreport;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.util.Objects;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.gunnampalli.constants.FrameworkConstants;
import com.gunnampalli.enums.CategoryType;
import com.gunnampalli.exceptions.FileNotFoundException;

public final class ExtentReport {
	private ExtentReport()
	{

	}
	private static ExtentReports extentReport;

	public static void initExtentReport()
	{
		if(Objects.isNull(extentReport)) {
			extentReport = new ExtentReports();
			ExtentSparkReporter spark = new ExtentSparkReporter(FrameworkConstants.getExtentreportpath());
			extentReport.attachReporter(spark);
			spark.config().setDocumentTitle("Amazon Test");
			spark.config().setReportName("Amazon Automation Test");
			spark.config().setTheme(Theme.STANDARD);
		}
	}
	public static void flushExtentReport()
	{
		if(Objects.nonNull(extentReport))
		{
			extentReport.flush();
		}
		ExtentReportManager.unload();

		try {
			Desktop.getDesktop().browse(new File(FrameworkConstants.getExtentreportpath()).toURI());
		} catch (IOException e) {
			throw new FileNotFoundException("Extent Report not Found Eception",e);
		}

	}

	public static void createExtentTest(String testcaseName)
	{
		ExtentReportManager.setExtentTest(extentReport.createTest(testcaseName));
	}
	/**
	 * This addAuthors method will call from ListenersClass from CreateTest Method
	 * @param gunnampalli
	 */
	public static void addAuthors(String[] authors)
	{
		for (String author : authors) {
			ExtentReportManager.getExtentTest().assignAuthor(author);
		}
	}
	
	/**
	 * This addCategories method will call from ListenersClass from CreateTest Method
	 * @param gunnampalli
	 */
	public static void addCategories(CategoryType[] categoryTypes)
	{
		for (CategoryType categoryType : categoryTypes) {
			ExtentReportManager.getExtentTest().assignCategory(categoryType.toString());
		}
	}
	
	public static ExtentReports getExtentReport()
	{
		return extentReport;
	}
}
