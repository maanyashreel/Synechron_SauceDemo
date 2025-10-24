package pom_saucedemo;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Checkout_summary {

	@FindBy(className = "inventory_item_name")
	private List<WebElement> TotalItems;

	@FindBy(id="finish")
	private WebElement FinishBtn;


	public Checkout_summary(WebDriver driver) {
		PageFactory.initElements(driver, this);		
	}
	
	public List<WebElement> getTotalItems() {
		return TotalItems;
	}
	
	public WebElement getFinishBtn() {
		return FinishBtn;
	}


}
