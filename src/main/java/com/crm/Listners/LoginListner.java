package com.crm.Listners;

import java.io.IOException;
import java.time.LocalDateTime;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.crm.BaseClass.LoginBase;
import com.crm.SeleniumUtility.CapturingScreenShot;

public class LoginListner extends LoginBase implements ITestListener{
	public static ExtentSparkReporter spark = null;
	public static ExtentReports report = null;
	public static ExtentTest test = null;

	@Override
	public void onTestStart(ITestResult result) {
		String name = result.getMethod().getMethodName();
		Reporter.log(name + "is onTestStart", true);
		//Create Test and attach details
		test = report.createTest(name);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String name = result.getMethod().getMethodName();
		test.log(Status.PASS, name+" is pass");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String date = LocalDateTime.now().toString().replace(":", "-");
		String name = result.getMethod().getMethodName();
		String dynamicName = date + name;
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		test.log(Status.FAIL, name+" is fail");
		try {
			CapturingScreenShot.screenShotMethod(name, driver);
		} catch (IOException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		String name = result.getMethod().getMethodName();
		test.log(Status.SKIP, name+" is skipped");
	}

	@Override
	public void onStart(ITestContext context) {
		Reporter.log("is onStart", true);
		spark = new ExtentSparkReporter(".\\src\\test\\resources\\Reports\\sample.html");
		// configure
		spark.config().setDocumentTitle("OrangeHRM");
		spark.config().setReportName("Abhijeet");
		spark.config().setTheme(Theme.DARK);

		// ExtentReport
		report = new ExtentReports();
		report.setSystemInfo("System Name", "HP Pavilion dk0263tx");
		report.setSystemInfo("OS", "Windows 11 Home");
		report.setSystemInfo("Laptop type", "Gaming");
		report.setSystemInfo("Ghraphics card", "Nvidia Geforce GTX 1650");
		report.setSystemInfo("Ram", "8GB");

		// Attach spark to report
		report.attachReporter(spark);
	}

	@Override
	public void onFinish(ITestContext context) {
		Reporter.log("onFinish", true);
		report.flush();
		System.out.println(report);
	}

}
