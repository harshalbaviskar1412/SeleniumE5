package com.crm.POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MaintanencePage {

	@FindBy(css = "input[type='password']")
	private WebElement password;
	
	@FindBy(xpath = "//button[text()=' Cancel ']")
	private WebElement cancel_button;
	
	@FindBy(css = "button[type='submit']")
	private WebElement confirm_button;
	
	public MaintanencePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public void cancel_button() {
		cancel_button.click();
	}

	public void confirm_button() {
		confirm_button.click();
	}

	public void password(String data) {
		password.sendKeys(data);
	}
}
