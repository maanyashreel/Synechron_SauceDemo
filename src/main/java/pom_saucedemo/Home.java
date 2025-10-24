package pom_saucedemo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Home {
	@FindBy(xpath="//button[@id='add-to-cart-sauce-labs-backpack']")
	private WebElement Item1;
	@FindBy(xpath="//button[@id='add-to-cart-sauce-labs-bike-light']")
	private WebElement Item2;
	@FindBy(xpath="//a[@class='shopping_cart_link']")
	private WebElement CartIcon;
	@FindBy(xpath="//button[@id='react-burger-menu-btn']")
	private WebElement MenuBar;
	@FindBy(xpath="//a[@id='inventory_sidebar_link']")
	private WebElement logout;
	public Home(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	public void setCart()
	{
		Item1.click();
		Item2.click();
		CartIcon.click();
	}
	public void setLogout() {
		MenuBar.click();
		logout.click();
	}
	
	

}
