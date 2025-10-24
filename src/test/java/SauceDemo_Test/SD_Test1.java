package SauceDemo_Test;

import java.io.File;
import java.io.IOException;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.google.common.io.Files;

import genericutility_saucedemo.ExcelUtility;
import genericutility_saucedemo.SauceDemo_main;
import pom_saucedemo.CartPage;
import pom_saucedemo.CheckoutPage;
import pom_saucedemo.Checkout_summary;
import pom_saucedemo.Confirmation_Page;
import pom_saucedemo.Home;

public class SD_Test1 extends SauceDemo_main{
	@Test
	public void TestStart() throws EncryptedDocumentException, IOException{
		ExcelUtility ex =new ExcelUtility();
		String expectedUrl=ex.getData("SauceData",10,0);
		String CurrentUrl=driver.getCurrentUrl();
		if(expectedUrl.equals(CurrentUrl)) { 
			Reporter.log("Login Successfully and Home page is validated");
			System.out.println("Login Successfully and Home page is validated ");
		}
		else
			System.out.println("Login unsuccessfull and Home page is not validated ");
		Home h=new Home(driver);
		h.setCart();
		CartPage cart=new CartPage(driver);
		List<WebElement>products=cart.getCartItems();
		String expected1=ex.getData("SauceData", 13, 0);
		String expected2=ex.getData("SauceData", 13, 1);
		String product1=products.get(0).getText();
		String Product2=products.get(1).getText();
		if(expected1.equals(product1)&& expected2.equals(Product2)) {
			Reporter.log("Cart Validation Passed",true);
		}
			else {
				Reporter.log("cart contains unexpected item",true);
				Assert.fail();
				
			}
		cart.getCheckoutBtn().click();
		CheckoutPage checkOut=new CheckoutPage(driver);

		String firstName = ex.getData("SauceData", 7, 0);
		String lastName = ex.getData("SauceData", 7, 1);
		String zipCode = ex.getData("SauceData", 7, 2);
		checkOut.setCheckOut(firstName, lastName, zipCode);
		
		Checkout_summary cs=new Checkout_summary (driver);
		List<WebElement>Items=cs. getTotalItems();
		String ex_sum_prod1=ex.getData("SauceData", 13, 0);
		String ex_sum_prod2=ex.getData("SauceData", 13, 1);
		String actual_sum_prod1=products.get(0).getText();
		String actual_sum_Prod2=products.get(1).getText();
		if(expected1.equals(product1)&& expected2.equals(Product2)) {
			Reporter.log("Summary page Validation Passed",true);
			
		}
			else {
				Reporter.log("summary page contains unexpected item",true);
				Assert.fail();
				
			}
		cs.getFinishBtn().click();

		Confirmation_Page confirm=new Confirmation_Page(driver);

		String confirmMsg = confirm.getconfirmation_Msg().getText();

		Reporter.log(confirmMsg, true);
		TakesScreenshot ts=(TakesScreenshot)driver;
		File src=ts.getScreenshotAs(OutputType.FILE);
		File dest=new File("./src/test/resources/Screenshot//confirmation.jpg");
		Files.copy(src, dest);
				
	}
	
	

}
