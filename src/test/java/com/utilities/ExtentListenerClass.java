package com.utilities;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.testcases.BaseClass;
import com.utilities.ReadConfig;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import static com.testcases.BaseClass.driver;


public class ExtentListenerClass implements ITestListener{

    ExtentSparkReporter  htmlReporter;
    ExtentReports reports;
    ExtentTest test;

    public void configureReport()
    {
        ReadConfig readConfig = new ReadConfig();
        String timestamp = new SimpleDateFormat("yyyy.mm.dd.hh.mm.ss").format(new Date());
        String reportName = "ClothStoreTestReport-" + timestamp + ".html";
        htmlReporter = new ExtentSparkReporter(System.getProperty("user.dir") + "//reports//" + reportName);
        reports = new ExtentReports();
        reports.attachReporter(htmlReporter);

        //add system information/environment info to reports
        reports.setSystemInfo("Machine:", "testpc1");
        reports.setSystemInfo("OS", "windows 10");
        reports.setSystemInfo("browser:", readConfig.getBrowser());
        reports.setSystemInfo("user name:", "Prathamesh");

        //configuration to change look and feel of report
        htmlReporter.config().setDocumentTitle("Extent Listener Report Demo");
        htmlReporter.config().setReportName("This is my First Report");
        htmlReporter.config().setTheme(Theme.DARK);


    }

    //OnStart method is called when any Test starts.
    public void onStart(ITestContext Result)
    {
        configureReport();
        System.out.println("On Start method invoked....");
    }

    //onFinish method is called after all Tests are executed
    public void onFinish(ITestContext Result)
    {
        System.out.println("On Finished method invoked....");
        reports.flush();//it is mandatory to call flush method to ensure information is written to the started reporter.

    }



    // When Test case get failed, this method is called.

    public void onTestFailure(ITestResult Result) {
        test = reports.createTest(Result.getName());
        test.log(Status.FAIL, MarkupHelper.createLabel("Test case failed: " + Result.getName(), ExtentColor.RED));

        try {
            // Capture screenshot
            TakesScreenshot ts = (TakesScreenshot) driver;
            File src = ts.getScreenshotAs(OutputType.FILE);
            String screenShotPath = System.getProperty("user.dir") + "/screenshots/" + Result.getName() + ".png";
            File dest = new File(screenShotPath);
            dest.getParentFile().mkdirs();
            FileUtils.copyFile(src, dest);

            // Attach screenshot (larger view)
            test.addScreenCaptureFromPath(screenShotPath);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    // When Test case get Skipped, this method is called.

    public void onTestSkipped(ITestResult Result)
    {
        System.out.println("Name of test method skipped:" + Result.getName() );

        test = reports.createTest(Result.getName());
        test.log(Status.SKIP, MarkupHelper.createLabel("Name of the skip test case is: " + Result.getName() ,ExtentColor.YELLOW));
    }

    // When Test case get Started, this method is called.

    public void onTestStart(ITestResult Result)
    {
        System.out.println("Name of test method started:" + Result.getName() );

    }

    // When Test case get passed, this method is called.

    public void onTestSuccess(ITestResult Result)
    {
        System.out.println("Name of test method sucessfully executed:" + Result.getName() );

        test = reports.createTest(Result.getName());
        test.log(Status.PASS, MarkupHelper.createLabel("Name of the passed test case is: " + Result.getName() ,ExtentColor.GREEN));
    }

}
