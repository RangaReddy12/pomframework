package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;
import org.testng.Reporter;

public class AdminLoginPage {
	WebDriver driver;
	public AdminLoginPage(WebDriver driver)
	{
		this.driver=driver;
	}
//define Repository
	@FindBy(name = "username")
	WebElement ObjUser;
	@FindBy(xpath = "//input[@id='password']")
	WebElement Objpass;
	@FindBy(id ="btnsubmit")
	WebElement Objlogin;
	@FindBy(xpath = "//span[contains(text(),'Dashboard')]")
	WebElement capturetext;
	//write method
	public void ERP_Login(String username,String password) throws Throwable
	{
		Thread.sleep(1000);
		ObjUser.clear();
		ObjUser.sendKeys(username);
		Objpass.clear();
		Objpass.sendKeys(password);
		Objlogin.click();
		String Expected = "dashboard";
		String Actual = driver.getCurrentUrl();
		if(Actual.contains(Expected))
		{
			Reporter.log("Login success",true);
		}
		else
		{
			Reporter.log("Login Unsuccess",true);
		}
	}
	
	
	
}
