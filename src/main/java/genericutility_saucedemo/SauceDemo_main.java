package genericutility_saucedemo;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import pom_saucedemo.Home;
import pom_saucedemo.Login;

public class SauceDemo_main {
	public static WebDriver driver;
	public static ChromeOptions opt;
	
		
		@BeforeTest
		public void launchBrowser() {
			opt=new ChromeOptions();
			opt.addArguments("--incognito");
			driver=new ChromeDriver(opt);
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(12));		
		}
		@BeforeMethod
		public void login() throws EncryptedDocumentException, IOException
		{
			ExcelUtility ex =new ExcelUtility();
			String url=ex.getData("SauceData",1,0);
			String un=ex.getData("SauceData", 4, 0);
			String pw=ex.getData("SauceData", 4, 1);
			driver.get(url);
			Login lg=new Login(driver);
			lg.setLogin(un, pw);
		}
		
		@AfterMethod
		public void logout()
		{
			Home h=new Home(driver);
			h.setLogout();
			Reporter.log("Sucessfully Logout",true);
		}
		@AfterTest
		public void closeBrowser()
		{
			driver.quit();
		}
	

}
