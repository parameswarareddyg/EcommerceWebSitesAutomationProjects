package com.gunnampalli.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import com.gunnampalli.drivers.DriverManager;
import com.gunnampalli.enums.ExplicitWaitStratergy;
import com.gunnampalli.extentreport.ExtentLogger;
import com.gunnampalli.factories.ExplicitWaitFactory;

public class AmazonTopMenuPage extends BasePage {

	private String locationPath = "//div[@id='nav-global-location-slot']";
	private String locationtextPath = "//div[@id='nav-global-location-slot']/descendant::div[@id='glow-ingress-block']/child::span[@id='glow-ingress-line2']";
	private String inputLocationPath ="//div[@id='GLUXZipInputSection']/descendant::input[@type='text']";
	private String applyLocationPath = "//div[@id='GLUXZipInputSection']/descendant::span[@id='GLUXZipUpdate']";
	private String searchBarDropDownPath = "//div[@id='nav-search-dropdown-card']/descendant::select[@id='searchDropdownBox']";
	private String searchBarPath = "//div[@class='nav-search-field ']/input[@type='text']";
	private String searchButtonPath= "//div[contains(@class,'nav-search-submit')]/descendant::input[@id='nav-search-submit-button']";
	private String languagePath = "//div[@id='icp-nav-flyout']/button";
	private String hindiLanguagePath = "//a[@href='#switch-lang=hi_IN']";
	private String englishLanguagePath = "//a[@href='#switch-lang=en_IN']";
	private String topMenuSellPath = "//div[@id='nav-xshop-container']/descendant::div[@class='nav-div']/a[text()='Sell']";
	private String topMenuBestSellersPath = "//div[@id='nav-xshop-container']/descendant::div[@class='nav-div']/a[text()='Bestsellers']";
	private String topMenuTodaysDealsPath = "//div[@id='nav-xshop-container']/descendant::div[@class='nav-div']/a[@href='/deals?ref_=nav_cs_gb']";
	private String topMenuMobilePath = "//div[@id='nav-xshop-container']/descendant::div[@class='nav-div']/a[text()='Mobiles']";
	private String topMenuNewReleasePath="//div[@id='nav-xshop-container']/descendant::div[@class='nav-div']/a[text()='New Releases']";
	private String topMenuCustomerServicePath = "//div[@id='nav-xshop-container']/descendant::div[@class='nav-div']/a[text()='Customer Service']";
	private String topMenuPrimePath = "//div[@id='nav-xshop-container']/descendant::div[@class='nav-div']/a/span[text()='Prime']";
	private String topMenuElectronicsPath = "//div[@id='nav-xshop-container']/descendant::div[@class='nav-div']/a[text()=' Electronics ']";
	private String topMenuFashionPath = "//div[@id='nav-xshop-container']/descendant::div[@class='nav-div']/a[text()='Fashion']";
	private String topMenuHomeKitchenPath = "//div[@id='nav-xshop-container']/descendant::div[@class='nav-div']/a[text()='Home & Kitchen']";
	private String topMenuAmazonPayPath = "//div[@id='nav-xshop-container']/descendant::div[@class='nav-div']/a[text()='Amazon Pay']";
	private String topMenuBooksPath="//div[@id='nav-xshop-container']/descendant::div[@class='nav-div']/a[text()='Books']";
	private String accountListPath = "//div[@id='nav-link-accountList']/descendant::button[contains(@class,'nav-flyout-button')]";
	private String yourAccountPath = "//div[@id='nav-flyout-accountList']/descendant::div[@id='nav-al-your-account']/descendant::li/child::a/span[contains(text(),'Your Account')]";
	private String cartPath="//a[@id='nav-cart']";
	private String cartCountPath = "//span[@id='nav-cart-count']";
	private String subMenuLaptopAccessories="//div[@id='nav-subnav']//a[contains(@href,'/b/?_encoding=UTF8&node=976392031&ref_=sv_top_elec_mega_2')]/following-sibling::button";
	private String keyboardItemPath = "//div[@class='mega-menu']/descendant::a[contains(text(),'Keyboards')]";
	private String invalidPincodeErrorPath = "//div[@id='GLUXZipInputSection']/descendant::div[contains(@class,'glow-zipcode-error')]";
	private String closePincodeWindowPath = "//button[contains(@class,' a-button-close')]";
	private String searchDropDownDivPath = "//div[@id='nav-search-dropdown-card']";
	private String searchTitleTextPath ="//div[contains(@class,'puis-desktop-list-title-instructions-style')]/a/descendant::span";
	public AmazonTopMenuPage()
	{
		PageFactory.initElements(DriverManager.getDriver(), this);
	}

	public AmazonTopMenuPage clickLocationUsingPincode()
	{
		click(By.xpath(locationPath),ExplicitWaitStratergy.CLICKABLE,"Click Location Pincode");
		return this;
	}
	
	public AmazonTopMenuPage updatePincode(String pincode)
	{
		System.out.println("Pincode : "+pincode);
		sendKeys(By.xpath(inputLocationPath), ExplicitWaitStratergy.VISIBLE, pincode);
		return this;
	}
	
	public AmazonTopMenuPage applyPincode()
	{
		click(By.xpath(applyLocationPath),ExplicitWaitStratergy.CLICKABLE,"Apply Location Pincode");
		return this;
	}
	public AmazonTopMenuPage closePincodeWindow()
	{
		click(By.xpath(closePincodeWindowPath),ExplicitWaitStratergy.CLICKABLE,"Close Pincode WIndow");
		return this;
	}
	public String validateCurrentLocation()
	{
		return fetchText(By.xpath(locationtextPath), ExplicitWaitStratergy.VISIBLE, "Valiadate Location");
	}
	
	public AmazonTopMenuPage chooseSearchBarDropDown(String dropDownValue)
	{
		dropDown(By.xpath("//select[@id='searchDropdownBox']"), ExplicitWaitStratergy.PRESENCE, dropDownValue, "chooseSearchBarDropDown");
		return this;
	}
	
	public AmazonTopMenuPage searchInputText(String inputText)
	{
		sendKeys(By.xpath(searchBarPath), ExplicitWaitStratergy.PRESENCE, inputText);
		return this;
	}
	
	public Boolean validateSearchText(String searchText)
	{
		return fetchListOfTexts(By.xpath(searchTitleTextPath), ExplicitWaitStratergy.VISIBLE, searchText);
	}
	public AmazonTopMenuPage clickSearchButton()
	{
		click(By.xpath(searchButtonPath),ExplicitWaitStratergy.CLICKABLE,"Search Button");
		return this;
	}
	
	public AmazonTopMenuPage clickToChooseLanaguage()
	{
		click(By.xpath(languagePath), ExplicitWaitStratergy.CLICKABLE, "Choose Langauage Button");
		return this;
	}
	
	public AmazonTopMenuPage chooseLanagagueByValue(String languageType)
	{
		if(languageType.equals("English"))
		{
			click(By.xpath(englishLanguagePath), ExplicitWaitStratergy.CLICKABLE, "Choosed English Language");
		}
		else if(languageType.equals("Hindi"))
		{
			click(By.xpath(hindiLanguagePath), ExplicitWaitStratergy.CLICKABLE, "Choosed Hindi Language");
		}
		return this;
	}
	
	public AmazonTopMenuPage clickCart()
	{
		click(By.xpath(cartPath), ExplicitWaitStratergy.CLICKABLE, "Cart Path");
		return this;
	}
	
	public Boolean isPincodeErrorDisplayed()
	{
		Boolean isInvalidErrorDisplayed= isTextDisplayed(By.xpath(invalidPincodeErrorPath), ExplicitWaitStratergy.VISIBLE);
		if(isInvalidErrorDisplayed)
		{
			ExtentLogger.pass("Invalid Pincode error Displayed", false);
		}
		return isInvalidErrorDisplayed;
	}
	public int getCartCount()
	{
		String count= fetchText(By.xpath(cartCountPath), ExplicitWaitStratergy.VISIBLE,"Cart Count");
		return Integer.parseInt(count);
	}
	public AmazonTopMenuPage clickTopMenuSeller()
	{
		click(By.xpath(topMenuSellPath),ExplicitWaitStratergy.CLICKABLE,"Sell Menu");
		return this;	
	}
	
	public AmazonTopMenuPage clickTopMenuBestSellers()
	{
		click(By.xpath(topMenuBestSellersPath),ExplicitWaitStratergy.CLICKABLE,"Best Seller Menu");
		return this;
	}
	
	public AmazonTopMenuPage clickTopMenuTodaysDeals()
	{
		click(By.xpath(topMenuTodaysDealsPath),ExplicitWaitStratergy.CLICKABLE,"Today's Deals Menu");
		return this;	
	}
	
	public AmazonTopMenuPage clickTopMenuMobile()
	{
		click(By.xpath(topMenuMobilePath),ExplicitWaitStratergy.CLICKABLE,"Mobile Menu");
		return this;	
	}
	public AmazonTopMenuPage clickTopSubMenuLaptopandAccessories()
	{
		click(By.xpath(subMenuLaptopAccessories),ExplicitWaitStratergy.CLICKABLE,"Laptop and Accessories Menu");
		return this;	
	}
	public AmazonTopMenuPage clickTopSubMenuKeyBoard()
	{
		click(By.xpath(keyboardItemPath),ExplicitWaitStratergy.CLICKABLE,"KeyBoard Item");
		return this;	
	}
	public AmazonTopMenuPage clickTopMenuNewReleases()
	{
		click(By.xpath(topMenuNewReleasePath),ExplicitWaitStratergy.CLICKABLE,"New Releases Menu");
		return this;	
	}
	
	public AmazonTopMenuPage clickTopMenuCustomerServices()
	{
		click(By.xpath(topMenuCustomerServicePath),ExplicitWaitStratergy.CLICKABLE,"Customer Services Menu");
		return this;	
	}
	
	public AmazonTopMenuPage clickTopMenuPrime()
	{
		click(By.xpath(topMenuPrimePath),ExplicitWaitStratergy.CLICKABLE,"Prime Menu");
		return this;	
	}
	
	public AmazonTopMenuPage clickTopMenuElectronics()
	{
		click(By.xpath(topMenuElectronicsPath),ExplicitWaitStratergy.CLICKABLE,"Electronics Menu");
		return this;	
	}
	
	public AmazonTopMenuPage clickTopMenuFashion()
	{
		click(By.xpath(topMenuFashionPath),ExplicitWaitStratergy.CLICKABLE,"Fashion Menu");
		return this;	
	}
	
	public AmazonTopMenuPage clickTopMenuHomeKitchen()
	{
		click(By.xpath(topMenuHomeKitchenPath),ExplicitWaitStratergy.CLICKABLE,"Home and Kitchen Menu");
		return this;	
	}
	public AmazonTopMenuPage clickTopMenuAmazonPay()
	{
		click(By.xpath(topMenuAmazonPayPath),ExplicitWaitStratergy.CLICKABLE,"Amazon Pay Menu");
		return this;	
	}
	public AmazonTopMenuPage clickTopMenuBooks()
	{
		click(By.xpath(topMenuBooksPath),ExplicitWaitStratergy.CLICKABLE,"Books Menu");
		return this;	
	}
	
	public AmazonTopMenuPage clickAccountDropDown()
	{
		click(By.xpath(accountListPath),ExplicitWaitStratergy.VISIBLE,"Account Drop Down");
		return this;
	}
	
	public YourAccount clickYourAccount()
	{
		click(By.xpath(yourAccountPath),ExplicitWaitStratergy.VISIBLE,"Your Account");
		return new YourAccount();
	}

}
