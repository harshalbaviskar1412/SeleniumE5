package com.crm.POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPOM {
	@FindBy(name = "username")
	private WebElement username;

	@FindBy(css = "input[type = 'password']")
	private WebElement password;

	@FindBy(xpath = "//button[@type = 'submit']")
	public WebElement login_button;

	@FindBy(xpath = "//p[text() = 'Forgot your password? ']")
	private WebElement forgetPassword;

	public LoginPOM(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public void username(String data) {
		username.sendKeys(data);
	}

	public void password(String pass) {
		password.sendKeys(pass);
	}

	public void login_button() {
		login_button.click();
	}

	public void forgetPassword() {
		forgetPassword.click();
	}
}
