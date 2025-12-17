package com.crm.POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ResetPassword {
	@FindBy(css = "input[name='username']")
	private WebElement username;
	
	@FindBy(xpath = "//button[text()=' Cancel ']")
	private WebElement cancel_button;
	
	@FindBy(css = "button[type='submit']")
	private WebElement reset_button;
	
	public ResetPassword(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
 
	public void cancel() {
		cancel_button.click();
	}

	public void username() {
		username.click();
	}

	public void reset(String data) {
		reset_button.click();
	}
}
