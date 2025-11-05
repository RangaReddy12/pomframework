package driverFactory;

import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.pages.CustomersPage;
import com.pages.SupplierPage;
import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

import utils.AppUtil;
import utils.ExcelFileUtil;

public class AppTest extends AppUtil {
String inputpath ="./DataTables/ERPData.xlsx";
String supoutputpath ="./DataTables/supplierResults.xlsx";
String cusoutputpath ="./DataTables/customerResults.xlsx";
ExtentReports report;
ExtentTest logger;


@Test(priority = 0,enabled = true)
public void supplierTest() throws Throwable
{
	report =  new ExtentReports("./target/ExtentReports/supplier.html");
	ExcelFileUtil xl = new ExcelFileUtil(inputpath);
	int rc = xl.rowCount("supplierdata");
	Reporter.log("No of rows are::"+rc,true);
	for(int i=1;i<=rc;i++)
	{
		SupplierPage addsupplier = PageFactory.initElements(driver, SupplierPage.class);
		logger = report.startTest("Validate Supplier");
		String sname = xl.getCellData("supplierdata", i, 0);
		String address = xl.getCellData("supplierdata", i, 1);
		String city = xl.getCellData("supplierdata", i, 2);
		String country = xl.getCellData("supplierdata", i, 3);
		String cperson = xl.getCellData("supplierdata", i, 4);
		String pnumber = xl.getCellData("supplierdata", i, 5);
		String email = xl.getCellData("supplierdata", i, 6);
		String mnumber = xl.getCellData("supplierdata", i, 7);
		String notes = xl.getCellData("supplierdata", i, 8);
		logger.log(LogStatus.INFO,sname+"-----"+address+"----"+city+"----"+country+"----"+cperson+"----"+pnumber+"-----"+email+"----"+mnumber+"-----"+notes);
		boolean res = addsupplier.ERP_Supplier(sname, address, city, country, cperson, pnumber, email, mnumber, notes);
		if(res)
		{
			xl.setCelldata("supplierdata", i, 9, "Pass", supoutputpath);
			logger.log(LogStatus.PASS, "Supplier Number Matching in Table");
		}
		else
		{
			xl.setCelldata("supplierdata", i, 9, "Fail", supoutputpath);
			logger.log(LogStatus.FAIL, "Supplier Number Not Matching in Table");
		}
		report.endTest(logger);
		report.flush();
	}
}
@Test(priority = 1,enabled = true)
public void addCustomer() throws Throwable
{
	report = new ExtentReports("./target/ExtentReports/customer.html");
	ExcelFileUtil xl = new ExcelFileUtil(inputpath);
	int rc = xl.rowCount("customerdata");
	Reporter.log("No of rows are::"+rc,true);
	for(int i=1;i<=rc;i++)
	{
		logger = report.startTest("Validate Customer");
		String cname = xl.getCellData("customerdata", i, 0);
		String address = xl.getCellData("customerdata", i, 1);
		String city = xl.getCellData("customerdata", i, 2);
		String country = xl.getCellData("customerdata", i, 3);
		String cperson = xl.getCellData("customerdata", i, 4);
		String pnumber = xl.getCellData("customerdata", i, 5);
		String email = xl.getCellData("customerdata", i, 6);
		String mnumber = xl.getCellData("customerdata", i, 7);
		String notes = xl.getCellData("customerdata", i, 8);
		logger.log(LogStatus.INFO,cname+"-----"+address+"----"+city+"----"+country+"----"+cperson+"----"+pnumber+"-----"+email+"----"+mnumber+"-----"+notes);
		CustomersPage addcustomer = PageFactory.initElements(driver, CustomersPage.class);
		boolean res = addcustomer.ERP_Customer(cname, address, city, country, cperson, pnumber, email, mnumber, notes);
		if(res)
		{
			xl.setCelldata("customerdata", i, 9, "Pass", cusoutputpath);
			logger.log(LogStatus.PASS, "Customer Number is Matching in table");
		}
		else
		{
			xl.setCelldata("customerdata", i, 9, "Fail", cusoutputpath);
			logger.log(LogStatus.FAIL, "Customer Number is Not Matching in table");
		}
		report.endTest(logger);
		report.flush();
	}
}
}

















