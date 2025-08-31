package com.reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class Extent {

	public static ExtentReports getExtentReports() {

		String path = System.getProperty("user.dir") + "//reports//index.html";

		ExtentSparkReporter ex = new ExtentSparkReporter(path);
		ex.config().setDocumentTitle("test results");
		ex.config().setReportName("Automation Tester result");
		
		
		ExtentReports extent =new ExtentReports();
		
		extent.attachReporter(ex);
		extent.setSystemInfo("name","durga");
		return extent;
	}

}
