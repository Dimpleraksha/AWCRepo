	package com.qa.awc.utility;

	import java.text.SimpleDateFormat;
	import java.util.Date;

	import com.aventstack.extentreports.ExtentReports;
	import com.aventstack.extentreports.reporter.ExtentSparkReporter;

	public class ExtentManager {

	    private static ExtentReports extent;

	    public static ExtentReports getExtentReport() {

	        if (extent == null) {

	            String reportPath = System.getProperty("user.dir")
	                    + "/test-output/ExtentReport_"
	                    + new SimpleDateFormat("ddMMyyyy_HHmmss").format(new Date())
	                    + ".html";

	            ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);

	            spark.config().setDocumentTitle("Playwright Automation Report");
	            spark.config().setReportName("AWC Automation Execution");

	            extent = new ExtentReports();
	            extent.attachReporter(spark);

	            extent.setSystemInfo("Framework", "Playwright");
	            extent.setSystemInfo("Language", "Java");
	            extent.setSystemInfo("Execution", "TestNG");
	            extent.setSystemInfo("OS", System.getProperty("os.name"));
	            extent.setSystemInfo("Java Version", System.getProperty("java.version"));
	        }

	        return extent;
	    }
	}

