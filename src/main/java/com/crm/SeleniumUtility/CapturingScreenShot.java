package com.crm.SeleniumUtility;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

import com.aventstack.extentreports.ExtentTest;
import com.crm.BaseClass.BaseClass1;

public class CapturingScreenShot extends BaseClass1 {
	public static void screenShotMethod(String name, WebDriver driver) throws IOException {
		TakesScreenshot ts = (TakesScreenshot) driver;
		File from = ts.getScreenshotAs(OutputType.FILE);
		File to = new File("\\src\\test\\resources\\ScreenShot\\" + name + ".png");
		FileHandler.copy(from, to);
	}
}
