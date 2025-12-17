package com.crm.POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Home {
	@FindBy(xpath = "//span[@class='oxd-userdropdown-tab']")
	private WebElement dropdownmenu;

	@FindBy(xpath = "//a[text()='About']")
	private WebElement aboutOption;

	@FindBy(xpath = "//a[text()='Support']")
	private WebElement supportOption;
	
	@FindBy(xpath = "//a[text()='Change Password']")
	private WebElement changePasswordOption;
	
	@FindBy(xpath = "//a[text()='Logout']")
	private WebElement logoutOption;
	
	@FindBy(css = "button[title='Help']")
	private WebElement helpButton;
	
	@FindBy(xpath = "//button[text()=' Upgrade']")
	private WebElement upgradeButton;
	
	@FindBy(css = "button[title='Assign Leave']")
	private WebElement assignleave;
	
	@FindBy(css = "button[title='Apply Leave']")
	private WebElement applyleave;

	public Home(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public void dropdownmenu() {
		dropdownmenu.click();
	}

	public void about() {
		dropdownmenu();
		aboutOption.click();	
	}
	
	public void support() {
		dropdownmenu();
		supportOption.click();	
	}
	
	public void changePassword() {
		dropdownmenu();
		changePasswordOption.click();
	}
	
	public void logOut() {
		dropdownmenu();
		logoutOption.click();	
	}
	
	public void upgradeButton() {
		upgradeButton.click();
	}
	
	public void help() {
		helpButton.click();
	}
	
	public void assignleave() {
		assignleave.click();
	}
	
	public void applyleave() {
		applyleave.click();
	}
}
