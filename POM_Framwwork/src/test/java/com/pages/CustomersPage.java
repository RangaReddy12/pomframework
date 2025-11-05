package com.pages;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.testng.Reporter;

public class CustomersPage {
	WebDriver driver;
	public CustomersPage(WebDriver driver)
	{
		this.driver=driver;
	}
//Define Repository for suppliers module
	@FindBy(xpath = "(//a[contains(text(),'Customers')])[2]")
	WebElement Customer_link;
	@FindBy(xpath = "(//span[@data-caption='Add'])[1]")
	WebElement click_AddIcon;
	@FindBy(xpath = "//input[@id='x_Customer_Number']")
	WebElement CustomerNumber;
	@FindBy(xpath = "//input[@id='x_Customer_Name']")
	WebElement CustomerName;
	@FindBy(xpath = "//textarea[@id='x_Address']")
	WebElement CustomerAddress;
	@FindBy(xpath = "//input[@id='x_City']")
	WebElement CustomerCity;
	@FindBy(xpath = "//input[@id='x_Country']")
	WebElement CustomerCountry;
	@FindBy(xpath = "//input[@id='x_Contact_Person']")
	WebElement CustomerContactperson;
	@FindBy(xpath = "//input[@id='x_Phone_Number']")
	WebElement Customerphonenumber;
	@FindBy(xpath = "//input[@id='x__Email']")
	WebElement CustomerEmail;
	@FindBy(xpath = "//input[@id='x_Mobile_Number']")
	WebElement CustomerMobileNumber;
	@FindBy(xpath = "//input[@id='x_Notes']")
	WebElement Customernotes;
	@FindBy(id = "btnAction")
	WebElement CustomerAdd;
	@FindBy(xpath = "//button[normalize-space()='OK!']")
	WebElement clickconfirmOk;
	@FindBy(xpath = "(//button[contains(text(),'OK')])[6]")
	WebElement clickALertok;
	@FindBy(xpath = "//span[@data-caption='Search']")
	WebElement clicksearchpanel;
	@FindBy(xpath = "//input[@id='psearch']")
	WebElement searchTextbox;
	@FindBy(xpath = "//button[@id='btnsubmit']")
	WebElement clicksearchbutton;
	@FindBy(xpath = "//table[@class='table ewTable']/tbody/tr[1]/td[5]/div/span/span")
	WebElement webtable;
	//method for add supplier
	public  boolean ERP_Customer(String cname,String address,String city,String country,String cperson,
			String pnumber,String email,String mnumber,String notes) throws Throwable
	{
		Actions ac = new Actions(driver);
		ac.moveToElement(this.Customer_link).click().perform();
		Thread.sleep(1000);
		ac.moveToElement(this.click_AddIcon).click().perform();
		Thread.sleep(2000);
		String Exp_data =this.CustomerNumber.getAttribute("value");
		this.CustomerName.sendKeys(cname);
		this.CustomerAddress.sendKeys(address);
		this.CustomerCity.sendKeys(city);
		this.CustomerCountry.sendKeys(country);
		this.CustomerContactperson.sendKeys(cperson);
		this.Customerphonenumber.sendKeys(pnumber);
		this.CustomerEmail.sendKeys(email);
		this.CustomerMobileNumber.sendKeys(mnumber);
		this.Customernotes.sendKeys(notes);
		this.CustomerAdd.sendKeys(Keys.ENTER);
		Thread.sleep(2000);
		this.clickconfirmOk.click();
		Thread.sleep(2000);
		this.clickALertok.click();
		Thread.sleep(2000);
		if(!searchTextbox.isDisplayed())
			this.clicksearchpanel.click();
		this.searchTextbox.clear();
		this.searchTextbox.sendKeys(Exp_data);
		Thread.sleep(2000);
		this.clicksearchbutton.click();
		Thread.sleep(3000);
		String Act_data = webtable.getText();
		Reporter.log(Exp_data+"     "+Act_data,true);
		if(Act_data.equals(Exp_data))
		{
			Reporter.log("Add customer success",true);
			return true;
		}
		else
		{
			Reporter.log("Add customer Unsuccess",true);
			return false;
		}
}
}
