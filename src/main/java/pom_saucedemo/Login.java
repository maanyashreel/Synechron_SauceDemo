package pom_saucedemo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login {
	@FindBy(id="user-name")
	private WebElement unTbx;
	
	@FindBy(id="password")
	private WebElement pwTbx;
	
	@FindBy(id="login-button")
	private WebElement lgBtn;
	
	public Login(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	public void setLogin(String un,String pw)
	{
		unTbx.sendKeys(un);
		pwTbx.sendKeys(pw);
		lgBtn.click();
	}
}
