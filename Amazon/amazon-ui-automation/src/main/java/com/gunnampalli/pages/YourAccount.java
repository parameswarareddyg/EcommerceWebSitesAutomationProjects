package com.gunnampalli.pages;

import org.openqa.selenium.By;

import com.gunnampalli.enums.ExplicitWaitStratergy;

public class YourAccount extends AmazonTopMenuPage {

	private String yourOrdersPath= "//div/h2[contains(text(),'Your Orders')]";
	private String cartItemsLabel = "//h3[contains(@class,'sc-your-amazon-cart-is-empty')]";
	public YourAccount clickYourOrders()
	{
		click(By.xpath(yourOrdersPath),ExplicitWaitStratergy.CLICKABLE,"Your Orders");
		
		return this;
	}
	
	public String validateCartEmptyLabel()
	{
		return fetchText(By.xpath(cartItemsLabel), ExplicitWaitStratergy.VISIBLE, "Your Cart is Empty Label");
	}
	
	public String getWebPageTitle()
	{
		return getPageTitle();
	}
}
