package pom_saucedemo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage {
	@FindBy(id="first-name")
	private WebElement fNameTbx;

	@FindBy(id="last-name")
	private WebElement lNameTbx;

	@FindBy(id="postal-code")
	private WebElement zipCodeTbx;

	@FindBy(id="continue")
	private WebElement continueBtn;


	public CheckoutPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public void setCheckOut(String fName,String lName,String zipCode) {


		fNameTbx.sendKeys(fName);
		lNameTbx.sendKeys(lName);
		zipCodeTbx.sendKeys(zipCode);
		continueBtn.click();


	}
}
