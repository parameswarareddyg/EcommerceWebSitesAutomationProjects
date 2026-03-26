package com.gunnampalli.constants;

public final class FrameworkConstants {
	
	private FrameworkConstants() {}
	
	private static final String USERDIRECTORYPATH = System.getProperty("user.dir")+"/src/test/resources";
	private static final String  EXTENTREPORTPATH = System.getProperty("user.dir")+"/ExtentReports";
	private static final String EXCELFILEPATH = USERDIRECTORYPATH +"/Excel/data.xlsx";
	private static final String DATASHEET = "DATA";
	private static final String RUNMANAGERSHEET = "RUNMANAGER";
	private static final String CONFIGFILEPATH = USERDIRECTORYPATH+"/config/config.properties";
	private static final int EXPLICITWAITTIME = 20;
	public static String getExtentreportpath() {
		return EXTENTREPORTPATH+"/index.html";
	}
	public static String getExcelfilepath() {
		return EXCELFILEPATH;
	}
	public static String getDatasheet() {
		return DATASHEET;
	}
	public static String getRunmanagersheet() {
		return RUNMANAGERSHEET;
	}
	public static String getConfigfilepath() {
		return CONFIGFILEPATH;
	}
	public static String getUserdirectorypath() {
		return USERDIRECTORYPATH;
	}
	public static int getExplicitwaittime() {
		return EXPLICITWAITTIME;
	}
}
