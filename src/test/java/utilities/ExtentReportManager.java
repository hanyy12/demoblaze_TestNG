package utilities;

import base.BaseClass;
import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager extends BaseClass {
    static ExtentReports extent;

    public static ExtentReports createInstance() {
        ExtentSparkReporter reporter = new ExtentSparkReporter("test-output/ExtentReport.html");
        reporter.config().setDocumentTitle("Automation Test Report");
        reporter.config().setReportName("TestNG + Selenium Report");

        extent = new ExtentReports();
        extent.attachReporter(reporter);
        return extent;
    }
}
