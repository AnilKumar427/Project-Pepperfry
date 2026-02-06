package runner;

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

import base.BaseTest;

public class ExtentReportManager implements ITestListener {

    public ExtentSparkReporter sparkReporter;
    public ExtentReports extent;
    public ExtentTest test;

    String repName;

    @Override
    public void onStart(ITestContext testContext) {
        System.out.println(">>> ExtentReportManager onStart triggered <<<");

        String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
        repName = "Test-Report-" + timeStamp + ".html";

        sparkReporter = new ExtentSparkReporter(System.getProperty("user.dir") + "\\reports\\" + repName);
        sparkReporter.config().setDocumentTitle("Pepperfry Automation Report");
        sparkReporter.config().setReportName("Pepperfry Functional Testing");
        sparkReporter.config().setTheme(Theme.DARK);

        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);

        // System info
        extent.setSystemInfo("Application", "Pepperfry");
        extent.setSystemInfo("Module", "Admin");
        extent.setSystemInfo("Sub Module", "Customers");
        extent.setSystemInfo("User Name", System.getProperty("user.name"));
        extent.setSystemInfo("Environment", "QA");

        String os = testContext.getCurrentXmlTest().getParameter("os");
        if (os != null) extent.setSystemInfo("Operating System", os);

        String browser = testContext.getCurrentXmlTest().getParameter("browser");
        if (browser != null) extent.setSystemInfo("Browser", browser);

        List<String> includedGroups = testContext.getCurrentXmlTest().getIncludedGroups();
        if (!includedGroups.isEmpty()) {
            extent.setSystemInfo("Groups", includedGroups.toString());
        }
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        String browser = result.getTestContext().getCurrentXmlTest().getParameter("browser");

        test = extent.createTest(result.getTestClass().getName() + " :: " + result.getName())
                     .assignCategory(result.getMethod().getGroups())
                     .assignCategory("Browser: " + browser);

        test.log(Status.PASS, result.getName() + " executed successfully on " + browser);

        try {
            String imgPath = BaseTest.captureScreen(result.getName());
            test.addScreenCaptureFromPath(imgPath);
        } catch (IOException e1) {
            e1.printStackTrace();
        }
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String browser = result.getTestContext().getCurrentXmlTest().getParameter("browser");

        test = extent.createTest(result.getTestClass().getName() + " :: " + result.getName())
                     .assignCategory(result.getMethod().getGroups())
                     .assignCategory("Browser: " + browser);

        test.log(Status.FAIL, result.getName() + " failed on " + browser);
        test.log(Status.INFO, result.getThrowable().getMessage());

        try {
            String imgPath = BaseTest.captureScreen(result.getName());
            test.addScreenCaptureFromPath(imgPath);
        } catch (IOException e1) {
            e1.printStackTrace();
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        String browser = result.getTestContext().getCurrentXmlTest().getParameter("browser");

        test = extent.createTest(result.getTestClass().getName() + " :: " + result.getName())
                     .assignCategory(result.getMethod().getGroups())
                     .assignCategory("Browser: " + browser);

        test.log(Status.SKIP, result.getName() + " skipped on " + browser);
        if (result.getThrowable() != null) {
            test.log(Status.INFO, result.getThrowable().getMessage());
        }

        try {
            String imgPath = BaseTest.captureScreen(result.getName());
            test.addScreenCaptureFromPath(imgPath);
        } catch (IOException e1) {
            e1.printStackTrace();
        }
    }

    @Override
    public void onFinish(ITestContext testContext) {
        extent.flush();

        String pathOfExtentReport = System.getProperty("user.dir") + "\\reports\\" + repName;
        File extentReport = new File(pathOfExtentReport);

        try {
            Desktop.getDesktop().browse(extentReport.toURI());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
