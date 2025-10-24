package pom_saucedemo;

import java.io.File;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.google.common.io.Files;

public class Confirmation_Page {

	@FindBy(xpath = "//h2[text()='Thank you for your order!']")
	private WebElement confirmation_Msg;



	public Confirmation_Page(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}

	public WebElement getconfirmation_Msg() {
		return confirmation_Msg;
	}
	


}

