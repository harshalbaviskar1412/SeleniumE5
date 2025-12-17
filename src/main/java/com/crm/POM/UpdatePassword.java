package com.crm.POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class UpdatePassword {

	@FindBy(xpath = "(//input[@type='password'])[1]")
	private WebElement currentPassword;

	@FindBy(xpath = "(//input[@type='password'])[2]")
	private WebElement password;

	@FindBy(xpath = "(//input[@type='password'])[3]")
	private WebElement confirmPassword;

	@FindBy(xpath = "//button[text()=' Cancel ']")
	private WebElement cancel_button;

	@FindBy(css = "button[type='submit']")
	private WebElement save_button;

	public UpdatePassword(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public void cancel_button() {
		cancel_button.click();
	}

	public void save_button() {
		save_button.click();
	}

	public void currentPassword(String data) {
		currentPassword.sendKeys(data);
	}

	public void password(String data) {
		password.sendKeys(data);
		;
	}

	public void confirmPassword(String data) {
		confirmPassword.sendKeys(data);
	}
}
