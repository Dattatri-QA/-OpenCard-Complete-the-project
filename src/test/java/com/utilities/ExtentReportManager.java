package com.utilities;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.baseClass.BaseClass;

public class ExtentReportManager implements ITestListener {

    public ExtentSparkReporter sparkReporter;
    public ExtentReports extent;
    public ExtentTest test;
    String repName;

    @Override
    public void onStart(ITestContext testContext) {
        String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
        repName = "Test-Report-" + timeStamp + ".html";

        sparkReporter = new ExtentSparkReporter(".\\reports\\" + repName);
        sparkReporter.config().setDocumentTitle("OpenCart Automation Report");
        sparkReporter.config().setReportName("OpenCart Functional Testing");
        sparkReporter.config().setTheme(Theme.DARK);

        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);

        extent.setSystemInfo("Application", "OpenCart");
        extent.setSystemInfo("Module", "Admin");
        extent.setSystemInfo("Sub Module", "Customers");
        extent.setSystemInfo("Tester", System.getProperty("user.name"));
        extent.setSystemInfo("Environment", "QA");

        String os = testContext.getCurrentXmlTest().getParameter("os");
        String browser = testContext.getCurrentXmlTest().getParameter("browser");

        extent.setSystemInfo("Operating System", os != null ? os : "Unknown");
        extent.setSystemInfo("Browser", browser != null ? browser : "Unknown");

        List<String> includedGroups = testContext.getCurrentXmlTest().getIncludedGroups();
        if (!includedGroups.isEmpty()) {
            extent.setSystemInfo("Groups", includedGroups.toString());
        }
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test = extent.createTest(result.getMethod().getMethodName());
        test.assignCategory(result.getMethod().getGroups());
        test.log(Status.PASS, result.getName() + " passed successfully");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        test = extent.createTest(result.getMethod().getMethodName());
        test.assignCategory(result.getMethod().getGroups());

        test.log(Status.FAIL, result.getName() + " failed");
        test.log(Status.FAIL, result.getThrowable());

        try {
            if (BaseClass.driver != null) {
                String imgPath = null;
				try {
					imgPath = BaseClass.captureScreen(result.getName());
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
                test.addScreenCaptureFromPath(imgPath);
            } else {
                test.log(Status.WARNING, "WebDriver is null. Screenshot not captured.");
            }
        } catch (Exception e) {
            test.log(Status.FAIL, "Exception while capturing screenshot: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        test = extent.createTest(result.getMethod().getMethodName());
        test.assignCategory(result.getMethod().getGroups());

        test.log(Status.SKIP, result.getName() + " was skipped");
        if (result.getThrowable() != null) {
            test.log(Status.SKIP, result.getThrowable().getMessage());
        }
    }

    @Override
    public void onFinish(ITestContext testContext) {
        extent.flush();

        String reportPath = System.getProperty("user.dir") + "\\reports\\" + repName;
        File extentReport = new File(reportPath);

        try {
            Desktop.getDesktop().browse(extentReport.toURI());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
/*
 * public static void sendExtentReport(String repName) { try {
 * 
 * URL url = new URL("file:///" + System.getProperty("user.dir") + "/reports/" +
 * repName);
 * 
 * ImageHtmlEmail email = new ImageHtmlEmail(); email.setDataSourceResolver(new
 * DataSourceUrlResolver(url)); email.setHostName("smtp.googlemail.com");
 * email.setSmtpPort(465); email.setAuthenticator(new
 * DefaultAuthenticator("dattatribiradar793@gmail.com", "Testing@#123"));
 * 
 * email.setSSLOnConnect(true);
 * 
 * email.setFrom("dattatribiradar793@gmail.com  ");
 * email.setSubject("Test Results");
 * email.setMsg("Please find attached the test report.");
 * email.addTo("dattatribiradar321@gmail.com");
 * 
 * email.attach(url, "Extent Report", "Please check the attached report.");
 * 
 * email.send();
 * System.out.println("✅ Email sent successfully with Extent Report!");
 * 
 * } catch (Exception e) { e.printStackTrace(); } } }
 */