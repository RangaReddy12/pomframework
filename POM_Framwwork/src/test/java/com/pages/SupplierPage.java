package com.pages;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.testng.Reporter;

public class SupplierPage {
	WebDriver driver;
	public SupplierPage(WebDriver driver)
	{
		this.driver=driver;
	}
//Define Repository for suppliers module
	@FindBy(xpath = "(//a[starts-with(text(),'Suppliers')])[2]")
	WebElement Supplier_link;
	@FindBy(xpath = "(//span[@data-caption='Add'])[1]")
	WebElement click_AddIcon;
	@FindBy(xpath = "//input[@id='x_Supplier_Number']")
	WebElement supplierNumber;
	@FindBy(xpath = "//input[@id='x_Supplier_Name']")
	WebElement SupplierName;
	@FindBy(xpath = "//textarea[@id='x_Address']")
	WebElement SupplierAddress;
	@FindBy(xpath = "//input[@id='x_City']")
	WebElement SupplierCity;
	@FindBy(xpath = "//input[@id='x_Country']")
	WebElement SupplierCountry;
	@FindBy(xpath = "//input[@id='x_Contact_Person']")
	WebElement SupplierContactperson;
	@FindBy(xpath = "//input[@id='x_Phone_Number']")
	WebElement Supplierphonenumber;
	@FindBy(xpath = "//input[@id='x__Email']")
	WebElement SupplierEmail;
	@FindBy(xpath = "//input[@id='x_Mobile_Number']")
	WebElement SupplierMobileNumber;
	@FindBy(xpath = "//textarea[@id='x_Notes']")
	WebElement Suppliernotes;
	@FindBy(id = "btnAction")
	WebElement SupplierAdd;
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
	@FindBy(xpath = "//table[@class='table ewTable']/tbody/tr[1]/td[6]/div/span/span")
	WebElement webtable;
	//method for add supplier
	public  boolean ERP_Supplier(String sname,String address,String city,String country,String cperson,
			String pnumber,String email,String mnumber,String notes) throws Throwable
	{
		Actions ac = new Actions(driver);
		ac.moveToElement(this.Supplier_link).click().perform();
		Thread.sleep(1000);
		ac.moveToElement(this.click_AddIcon).click().perform();
		Thread.sleep(1000);
		String Exp_data =this.supplierNumber.getAttribute("value");
		this.SupplierName.sendKeys(sname);
		this.SupplierAddress.sendKeys(address);
		this.SupplierCity.sendKeys(city);
		this.SupplierCountry.sendKeys(country);
		this.SupplierContactperson.sendKeys(cperson);
		this.Supplierphonenumber.sendKeys(pnumber);
		this.SupplierEmail.sendKeys(email);
		this.SupplierMobileNumber.sendKeys(mnumber);
		this.Suppliernotes.sendKeys(notes);
		this.SupplierAdd.sendKeys(Keys.ENTER);
		Thread.sleep(1000);
		this.clickconfirmOk.click();
		Thread.sleep(1000);
		this.clickALertok.click();
		Thread.sleep(1000);
		if(!searchTextbox.isDisplayed())
			this.clicksearchpanel.click();
		this.searchTextbox.clear();
		this.searchTextbox.sendKeys(Exp_data);
		Thread.sleep(1000);
		this.clicksearchbutton.click();
		Thread.sleep(2000);
		String Act_data = webtable.getText();
		Reporter.log(Exp_data+"     "+Act_data,true);
		if(Act_data.equals(Exp_data))
		{
			Reporter.log("Add supplier success",true);
			return true;
		}
		else
		{
			Reporter.log("Add supplier Unsuccess",true);
			return false;
		}
		
		
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
}
