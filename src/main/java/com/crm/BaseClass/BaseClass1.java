package com.crm.BaseClass;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import com.crm.FileUtility.ReadFile;

public class BaseClass1 {;
	
	public static WebDriver driver = null;
	
	@BeforeClass
	public void perCondition() throws IOException {
		String browser = ReadFile.propertiesFile("browser");
		String url = ReadFile.propertiesFile("url");
		//String url = "https://demo.automationtesting.in/Register.html";

		if(browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		}
		else if (browser.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();			
		}
		else if(browser.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		}
		else {
			driver = new ChromeDriver();
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(url);
	}
	
	@BeforeMethod
	public void login() throws IOException {
		String username = ReadFile.propertiesFile("username");
		String password = ReadFile.propertiesFile("password");
		WebElement usernameTextFeild = driver.findElement(By.name("username"));
		usernameTextFeild.sendKeys(username);
		WebElement pass = driver.findElement(By.name("password"));
		pass.sendKeys(password);
		driver.findElement(By.cssSelector("[type='submit']")).click();
	}
	@AfterMethod
	public void logOut() {driver.findElement(By.xpath("//p[@class='oxd-userdropdown-name']")).click();
	driver.findElement(By.xpath("//ul[@class='oxd-dropdown-menu']/li[4]")).click();	
	}
	@AfterClass
	public void postCondition() {
		driver.quit();
	}
}
