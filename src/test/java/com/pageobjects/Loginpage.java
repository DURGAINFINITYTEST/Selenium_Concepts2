package com.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Loginpage {

	WebDriver driver;

	public Loginpage(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver,this);

	}

	@FindBy(id = "_signin")
	WebElement loginOrSignUp;

	@FindBy(id = "uname")
	WebElement enterMobileOrMail;

	@FindBy(id = "btnLayoutContinue")
	WebElement clickSubmit;

	public void get_login(String num) {

		loginOrSignUp.click();
		enterMobileOrMail.sendKeys(num);
		clickSubmit.click();

	}
}
